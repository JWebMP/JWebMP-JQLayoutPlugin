package com.jwebmp.plugins.jqlayout.implementations;

import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import com.guicedee.client.services.config.IGuiceScanModuleExclusions;
import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class JQLayoutExclusionsModule
        implements IGuiceScanModuleExclusions<JQLayoutExclusionsModule>,
                IGuiceScanJarExclusions<JQLayoutExclusionsModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.jqlayout");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("jq-layout.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("jq-layout-" + digit + "*.jar");
        return jars;
    }
}
