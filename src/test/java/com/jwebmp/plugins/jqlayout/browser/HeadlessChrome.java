package com.jwebmp.plugins.jqlayout.browser;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.WebSocket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A minimal Chrome DevTools Protocol client: starts a headless Chrome, opens a page and offers script evaluation and real
 * (trusted) mouse input. Used by the browser compatibility check, which is skipped when Chrome is not installed.
 */
final class HeadlessChrome implements AutoCloseable {
    private static final JsonMapper MAPPER = JsonMapper.builder().build();

    private final Process process;
    private final Path profile;
    private final WebSocket socket;
    private final AtomicInteger ids = new AtomicInteger();
    private final Map<Integer, CompletableFuture<JsonNode>> pending = new ConcurrentHashMap<>();
    private final List<String> console = new ArrayList<>();

    /** @return the Chrome executable, if one can be found (system property chrome.path, env CHROME_PATH or a default location) */
    static Optional<Path> findChrome() {
        List<String> candidates = new ArrayList<>();
        candidates.add(System.getProperty("chrome.path"));
        candidates.add(System.getenv("CHROME_PATH"));
        candidates.add("C:/Program Files/Google/Chrome/Application/chrome.exe");
        candidates.add("C:/Program Files (x86)/Google/Chrome/Application/chrome.exe");
        candidates.add("/usr/bin/google-chrome");
        candidates.add("/usr/bin/chromium");
        candidates.add("/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");
        return candidates.stream().filter(c -> c != null && !c.isBlank()).map(Path::of).filter(Files::isExecutable).findFirst();
    }

    HeadlessChrome(Path chrome, String url) throws Exception {
        int port;
        try (ServerSocket free = new ServerSocket(0)) {
            port = free.getLocalPort();
        }
        profile = Files.createTempDirectory("jqlayout-chrome");
        process = new ProcessBuilder(chrome.toString(), "--headless=new", "--disable-gpu", "--no-sandbox",
                "--window-size=1100,700", "--remote-debugging-port=" + port, "--user-data-dir=" + profile, "about:blank")
                .redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.DISCARD).start();
        HttpClient http = HttpClient.newHttpClient();
        String wsUrl = null;
        for (int i = 0; i < 100 && wsUrl == null; i++) {
            try {
                HttpResponse<String> r = http.send(HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/json")).build(),
                        HttpResponse.BodyHandlers.ofString());
                for (JsonNode target : MAPPER.readTree(r.body())) {
                    if ("page".equals(target.path("type").asString())) {
                        wsUrl = target.path("webSocketDebuggerUrl").asString();
                    }
                }
            } catch (IOException notUpYet) {
                Thread.sleep(200);
            }
        }
        if (wsUrl == null) {
            close();
            throw new IllegalStateException("Chrome did not expose a DevTools page");
        }
        socket = http.newWebSocketBuilder().buildAsync(URI.create(wsUrl), new Listener()).get(10, TimeUnit.SECONDS);
        call("Runtime.enable", "{}");
        call("Page.enable", "{}");
        call("Page.navigate", "{\"url\":" + MAPPER.writeValueAsString(url) + "}");
        Thread.sleep(1500);
    }

    private final class Listener implements WebSocket.Listener {
        private final StringBuilder buffer = new StringBuilder();

        @Override
        public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
            buffer.append(data);
            if (last) {
                JsonNode message = MAPPER.readTree(buffer.toString());
                buffer.setLength(0);
                if (message.has("id")) {
                    CompletableFuture<JsonNode> waiter = pending.remove(message.get("id").asInt());
                    if (waiter != null) {
                        waiter.complete(message);
                    }
                } else if ("Runtime.consoleAPICalled".equals(message.path("method").asString())) {
                    JsonNode params = message.path("params");
                    StringBuilder line = new StringBuilder(params.path("type").asString()).append(": ");
                    for (JsonNode arg : params.path("args")) {
                        line.append(arg.has("value") ? arg.get("value").asString() : arg.path("description").asString()).append(' ');
                    }
                    synchronized (console) {
                        console.add(line.toString().trim());
                    }
                } else if ("Runtime.exceptionThrown".equals(message.path("method").asString())) {
                    JsonNode details = message.path("params").path("exceptionDetails");
                    synchronized (console) {
                        console.add("exception: " + details.path("exception").path("description").asString(details.path("text").asString()));
                    }
                }
            }
            webSocket.request(1);
            return null;
        }
    }

    private JsonNode call(String method, String params) throws Exception {
        int id = ids.incrementAndGet();
        CompletableFuture<JsonNode> reply = new CompletableFuture<>();
        pending.put(id, reply);
        socket.sendText("{\"id\":" + id + ",\"method\":\"" + method + "\",\"params\":" + params + "}", true);
        return reply.get(30, TimeUnit.SECONDS);
    }

    /** Evaluates an expression in the page and returns its value as text (objects are JSON serialised by the caller) */
    String eval(String expression) throws Exception {
        JsonNode reply = call("Runtime.evaluate", "{\"expression\":" + MAPPER.writeValueAsString(expression)
                + ",\"awaitPromise\":true,\"returnByValue\":true}");
        JsonNode result = reply.path("result");
        if (result.has("exceptionDetails")) {
            throw new IllegalStateException("Script failed: " + result.get("exceptionDetails"));
        }
        JsonNode value = result.path("result").path("value");
        return value.isMissingNode() || value.isNull() ? null : value.asString();
    }

    /** Evaluates an expression returning a JSON string and parses it */
    JsonNode evalJson(String expression) throws Exception {
        return MAPPER.readTree(eval("JSON.stringify(" + expression + ")"));
    }

    private void mouse(String type, double x, double y, int buttons) throws Exception {
        call("Input.dispatchMouseEvent", "{\"type\":\"" + type + "\",\"x\":" + x + ",\"y\":" + y + ",\"button\":\""
                + (buttons == 0 && !type.equals("mouseReleased") ? "none" : "left") + "\",\"buttons\":" + buttons + ",\"clickCount\":"
                + (type.equals("mouseMoved") ? 0 : 1) + "}");
    }

    /** A real click, delivered as trusted input events */
    void click(double x, double y) throws Exception {
        mouse("mouseMoved", x, y, 0);
        mouse("mousePressed", x, y, 1);
        mouse("mouseReleased", x, y, 0);
    }

    /** A real drag, delivered as trusted input events */
    void drag(double fromX, double fromY, double toX, double toY) throws Exception {
        mouse("mouseMoved", fromX, fromY, 0);
        mouse("mousePressed", fromX, fromY, 1);
        int steps = 8;
        for (int i = 1; i <= steps; i++) {
            mouse("mouseMoved", fromX + (toX - fromX) * i / steps, fromY + (toY - fromY) * i / steps, 1);
            Thread.sleep(30);
        }
        mouse("mouseReleased", toX, toY, 0);
    }

    /** @return the console messages and uncaught exceptions seen so far */
    List<String> console() {
        synchronized (console) {
            return new ArrayList<>(console);
        }
    }

    @Override
    public void close() {
        try {
            if (socket != null) {
                socket.abort();
            }
        } finally {
            if (process != null) {
                process.destroy();
            }
            try (var files = Files.walk(profile)) {
                files.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
            } catch (IOException ignored) {
                // the temporary profile is cleaned up by the operating system eventually
            }
        }
    }
}
