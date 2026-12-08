package com.jwebmp.plugins.jqlayout;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.plugins.easingeffects.JQEasingAnimationEffectsPart;
import com.jwebmp.plugins.easingeffects.JQEasingEffects;
import com.jwebmp.plugins.jqlayout.components.BorderLayout;
import com.jwebmp.plugins.jqlayout.enumerations.CustomHotkeyModifier;
import com.jwebmp.plugins.jqlayout.enumerations.LayoutResponsiveSize;
import com.jwebmp.plugins.jqlayout.events.JQLayoutAddPinButtonFeature;
import com.jwebmp.plugins.jqlayout.events.JQLayoutAddSlideToggleButtonFeature;
import com.jwebmp.plugins.jqlayout.events.JQLayoutAddToggleButtonFeature;
import com.jwebmp.plugins.jqlayout.options.JQLayoutResponsiveOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.jwebmp.plugins.jqlayout.enumerations.JQLayoutArea.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders layouts through the real page entry point and asserts on the observable markup and script.
 */
class JQLayoutRenderTest {

    private static Page<?> pageWith(BorderLayout<?> layout) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(layout);
        return page;
    }

    private static String html(BorderLayout<?> layout) {
        return pageWith(layout).toString(true);
    }

    private static String script(BorderLayout<?> layout) {
        return pageWith(layout).renderJavascript().toString();
    }

    private static BorderLayout<?> layout(String id) {
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID(id);
        return layout;
    }

    @Test
    @DisplayName("Panes render as the ui-layout-* children the library looks for, with their content element inside")
    void rendersPaneMarkup() {
        BorderLayout<?> layout = layout("lay1");
        layout.getCenter().getContentDiv().add("Center Content");
        layout.getNorth().getContentDiv().add("North Content");
        layout.getSouth().getContentDiv().add("South Content");
        layout.getEast().getContentDiv().add("East Content");
        layout.getWest().getContentDiv().add("West Content");

        String html = html(layout);

        assertTrue(html.contains("id=\"lay1\""), html);
        for (String pane : new String[]{"center", "north", "south", "east", "west"}) {
            assertTrue(html.contains("class=\"ui-layout-" + pane + "\""), pane + " pane missing in " + html);
        }
        assertEquals(5, html.split("class=\"ui-layout-content\"", -1).length - 1, "each pane wraps one content element: " + html);
        assertTrue(html.contains("Center Content") && html.contains("West Content"), html);
    }

    @Test
    @DisplayName("A layout whose centre pane was never touched still renders one, the library refuses to start without it")
    void centerPaneIsAlwaysPresent() {
        BorderLayout<?> layout = layout("noCentre");
        layout.getWest().getContentDiv().add("only west");

        String html = html(layout);

        assertTrue(html.contains("class=\"ui-layout-center\""), html);
        assertTrue(html.contains("class=\"ui-layout-west\""), html);
        assertFalse(html.contains("ui-layout-north"), "panes that were never requested are not rendered: " + html);
    }

    @Test
    @DisplayName("The script creates the layout on window under the layout's variable name")
    void scriptCreatesTheLayoutInstance() {
        BorderLayout<?> layout = layout("my-layout");
        String js = script(layout);

        assertTrue(js.contains("window.lay_my_layout=$(\"#my-layout\").layout("), js);
    }

    @Test
    @DisplayName("Pane options serialise with the option names layout 2.x reads, and shared options under panes")
    void optionsUseTheCurrentLibraryNames() {
        BorderLayout<?> layout = layout("opts");
        layout.getOptions().setName("main").setResizeWithWindow(true).setResizeWithWindowDelay(250).setScrollToBookmarkOnLoad(false)
                .setAutoBindCustomButtons(true).setShowErrorMessages(false);
        layout.getOptions().getDefaults().setApplyDemoStyles(true).setSpacingOpen(8).setSpacingClosed(4).setResizable(true)
                .setClosable(true).setSlidable(false).setMaskContents(true).setFxName(JQEasingEffects.slide).setFxSpeed(150)
                .setSlideTriggerOpen("mouseenter").setTogglerLengthOpen(40).setCustomHotkeyModifier(CustomHotkeyModifier.CTRL_SHIFT);
        layout.getOptions().getWest().setSize(220).setMinSize(120).setMaxSize(400).setInitClosed(true).setCustomHotkey('w')
                .setTogglerContentClosed(new Div<>().add("open"));
        layout.getOptions().getNorth().setSizeAuto();
        layout.getOptions().getSouth().setSizePercent(15).setMinSizePercent(5).setMaxSizePercent(30);
        layout.getOptions().getCenter().setMinWidth(300).setMinHeight(100);

        String js = script(layout);

        assertTrue(js.contains("\"name\" : \"main\""), js);
        assertTrue(js.contains("\"resizeWithWindow\" : true"), js);
        assertTrue(js.contains("\"resizeWithWindowDelay\" : 250"), js);
        assertTrue(js.contains("\"scrollToBookmarkOnLoad\" : false"), "layout wide option: " + js);
        assertTrue(js.contains("\"autoBindCustomButtons\" : true"), js);
        assertTrue(js.contains("\"showErrorMessages\" : false"), js);
        // shared pane options live under "panes" (the 1.x name "defaults" is gone in 2.0)
        assertTrue(js.contains("\"panes\""), js);
        assertFalse(js.contains("\"defaults\""), js);
        assertTrue(js.contains("\"applyDemoStyles\" : true"), js);
        assertTrue(js.contains("\"spacing_open\" : 8") && js.contains("\"spacing_closed\" : 4"), js);
        assertTrue(js.contains("\"maskContents\" : true"), "1.x maskIframesOnResize is maskContents in 2.0: " + js);
        assertFalse(js.contains("maskIframesOnResize"), js);
        assertTrue(js.contains("\"fxName\" : \"slide\"") && js.contains("\"fxSpeed\" : 150"), js);
        assertTrue(js.contains("\"slideTrigger_open\" : \"mouseenter\""), js);
        assertTrue(js.contains("\"togglerLength_open\" : 40"), js);
        assertTrue(js.contains("\"customHotkeyModifier\" : \"CTRL+SHIFT\""), "the library spells it CTRL: " + js);
        // pane specific options
        assertTrue(js.contains("\"size\" : 220") && js.contains("\"minSize\" : 120") && js.contains("\"maxSize\" : 400"), js);
        assertTrue(js.contains("\"initClosed\" : true"), js);
        assertTrue(js.contains("\"customHotkey\" : \"w\""), js);
        assertTrue(js.contains("\"togglerContent_closed\""), js);
        assertTrue(js.contains("\"size\" : \"auto\""), js);
        assertTrue(js.contains("\"size\" : \"15%\"") && js.contains("\"minSize\" : \"5%\"") && js.contains("\"maxSize\" : \"30%\""), js);
        assertTrue(js.contains("\"minWidth\" : 300") && js.contains("\"minHeight\" : 100"), js);
    }

    @Test
    @DisplayName("Option names that layout 2.0 removed or renamed are never rendered")
    void removedOptionNamesAreNotRendered() {
        BorderLayout<?> layout = layout("removed");
        layout.getOptions().getDefaults().setOnResize("$.layout.callbacks.resizePaneAccordions");
        layout.getOptions().getWest().setPaneSelector(layout.getPane(West)).setContentSelector(layout.getPane(West));

        String js = script(layout);

        // the 1.x resizeJQuery callback does not exist in 2.0 and is no longer wired in automatically
        assertFalse(js.contains("resizeJQuery"), js);
        // the library reads paneSelector/contentSelector, hyphenated keys were translated by the removed 1.x compatibility layer
        assertFalse(js.contains("pane-selector") || js.contains("content-selector"), js);
        assertTrue(js.contains("\"paneSelector\" : \"#"), js);
        // callbacks are rendered as function references, not strings: onresize_end, not the layout wide onresizeall_end
        assertTrue(js.contains("\"onresize_end\" : $.layout.callbacks.resizePaneAccordions"), js);
        assertFalse(js.contains("onresizeall_end"), js);
    }

    @Test
    @DisplayName("Responsive options render with the breakpoint names the library uses")
    void responsiveOptions() {
        BorderLayout<?> layout = layout("resp");
        layout.getOptions().getDefaults().setResponsive(new JQLayoutResponsiveOptions<>().setEnabled(true).setWhen(LayoutResponsiveSize.Large));
        layout.getOptions().getDefaults().getResponsive().getSizes().put(LayoutResponsiveSize.ExtraLarge, 1200);

        String js = script(layout);

        assertTrue(js.contains("\"responsive\""), js);
        assertTrue(js.contains("\"enabled\" : true"), js);
        assertTrue(js.contains("\"when\" : \"lg\""), js);
        assertTrue(js.contains("\"xl\" : 1200"), js);
    }

    @Test
    @DisplayName("Effects settings render for open and close")
    void effectSettings() {
        BorderLayout<?> layout = layout("fx");
        layout.getOptions().getWest()
                .setFxNameOpen(JQEasingEffects.slide).setFxSpeedOpen(100).setFxSpeedClose(300)
                .setFxSettingsOpen(new JQEasingAnimationEffectsPart<>(JQEasingEffects.easeOutBounce, 500));

        String js = script(layout);

        assertTrue(js.contains("\"fxName_open\" : \"slide\""), js);
        assertTrue(js.contains("\"fxSpeed_open\" : 100") && js.contains("\"fxSpeed_close\" : 300"), js);
        assertTrue(js.contains("\"fxSettings_open\""), js);
        assertTrue(js.contains("\"easing\" : \"easeOutBounce\"") && js.contains("\"duration\" : 500"), js);
    }

    @Test
    @DisplayName("Headers go before and footers after the pane content, with their own classes")
    void headersAndFooters() {
        BorderLayout<?> layout = layout("hf");
        layout.getWest().addHeader("Menu").addFooter("Done");
        layout.getWest().getContentDiv().add("Body");

        String html = html(layout);

        int header = html.indexOf("ui-layout-header");
        int body = html.indexOf("Body");
        int footer = html.indexOf("ui-layout-footer");
        assertTrue(header > 0 && body > 0 && footer > 0, html);
        assertTrue(header < body && body < footer, "header, content, footer order: " + html);
        assertEquals(1, html.split("ui-layout-header", -1).length - 1, html);
        assertEquals(1, html.split("ui-layout-footer", -1).length - 1, html);
    }

    @Test
    @DisplayName("Rendering twice gives the same script, the options are read when rendered")
    void optionsSetAfterConstructionAreRendered() {
        BorderLayout<?> layout = layout("late");
        Page<?> page = pageWith(layout);
        String before = page.renderJavascript().toString();
        assertFalse(before.contains("\"size\" : 321"), before);

        layout.getOptions().getEast().setSize(321);
        String after = page.renderJavascript().toString();

        assertTrue(after.contains("\"size\" : 321"), after);
        assertEquals(after, page.renderJavascript().toString());
    }

    @Test
    @DisplayName("Custom buttons are bound with bindButton, the only binding API layout 2.x has")
    void buttonFeaturesUseBindButton() {
        BorderLayout<?> layout = layout("btns");
        Div<?, ?, ?, ?, ?> pin = new Div<>();
        pin.setID("pin");
        Div<?, ?, ?, ?, ?> toggle = new Div<>();
        toggle.setID("toggle");
        Div<?, ?, ?, ?, ?> slide = new Div<>();
        slide.setID("slide");

        String pinJs = new JQLayoutAddPinButtonFeature(layout.getPane(North), pin).renderJavascript().toString();
        String toggleJs = new JQLayoutAddToggleButtonFeature(layout.getPane(East), toggle).renderJavascript().toString();
        String slideJs = new JQLayoutAddSlideToggleButtonFeature(layout.getPane(South), slide).renderJavascript().toString();

        assertTrue(pinJs.contains("lay_btns.bindButton('#pin','pin','north');"), pinJs);
        assertTrue(toggleJs.contains("lay_btns.bindButton('#toggle','toggle','east');"), toggleJs);
        assertTrue(slideJs.contains("lay_btns.bindButton('#slide','toggle-slide','south');"), slideJs);
        for (String js : new String[]{pinJs, toggleJs, slideJs}) {
            assertFalse(js.contains("Btn("), "addXxxBtn methods were removed in layout 2.0: " + js);
        }
    }
}
