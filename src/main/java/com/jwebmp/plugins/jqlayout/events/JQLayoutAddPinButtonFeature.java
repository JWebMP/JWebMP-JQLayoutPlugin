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
package com.jwebmp.plugins.jqlayout.events;

import com.jwebmp.core.Component;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqlayout.JQLayoutDiv;

/**
 * Adds a pin button for the layout side to the given component
 *
 * @author MMagon
 * @version 1.0
 * @since 23 Sep 2013
 */
public class JQLayoutAddPinButtonFeature
		extends Feature<GlobalFeatures, JavaScriptPart<?>, JQLayoutAddPinButtonFeature>
{


	/**
	 * The layout div to open
	 */
	private final JQLayoutDiv<?> divToOpen;

	/**
	 * Adds a pin button for the layout side to the given component
	 *
	 * @param layoutDiv
	 * @param pinButton
	 */
	public JQLayoutAddPinButtonFeature(JQLayoutDiv<?> layoutDiv, IComponentHierarchyBase<?,?> pinButton)
	{
		super("JWLayoutPinButtonFeature");
		setComponent(pinButton);
		divToOpen = layoutDiv;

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

	@Override
	public void assignFunctionsToComponent()
	{
		// layout-jquery3 2.x has no add*Btn methods: custom buttons are bound with bindButton(selector, action, pane)
		String bindFunction = divToOpen.getLayout()
		                               .getVariableID() + ".bindButton('#" + getComponent().asBase()
		                                                                                    .getID() + "','pin','" + divToOpen.getArea()
		                                                                                                                             .toString()
		                                                                                                                             .toLowerCase() + "');" + getNewLine();
		addQuery(bindFunction);
	}
}
