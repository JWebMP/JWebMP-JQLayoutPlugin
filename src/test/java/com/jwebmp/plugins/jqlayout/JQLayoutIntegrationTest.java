package com.jwebmp.plugins.jqlayout;

import com.jwebmp.core.Page;
import com.jwebmp.plugins.jqlayout.components.BorderLayout;
import com.jwebmp.testing.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Serves a rendered layout page over HTTP using the shared testlib fixture and asserts on the fetched response body.
 */
class JQLayoutIntegrationTest extends BaseIntegrationTest {

    @Override
    protected String htmlSupplier() {
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID("served");
        layout.getNorth().getContentDiv().add("Header");
        layout.getWest().getContentDiv().add("Menu");
        layout.getCenter().getContentDiv().add("Main");
        layout.getOptions().getWest().setSize(180).setMinSize(120);
        layout.getOptions().getNorth().setSizePercent(10);
        layout.getOptions().getDefaults().setApplyDemoStyles(true);

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(layout);
        // the dynamic script servlet is not part of this module, so inline the script the page serves for its components
        return page.toString(true).replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }

    @Test
    @DisplayName("Served page contains the layout panes and the script that creates the layout")
    void servedPageCarriesTheLayout() throws Exception {
        runHttpServerSmoke("ui-layout-center");
    }

    @Override
    protected void validateComponentConsistency(String html) {
        super.validateComponentConsistency(html);
        assertTrue(html.contains("id=\"served\""), html);
        assertTrue(html.contains("class=\"ui-layout-west\"") && html.contains("class=\"ui-layout-north\""), html);
        assertTrue(html.contains("window.lay_served=$(\"#served\").layout("), html);
        assertTrue(html.contains("\"size\" : 180") && html.contains("\"minSize\" : 120"), html);
        assertTrue(html.contains("\"size\" : \"10%\""), html);
        assertTrue(html.contains("\"panes\"") && html.contains("\"applyDemoStyles\" : true"), html);
    }
}
