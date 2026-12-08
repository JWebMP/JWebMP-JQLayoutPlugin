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

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.jqlayout.components.BorderLayout;

import jakarta.validation.constraints.NotNull;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_CLOSING_BRACKET_SEMICOLON;
import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_EQUALS;

/**
 * This is a Layout Pane and can be applied to any div to turn it into a border layout
 *
 * @author MMagon
 * @version 1.0
 * @since 16 Jul 2013
 */
@ComponentInformation(name = "JQuery UI Layout",
		description = "?The UI Layout plug-in can create any UI look you want - from simple headers or sidebars, to a complex application with toolbars, menus, help-panels, status bars, sub-forms, etc.",
		url = "https://gedmarc.github.io/layout/")
public class JQLayout<J extends JQLayout<J>>
		extends Feature<GlobalFeatures, JQLayoutOptions<?>, J>

{
	private static final String NAME = "JQLayout";

	public JQLayout()
	{
		this(null);
	}

	/**
	 * Constructs a new JWLayout Layout Handler with the given parameters
	 * <p>
	 *
	 * @param component
	 * 		The component to apply the Layout Handler To
	 */
	public JQLayout(BorderLayout<?> component)
	{
		super(JQLayout.NAME, component);
	}

	@Override
	public int hashCode()
	{
		return super.hashCode();
	}

	@Override
	public boolean equals(Object o)
	{
		return super.equals(o);
	}

	/**
	 * Returns the layout options
	 * <p>
	 *
	 * @return the options, never null
	 */
	@Override
	@NotNull
	public JQLayoutOptions<?> getOptions()
	{
		if (super.getOptions() == null)
		{
			setOptions(new JQLayoutOptions<>());
		}
		return super.getOptions();
	}

	/**
	 * Adding a feature to a component renders it once, before the caller has had the chance to set any options. The script is
	 * therefore rebuilt from the current options every time it is rendered, which is also where the pane options are validated.
	 */
	@Override
	public StringBuilder renderJavascript()
	{
		getQueries().clear();
		setRenderAfterLoad(false);
		return super.renderJavascript();
	}

	/**
	 * Write the layout options
	 */
	@Override
	public void assignFunctionsToComponent()
	{
		getOptions().validate();
		BorderLayout<?> layout = (BorderLayout<?>) getComponent();
		// the instance is published on window so that the buttons and the application can address the layout by its variable name
		String sb = "window." + layout.getVariableID() +
		            STRING_EQUALS +
		            getComponent().asBase().getJQueryID() +
		            "layout(" +
		            getOptions() +
		            STRING_CLOSING_BRACKET_SEMICOLON;
		addQuery(sb);
	}

}
