module com.jwebmp.plugins.jqlayout {

    exports com.jwebmp.plugins.jqlayout;
    exports com.jwebmp.plugins.jqlayout.events;
    exports com.jwebmp.plugins.jqlayout.components;
    exports com.jwebmp.plugins.jqlayout.enumerations;
    exports com.jwebmp.plugins.jqlayout.interfaces;
    exports com.jwebmp.plugins.jqlayout.options;

    requires transitive com.jwebmp.core;
    requires transitive com.jwebmp.plugins.jquery;
    requires transitive com.jwebmp.plugins.jqueryui;
    requires transitive com.jwebmp.plugins.easingeffects;
    requires com.jwebmp.client;
    requires com.jwebmp.core.base.angular.client;
    requires com.guicedee.client;
    requires com.guicedee.jsonrepresentation;
    requires tools.jackson.databind;
    requires com.fasterxml.jackson.annotation;
    requires jakarta.validation;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.jqlayout.JQLayoutPageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.jqlayout.implementations.JQLayoutExclusionsModule;
    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.jqlayout.implementations.JQLayoutExclusionsModule;

    opens com.jwebmp.plugins.jqlayout to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.jqlayout.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqlayout.components to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqlayout.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqlayout.events to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqlayout.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqlayout.implementations to
            com.google.guice;
}
