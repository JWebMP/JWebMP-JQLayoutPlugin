package com.jwebmp.plugins.jqlayout.browser;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.html.Button;
import com.jwebmp.plugins.easingeffects.JQEasingEffects;
import com.jwebmp.plugins.jqlayout.components.BorderLayout;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static com.jwebmp.plugins.jqlayout.enumerations.JQLayoutArea.West;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Runs the page the wrapper renders in a real (headless) Chrome with the exact npm packages the plugins declare, to settle
 * whether jQuery UI Layout 2.x works next to jQuery Migrate 4.x, which the jQuery plugin always loads. The layout 2.0 release
 * notes say Migrate is "not required or supported"; this test exercises panes, programmatic open/close/toggle, a bound toggle
 * button clicked with a real mouse event, and a real mouse drag of a resizer, once with and once without Migrate.
 * <p>
 * The scripts are taken from the plugins' own {@code @NgScript}/{@code @NgStyleSheet} declarations, in their sort order, so a
 * change to those declarations is what gets tested. The npm packages are not part of this repository: point
 * {@code -Djqlayout.nodeModules=<dir>} (or the environment variable JQLAYOUT_NODE_MODULES) at a {@code node_modules} folder that
 * holds {@code jquery}, {@code jquery-migrate}, {@code jquery-ui} and {@code layout-jquery3} (an {@code npm install} of the
 * versions in the plugins' {@code @TsDependency} declarations). The test is skipped when that folder or Chrome is missing.
 */
class JQLayoutBrowserCompatibilityTest {

    private static final String[] CONFIGURATORS = {
            "com.jwebmp.plugins.jquery.JQueryPageConfigurator",
            "com.jwebmp.plugins.jqueryui.JQUIPageConfigurator",
            "com.jwebmp.plugins.jqlayout.JQLayoutPageConfigurator"};

    private final List<String> notFound = new CopyOnWriteArrayList<>();

    private static Path nodeModules() {
        String configured = System.getProperty("jqlayout.nodeModules", System.getenv("JQLAYOUT_NODE_MODULES"));
        Assumptions.assumeTrue(configured != null && !configured.isBlank(), "jqlayout.nodeModules is not set");
        Path path = Path.of(configured);
        Assumptions.assumeTrue(Files.isDirectory(path.resolve("layout-jquery3")), "layout-jquery3 not found in " + path);
        return path;
    }

    /** The page the wrapper renders, with the scripts and styles the Angular build would add for the declared plugins */
    private static String page(boolean withMigrate) throws Exception {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID("lay");
        layout.addStyle("width:1000px;height:400px;");
        layout.getNorth().getContentDiv().add("North");
        layout.getWest().getContentDiv().add("West");
        layout.getEast().getContentDiv().add("East");
        layout.getSouth().getContentDiv().add("South");
        layout.getCenter().getContentDiv().add("Center");
        layout.getOptions().getDefaults().setFxName(JQEasingEffects.slide).setFxSpeed(100);
        layout.getOptions().getNorth().setSize(60);
        layout.getOptions().getSouth().setSize(40);
        layout.getOptions().getWest().setSize(200).setMinSize(100).setMaxSize(400);
        layout.getOptions().getEast().setSize(150).setInitClosed(true);

        var toggle = new Button<>();
        toggle.setID("westToggle");
        toggle.add("Toggle west");
        toggle.addFeature(layout.createToggleButton(toggle, West));

        page.getBody().add(layout);
        page.getBody().add(toggle);

        List<NgScript> scripts = new ArrayList<>();
        List<String> styles = new ArrayList<>();
        for (String name : CONFIGURATORS) {
            Class<?> type = Class.forName(name);
            scripts.addAll(Arrays.asList(type.getAnnotationsByType(NgScript.class)));
            for (NgStyleSheet sheet : type.getAnnotationsByType(NgStyleSheet.class)) {
                styles.add(sheet.value());
            }
        }
        scripts.sort(Comparator.comparingInt(NgScript::sortOrder));

        StringBuilder head = new StringBuilder("<style>html,body{margin:0}</style>");
        for (String style : styles) {
            head.append("<link rel=\"stylesheet\" href=\"/node_modules/").append(strip(style)).append("\">");
        }
        for (NgScript script : scripts) {
            if (withMigrate || !script.value().contains("jquery-migrate")) {
                head.append("<script src=\"/node_modules/").append(strip(script.value())).append("\"></script>");
            }
        }
        return page.toString(true).replace("<head>", "<head>" + head)
                .replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }

    private static String strip(String path) {
        return path.startsWith("node_modules/") ? path.substring("node_modules/".length()) : path;
    }

    private HttpServer serve(String html, Path nodeModules) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String requested = exchange.getRequestURI().getPath();
            byte[] body;
            String type;
            if (requested.equals("/")) {
                body = html.getBytes(StandardCharsets.UTF_8);
                type = "text/html; charset=UTF-8";
            } else {
                Path file = nodeModules.resolve(requested.substring("/node_modules/".length())).normalize();
                if (!requested.startsWith("/node_modules/") || !file.startsWith(nodeModules) || !Files.isRegularFile(file)) {
                    notFound.add(requested);
                    exchange.sendResponseHeaders(404, -1);
                    exchange.close();
                    return;
                }
                body = Files.readAllBytes(file);
                type = requested.endsWith(".css") ? "text/css" : "text/javascript";
            }
            exchange.getResponseHeaders().add("Content-Type", type);
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        return server;
    }

    private static final String RECT = "function rect(s){var e=document.querySelector(s);if(!e)return null;var r=e.getBoundingClientRect();"
            + "return {x:Math.round(r.left),y:Math.round(r.top),w:Math.round(r.width),h:Math.round(r.height),shown:getComputedStyle(e).display!=='none'}}";

    private static void settle() throws InterruptedException {
        Thread.sleep(700);
    }

    @ParameterizedTest(name = "jQuery Migrate loaded: {0}")
    @ValueSource(booleans = {true, false})
    @DisplayName("Layout 2.x runs the wrapper's page next to jQuery 4, jQuery UI and (optionally) jQuery Migrate 4")
    void layoutWorksWithAndWithoutMigrate(boolean withMigrate) throws Exception {
        Path nodeModules = nodeModules();
        Path chrome = HeadlessChrome.findChrome().orElse(null);
        Assumptions.assumeTrue(chrome != null, "Chrome is not installed");

        HttpServer server = serve(page(withMigrate), nodeModules);
        try (HeadlessChrome browser = new HeadlessChrome(chrome, "http://127.0.0.1:" + server.getAddress().getPort() + "/")) {
            assertTrue(notFound.isEmpty(), "assets declared by the plugins were not served: " + notFound);

            JsonNode versions = browser.evalJson("({jquery:$.fn.jquery,migrate:$.migrateVersion||null,ui:$.ui&&$.ui.version,layout:$.layout&&$.layout.version})");
            assertTrue(versions.get("jquery").asString().startsWith("4."), versions.toString());
            assertTrue(versions.get("ui").asString().startsWith("1.14"), versions.toString());
            assertTrue(versions.get("layout").asString().startsWith("2."), versions.toString());
            assertEquals(withMigrate, !versions.get("migrate").isNull(), versions.toString());

            browser.eval(RECT);
            // the script the wrapper rendered created the layout on the global the buttons use
            assertEquals("object", browser.eval("typeof window.lay_lay"));
            JsonNode initial = browser.evalJson("({west:rect('.ui-layout-west'),north:rect('.ui-layout-north'),south:rect('.ui-layout-south'),"
                    + "center:rect('.ui-layout-center'),east:rect('.ui-layout-east'),eastClosed:lay_lay.state.east.isClosed})");
            assertEquals(200, initial.get("west").get("w").asInt(), initial.toString());
            assertEquals(60, initial.get("north").get("h").asInt(), initial.toString());
            assertEquals(40, initial.get("south").get("h").asInt(), initial.toString());
            assertEquals(1000, initial.get("north").get("w").asInt(), initial.toString());
            assertTrue(initial.get("eastClosed").asBoolean(), "east starts closed (initClosed): " + initial);
            int centerWidth = initial.get("center").get("w").asInt();
            assertEquals(1000 - 200 - 6 - 6, centerWidth, "center takes the width left after the west pane and the resizers of the open west and the closed east pane");

            // programmatic close, open and toggle
            browser.eval("lay_lay.close('west')");
            settle();
            assertEquals(Boolean.TRUE.toString(), browser.eval("String(lay_lay.state.west.isClosed)"));
            assertEquals(1000 - 6 - 6, browser.evalJson("rect('.ui-layout-center')").get("w").asInt(), "center fills the space of the closed pane");
            browser.eval("lay_lay.open('west')");
            settle();
            assertEquals(200, browser.evalJson("rect('.ui-layout-west')").get("w").asInt());
            browser.eval("lay_lay.open('east')");
            settle();
            assertEquals(150, browser.evalJson("rect('.ui-layout-east')").get("w").asInt());
            browser.eval("lay_lay.close('east')");
            settle();

            // the toggle button bound by the wrapper (bindButton), clicked with a real mouse event
            JsonNode button = browser.evalJson("rect('#westToggle')");
            browser.click(button.get("x").asInt() + button.get("w").asInt() / 2.0, button.get("y").asInt() + button.get("h").asInt() / 2.0);
            settle();
            assertEquals("true", browser.eval("String(lay_lay.state.west.isClosed)"), "clicking the bound button closes the west pane");
            browser.click(button.get("x").asInt() + button.get("w").asInt() / 2.0, button.get("y").asInt() + button.get("h").asInt() / 2.0);
            settle();
            assertEquals("false", browser.eval("String(lay_lay.state.west.isClosed)"), "clicking it again opens the pane");

            // a real drag of the resizer: grows, then stops at the maxSize and minSize the wrapper rendered
            JsonNode resizer = browser.evalJson("rect('.ui-layout-resizer-west')");
            assertTrue(browser.eval("document.querySelector('.ui-layout-resizer-west').className").contains("ui-draggable-handle"),
                    "jQuery UI draggable is attached to the resizer");
            double x = resizer.get("x").asInt() + resizer.get("w").asInt() / 2.0;
            double y = resizer.get("y").asInt() + 40;
            browser.drag(x, y, x + 100, y);
            settle();
            assertEquals(300, browser.evalJson("rect('.ui-layout-west')").get("w").asInt(), "dragged 100px wider");
            JsonNode afterGrow = browser.evalJson("rect('.ui-layout-resizer-west')");
            double x2 = afterGrow.get("x").asInt() + afterGrow.get("w").asInt() / 2.0;
            browser.drag(x2, y, x2 + 500, y);
            settle();
            assertEquals(400, browser.evalJson("rect('.ui-layout-west')").get("w").asInt(), "limited by maxSize 400");
            JsonNode afterMax = browser.evalJson("rect('.ui-layout-resizer-west')");
            double x3 = afterMax.get("x").asInt() + afterMax.get("w").asInt() / 2.0;
            browser.drag(x3, y, x3 - 600, y);
            settle();
            assertEquals(100, browser.evalJson("rect('.ui-layout-west')").get("w").asInt(), "limited by minSize 100");

            // no script errors, and no Migrate warnings caused by the layout
            List<String> problems = browser.console().stream()
                    .filter(m -> m.startsWith("exception") || m.startsWith("error") || m.startsWith("warning")).toList();
            assertTrue(problems.isEmpty(), "browser console: " + browser.console());
            if (withMigrate) {
                assertEquals("0", browser.eval("String((jQuery.migrateMessages||[]).length)"), "jQuery Migrate reported warnings");
            }
        } finally {
            server.stop(0);
        }
    }
}
