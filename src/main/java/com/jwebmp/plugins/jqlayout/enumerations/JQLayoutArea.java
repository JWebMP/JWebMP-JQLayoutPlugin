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
package com.jwebmp.plugins.jqlayout.enumerations;

/**
 * All the panes of a border layout
 *
 * @author MMagon
 * @version 1.0
 * @since 16 Jul 2013
 */
public enum JQLayoutArea
{
	/**
	 * The bottom pane Known issue with IOS 5 and a floating pane. Global issue, blame IOS
	 */
	South(JQLayoutCSSThemeBlockNames.UI_Layout_South),
	/**
	 * The north pane
	 */
	North(JQLayoutCSSThemeBlockNames.UI_Layout_North),
	/**
	 * The east pane
	 */
	East(JQLayoutCSSThemeBlockNames.UI_Layout_East),
	/**
	 * The west pane
	 */
	West(JQLayoutCSSThemeBlockNames.UI_Layout_West),
	/**
	 * The center pane
	 */
	Center(JQLayoutCSSThemeBlockNames.UI_Layout_Center);

	/**
	 * The area class
	 */
	private final JQLayoutCSSThemeBlockNames areaClass;

	/**
	 * Constructs a new Layout Area
	 *
	 * @param areaClass
	 */
	JQLayoutArea(JQLayoutCSSThemeBlockNames areaClass)
	{
		this.areaClass = areaClass;
	}

	/**
	 * Returns the actual class for the div
	 *
	 * @return
	 */
	public JQLayoutCSSThemeBlockNames getAreaClass()
	{
		return areaClass;
	}

	/**
	 * The north lowercase
	 *
	 * @return
	 */
	@Override
	public String toString()
	{
		return name().toLowerCase();
	}
}
