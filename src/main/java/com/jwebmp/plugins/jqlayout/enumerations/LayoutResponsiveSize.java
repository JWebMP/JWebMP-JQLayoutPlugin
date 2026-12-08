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
