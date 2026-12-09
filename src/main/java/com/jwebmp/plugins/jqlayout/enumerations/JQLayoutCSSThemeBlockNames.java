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

import com.jwebmp.core.base.interfaces.ICssClassName;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.CHAR_DASH;
import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.CHAR_UNDERSCORE;

/**
 * @author MMagon
 * @version 1.0
 * @since 21 Jul 2013
 */
public enum JQLayoutCSSThemeBlockNames
		implements ICssClassName
{
	/**
	 * The Layout Component Content
	 */
	UI_Layout_Content,
	/**
	 * The Layout Component Content
	 */
	UI_Layout_North,
	/**
	 * The Layout Component Content
	 */
	UI_Layout_South,
	/**
	 * The Layout Component Content
	 */
	UI_Layout_East,
	/**
	 * The Layout Component Content
	 */
	UI_Layout_Center,
	/**
	 * The Layout Component Content
	 */
	UI_Layout_West,
	/**
	 * A specific header
	 */
	UI_Layout_Header,
	/**
	 * A specific footer
	 */
	UI_Layout_Footer;

	@Override
	public String toString()
	{
		return name().toLowerCase()
		             .replace(CHAR_UNDERSCORE, CHAR_DASH);
	}

}
