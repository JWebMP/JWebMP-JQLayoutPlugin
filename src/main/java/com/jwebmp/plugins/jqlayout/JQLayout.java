/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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
