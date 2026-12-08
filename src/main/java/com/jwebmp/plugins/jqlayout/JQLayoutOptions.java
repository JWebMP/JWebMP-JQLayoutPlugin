/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.plugins.jqlayout;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqlayout.options.JQLayoutDefaultOptions;

import jakarta.validation.constraints.NotNull;

/**
 * The options of a layout (layout-jquery3 2.x): the layout wide settings, the settings shared by every pane and the settings
 * of each of the five panes.
 *
 * @author GedMarc
 * @version 1.0
 * @since 29 Aug 2015
 */
public class JQLayoutOptions<J extends JQLayoutOptions<J>>
		extends JavaScriptPart<J>
{
	/**
	 * The name of the layout
	 */
	private String name;
	/**
	 * The settings shared by every pane. The library calls this key {@code panes}; the 1.x name {@code defaults} was removed in 2.0.
	 */
	@JsonProperty("panes")
	private JQLayoutDefaultOptions<?> defaults;
	/**
	 * The west entry
	 */
	private JQLayoutDefaultOptions<?> west;
	/**
	 * The north entry
	 */
	private JQLayoutDefaultOptions<?> north;
	/**
	 * The east entry
	 */
	private JQLayoutDefaultOptions<?> east;
	/**
	 * The south entry
	 */
	private JQLayoutDefaultOptions<?> south;
	/**
	 * The center entry
	 */
	private JQLayoutDefaultOptions<?> center;
	/**
	 * Scrolls to the bookmark in the page URL after the layout is created
	 */
	private Boolean scrollToBookmarkOnLoad;
	/**
	 * Resizes the layout with the browser window
	 */
	private Boolean resizeWithWindow;
	/**
	 * The delay, in milliseconds, before resizing with the window
	 */
	private Integer resizeWithWindowDelay;
	/**
	 * Shows the library's own error messages
	 */
	private Boolean showErrorMessages;
	/**
	 * Binds buttons carrying the ui-layout-button-[action]-[pane] classes when the layout is created
	 */
	private Boolean autoBindCustomButtons;

	/**
	 * A blank options canvas
	 */
	public JQLayoutOptions()
	{
		//Nothing needed
	}

	/**
	 * Gets the name of this layout
	 * <p>
	 *
	 * @return
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * Sets the name of this layout
	 * <p>
	 *
	 * @param name
	 */
	@SuppressWarnings("unchecked")
	public J setName(String name)
	{
		this.name = name;
		return (J) this;
	}

	/**
	 * Returns the default options for each layout
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getDefaults()
	{
		if (defaults == null)
		{
			defaults = new JQLayoutDefaultOptions<>();
		}
		return defaults;
	}

	/**
	 * Sets the options shared by every pane
	 *
	 * @param defaults
	 * 		the shared options
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setDefaults(JQLayoutDefaultOptions<?> defaults)
	{
		this.defaults = defaults;
		return (J) this;
	}

	/**
	 * Returns the west options pane
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getWest()
	{
		if (west == null)
		{
			west = new JQLayoutDefaultOptions<>();
		}
		return west;
	}

	/**
	 * Sets the west option pane
	 * <p>
	 *
	 * @param west
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setWest(JQLayoutDefaultOptions<?> west)
	{
		this.west = west;
		return (J) this;
	}

	/**
	 * Returns the north options pane
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getNorth()
	{
		if (north == null)
		{
			north = new JQLayoutDefaultOptions<>();
		}
		return north;
	}

	/**
	 * Sets the north options
	 * <p>
	 *
	 * @param north
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setNorth(JQLayoutDefaultOptions<?> north)
	{
		this.north = north;
		return (J) this;
	}

	/**
	 * Returning the east
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getEast()
	{
		if (east == null)
		{
			east = new JQLayoutDefaultOptions<>();
		}
		return east;
	}

	/**
	 * Sets the east
	 * <p>
	 *
	 * @param east
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setEast(JQLayoutDefaultOptions<?> east)
	{
		this.east = east;
		return (J) this;
	}

	/**
	 * Returns the south
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getSouth()
	{
		if (south == null)
		{
			south = new JQLayoutDefaultOptions<>();
		}
		return south;
	}

	/**
	 * Sets the south
	 * <p>
	 *
	 * @param south
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setSouth(JQLayoutDefaultOptions<?> south)
	{
		this.south = south;
		return (J) this;
	}

	/**
	 * Returns the center
	 * <p>
	 *
	 * @return
	 */
	@NotNull
	public JQLayoutDefaultOptions<?> getCenter()
	{
		if (center == null)
		{
			center = new JQLayoutDefaultOptions<>();
		}
		return center;
	}

	/**
	 * Sets the center
	 * <p>
	 *
	 * @param center
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setCenter(JQLayoutDefaultOptions<?> center)
	{
		this.center = center;
		return (J) this;
	}

	/**
	 * Scrolls to the bookmark in the page URL after the layout is created. This is a layout wide option, in 1.x it was
	 * (wrongly) offered on the pane options.
	 *
	 * @return
	 */
	public Boolean isScrollToBookmarkOnLoad()
	{
		return scrollToBookmarkOnLoad;
	}

	/**
	 * Scrolls to the bookmark in the page URL after the layout is created
	 *
	 * @param scrollToBookmarkOnLoad
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setScrollToBookmarkOnLoad(Boolean scrollToBookmarkOnLoad)
	{
		this.scrollToBookmarkOnLoad = scrollToBookmarkOnLoad;
		return (J) this;
	}

	/**
	 * Resizes the layout with the browser window (library default true)
	 *
	 * @return
	 */
	public Boolean isResizeWithWindow()
	{
		return resizeWithWindow;
	}

	/**
	 * Resizes the layout with the browser window (library default true)
	 *
	 * @param resizeWithWindow
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setResizeWithWindow(Boolean resizeWithWindow)
	{
		this.resizeWithWindow = resizeWithWindow;
		return (J) this;
	}

	/**
	 * The delay in milliseconds before the layout resizes with the window (library default 200)
	 *
	 * @return
	 */
	public Integer getResizeWithWindowDelay()
	{
		return resizeWithWindowDelay;
	}

	/**
	 * The delay in milliseconds before the layout resizes with the window (library default 200)
	 *
	 * @param resizeWithWindowDelay
	 * 		not negative
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setResizeWithWindowDelay(Integer resizeWithWindowDelay)
	{
		if (resizeWithWindowDelay != null && resizeWithWindowDelay < 0)
		{
			throw new IllegalArgumentException("resizeWithWindowDelay must not be negative but was " + resizeWithWindowDelay);
		}
		this.resizeWithWindowDelay = resizeWithWindowDelay;
		return (J) this;
	}

	/**
	 * Shows the library's own error messages, for example a missing center pane (library default true)
	 *
	 * @return
	 */
	public Boolean isShowErrorMessages()
	{
		return showErrorMessages;
	}

	/**
	 * Shows the library's own error messages (library default true)
	 *
	 * @param showErrorMessages
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setShowErrorMessages(Boolean showErrorMessages)
	{
		this.showErrorMessages = showErrorMessages;
		return (J) this;
	}

	/**
	 * Binds buttons carrying the ui-layout-button-[action]-[pane] classes when the layout is created (library default false)
	 *
	 * @return
	 */
	public Boolean isAutoBindCustomButtons()
	{
		return autoBindCustomButtons;
	}

	/**
	 * Binds buttons carrying the ui-layout-button-[action]-[pane] classes when the layout is created
	 *
	 * @param autoBindCustomButtons
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setAutoBindCustomButtons(Boolean autoBindCustomButtons)
	{
		this.autoBindCustomButtons = autoBindCustomButtons;
		return (J) this;
	}

	/**
	 * Validates every pane that has been configured. Called when the layout script is rendered.
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when a pane has an inconsistent size, or when the center pane is given a size (only border panes are sized)
	 */
	@SuppressWarnings("unchecked")
	public J validate()
	{
		for (JQLayoutDefaultOptions<?> pane : new JQLayoutDefaultOptions<?>[]{defaults, west, north, east, south})
		{
			if (pane != null)
			{
				pane.validate();
			}
		}
		if (center != null)
		{
			center.validate();
			if (center.getSizeExpression() != null || center.getMinSize() != null || center.getMaxSize() != null)
			{
				throw new IllegalArgumentException("The center pane takes up the remaining space and cannot be given a size, minSize or maxSize; use minWidth/minHeight");
			}
		}
		return (J) this;
	}
}
