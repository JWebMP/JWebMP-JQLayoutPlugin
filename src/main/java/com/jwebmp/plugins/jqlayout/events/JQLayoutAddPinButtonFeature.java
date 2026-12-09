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
