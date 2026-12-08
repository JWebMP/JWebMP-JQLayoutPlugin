package com.jwebmp.plugins.jqlayout;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPageConfigurator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JQLayoutPageConfiguratorTest {

    @Test
    @DisplayName("Declares layout-jquery3 2.x, the maintained jQuery 4 build, not the frozen 1.x line")
    void declaresTheNpmPackage() {
        TsDependency dependency = JQLayoutPageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("layout-jquery3", dependency.value());
        assertEquals("^2.0.1", dependency.version());
    }

    @Test
    @DisplayName("Script and stylesheet use the paths that ship in the npm package, after jQuery, Migrate and jQuery UI")
    void scriptAndStylesheetPaths() throws Exception {
        NgScript script = JQLayoutPageConfigurator.class.getAnnotation(NgScript.class);
        assertEquals("node_modules/layout-jquery3/dist/jquery.layout_and_plugins.js", script.value());

        // the supported plugins' own load order: jQuery 1, jQuery Migrate 2, jQuery UI 15
        int jquery = Integer.MAX_VALUE;
        int migrate = 0;
        for (NgScript declared : Class.forName("com.jwebmp.plugins.jquery.JQueryPageConfigurator").getAnnotationsByType(NgScript.class)) {
            jquery = Math.min(jquery, declared.sortOrder());
            migrate = Math.max(migrate, declared.sortOrder());
        }
        int jqueryUi = Class.forName("com.jwebmp.plugins.jqueryui.JQUIPageConfigurator").getAnnotation(NgScript.class).sortOrder();
        assertTrue(script.sortOrder() > migrate, "layout must load after jQuery and jQuery Migrate");
        assertTrue(script.sortOrder() > jqueryUi, "layout must load after jQuery UI so the resizers are draggable");

        NgStyleSheet css = JQLayoutPageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertEquals("node_modules/layout-jquery3/dist/layout-default.css", css.value());
    }

    @Test
    @DisplayName("The bower copy of the 1.x library is gone")
    void noBundledLibrary() {
        assertNull(JQLayoutPageConfigurator.class.getResource("/META-INF/resources/bower_components/jquery-layout-latest-1-5/jquery.layout_and_plugins.min.js"));
        assertNull(JQLayoutPageConfigurator.class.getResource("/bower_components"));
    }

    @Test
    @DisplayName("Is discovered through the module descriptor and the services file")
    void isDiscoveredThroughTheServiceLoader() {
        var descriptor = JQLayoutPageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named JPMS module");
        assertEquals("com.jwebmp.plugins.jqlayout", descriptor.name());
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(JQLayoutPageConfigurator.class.getName()));
        assertTrue(provided, "module-info must provide JQLayoutPageConfigurator as an IPageConfigurator");
        assertTrue(descriptor.requires().stream().anyMatch(r -> r.name().equals("com.jwebmp.plugins.jqueryui")),
                "jQuery UI is required for draggable resizers");
        assertTrue(descriptor.exports().stream().anyMatch(e -> e.source().equals("com.jwebmp.plugins.jqlayout.options")));
        try (var in = JQLayoutPageConfigurator.class.getResourceAsStream("/META-INF/services/" + IPageConfigurator.class.getName())) {
            assertNotNull(in);
            assertEquals(JQLayoutPageConfigurator.class.getName(), new String(in.readAllBytes()).trim());
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @Test
    @DisplayName("Can be switched off")
    void canBeSwitchedOff() {
        try {
            JQLayoutPageConfigurator.setEnabled(false);
            assertFalse(new JQLayoutPageConfigurator().enabled());
        } finally {
            JQLayoutPageConfigurator.setEnabled(true);
        }
        assertTrue(JQLayoutPageConfigurator.isEnabled());
    }
}
