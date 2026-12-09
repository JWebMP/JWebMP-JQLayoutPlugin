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

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * A Size setting
 *
 * @author GedMarc
 * @version 1.0
 * @since Oct 30, 2016
 */
public enum LayoutResponsiveSize
{
	ExtraLarge("xl", 1140),
	Large("lg", 992),
	Medium("md", 768),
	Small("sm", 576),
	XSmall("xs", 0);

	private final String name;
	private final Integer size;

	LayoutResponsiveSize(String name, Integer size)
	{
		this.name = name;
		this.size = size;
	}

	public Integer getSize()
	{
		return size;
	}

	@Override
	public String toString()
	{
		return getName();
	}

	@JsonValue
	public String getName()
	{
		return name;
	}
}
