package com.jwebmp.plugins.jqlayout;

import com.jwebmp.plugins.jqlayout.components.BorderLayout;
import com.jwebmp.plugins.jqlayout.options.JQLayoutDefaultOptions;
import com.jwebmp.plugins.jqlayout.options.JQLayoutResponsiveOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Owner rule: every fluent setter returns the generic self type J, not the concrete class and not void.
 */
class JQLayoutFluentSettersTest {

    @Test
    @DisplayName("Every public setter of the generic classes returns the self type J")
    void settersReturnTheSelfType() {
        List<String> offenders = new ArrayList<>();
        int inspected = 0;
        for (Class<?> type : new Class<?>[]{JQLayout.class, JQLayoutOptions.class, JQLayoutDiv.class, BorderLayout.class,
                JQLayoutDefaultOptions.class, JQLayoutResponsiveOptions.class, JQLayoutContentDiv.class, JQLayoutHeaderDiv.class,
                JQLayoutFooterDiv.class,
                com.jwebmp.plugins.jqlayout.interfaces.IJQLayout.class, com.jwebmp.plugins.jqlayout.interfaces.IJQLayoutDiv.class}) {
            for (Method method : type.getDeclaredMethods()) {
                if (!Modifier.isPublic(method.getModifiers()) || Modifier.isStatic(method.getModifiers()) || method.isSynthetic()
                        || method.isBridge() || !method.getName().startsWith("set")) {
                    continue;
                }
                inspected++;
                if (!(method.getGenericReturnType() instanceof TypeVariable<?> variable) || !variable.getName().equals("J")) {
                    offenders.add(type.getSimpleName() + "." + method.getName() + " returns " + method.getGenericReturnType());
                }
            }
        }
        assertTrue(inspected > 60, "the scan must see the setters, saw " + inspected);
        assertTrue(offenders.isEmpty(), "setters not returning J: " + offenders);
    }
}
