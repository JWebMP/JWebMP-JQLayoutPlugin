package com.jwebmp.plugins.jqlayout;

import com.jwebmp.core.Page;
import com.jwebmp.plugins.jqlayout.components.BorderLayout;
import com.jwebmp.plugins.jqlayout.options.JQLayoutDefaultOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Boundary and negative cases for the pane sizes and the other numeric options.
 */
class JQLayoutOptionsValidationTest {

    private static String render(BorderLayout<?> layout) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(layout);
        return page.renderJavascript().toString();
    }

    @Test
    @DisplayName("A negative pane size is rejected, zero is allowed")
    void negativeSizeIsRejected() {
        JQLayoutDefaultOptions<?> pane = new JQLayoutDefaultOptions<>();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> pane.setSize(-1));
        assertTrue(e.getMessage().contains("size") && e.getMessage().contains("-1"), e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> pane.setMinSize(-5));
        assertThrows(IllegalArgumentException.class, () -> pane.setMaxSize(-5));
        assertNull(pane.getSize(), "a rejected value must not be stored");
        assertEquals(0, pane.setSize(0).getSize());
    }

    @Test
    @DisplayName("Percentage sizes must be above 0 and at most 100")
    void percentSizeBoundaries() {
        JQLayoutDefaultOptions<?> pane = new JQLayoutDefaultOptions<>();
        assertThrows(IllegalArgumentException.class, () -> pane.setSizePercent(0));
        assertThrows(IllegalArgumentException.class, () -> pane.setSizePercent(101));
        assertThrows(IllegalArgumentException.class, () -> pane.setMinSizePercent(-1));
        assertThrows(IllegalArgumentException.class, () -> pane.setMaxSizePercent(150));
        assertEquals("\"1%\"", pane.setSizePercent(1).getSizeExpression());
        assertEquals("\"100%\"", pane.setSizePercent(100).getSizeExpression());
        assertNull(pane.getSize(), "a percentage has no pixel size");
        assertEquals("\"auto\"", pane.setSizeAuto().getSizeExpression());
    }

    @Test
    @DisplayName("minSize above maxSize is rejected when the layout script is rendered")
    void minLargerThanMaxIsRejectedOnRender() {
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID("bad");
        layout.getOptions().getWest().setMinSize(300).setMaxSize(100);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> render(layout));
        assertTrue(e.getMessage().contains("minSize") && e.getMessage().contains("maxSize"), e.getMessage());
    }

    @Test
    @DisplayName("A fixed size outside the min/max limits is rejected when rendered")
    void sizeOutsideLimitsIsRejectedOnRender() {
        BorderLayout<?> tooBig = new BorderLayout<>();
        tooBig.setID("tooBig");
        tooBig.getOptions().getEast().setSize(500).setMaxSize(400);
        assertThrows(IllegalArgumentException.class, () -> render(tooBig));

        BorderLayout<?> tooSmall = new BorderLayout<>();
        tooSmall.setID("tooSmall");
        tooSmall.getOptions().getEast().setSize(50).setMinSize(100);
        assertThrows(IllegalArgumentException.class, () -> render(tooSmall));

        BorderLayout<?> edge = new BorderLayout<>();
        edge.setID("edge");
        edge.getOptions().getEast().setSize(400).setMinSize(400).setMaxSize(400);
        assertTrue(render(edge).contains("\"size\" : 400"), "size equal to both limits is valid");
    }

    @Test
    @DisplayName("The shared pane options are validated too")
    void sharedPaneOptionsAreValidated() {
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID("shared");
        layout.getOptions().getDefaults().setMinSize(200).setMaxSize(100);
        assertThrows(IllegalArgumentException.class, () -> render(layout));
    }

    @Test
    @DisplayName("The centre pane takes the remaining space and cannot be given a size")
    void centerPaneCannotBeSized() {
        BorderLayout<?> layout = new BorderLayout<>();
        layout.setID("centre");
        layout.getOptions().getCenter().setSize(100);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> render(layout));
        assertTrue(e.getMessage().contains("center"), e.getMessage());

        BorderLayout<?> fine = new BorderLayout<>();
        fine.setID("centreOk");
        fine.getOptions().getCenter().setMinWidth(200).setMinHeight(0);
        assertTrue(render(fine).contains("\"minWidth\" : 200"));
    }

    @Test
    @DisplayName("Other numeric options reject out of range values")
    void otherNumericBoundaries() {
        JQLayoutDefaultOptions<?> pane = new JQLayoutDefaultOptions<>();
        assertThrows(IllegalArgumentException.class, () -> pane.setSpacingOpen(-1));
        assertThrows(IllegalArgumentException.class, () -> pane.setSpacingClosed(-1));
        assertThrows(IllegalArgumentException.class, () -> pane.setMinWidth(-1));
        assertThrows(IllegalArgumentException.class, () -> pane.setMinHeight(-1));
        assertThrows(IllegalArgumentException.class, () -> pane.setResizerDragOpacity(1.5));
        assertThrows(IllegalArgumentException.class, () -> pane.setResizerDragOpacity(-0.1));
        assertThrows(IllegalArgumentException.class, () -> pane.setResizerDragOpacity(Double.NaN));
        assertEquals(0.0, pane.setResizerDragOpacity(0.0).getResizerDragOpacity());
        assertEquals(1.0, pane.setResizerDragOpacity(1.0).getResizerDragOpacity());
        assertThrows(IllegalArgumentException.class, () -> new JQLayoutOptions<>().setResizeWithWindowDelay(-1));
    }
}
