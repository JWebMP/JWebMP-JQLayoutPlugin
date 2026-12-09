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

package com.jwebmp.plugins.jqlayout.interfaces;

import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.plugins.jqlayout.JQLayoutDiv;
import com.jwebmp.plugins.jqlayout.JQLayoutOptions;
import com.jwebmp.plugins.jqlayout.enumerations.JQLayoutArea;
import com.jwebmp.plugins.jqlayout.events.*;
import jakarta.validation.constraints.NotNull;

public interface IJQLayout<J extends IJQLayout<J>>
{
	/**
	 * Returns the center pane
	 *
	 * @return A Layout pane on the center div
	 */
	@NotNull
	JQLayoutDiv<?> getCenter();

	/**
	 * Sets the center pane
	 *
	 * @param centerDiv
	 * 		The new center panel
	 */

	
	@NotNull
	J setCenter(JQLayoutDiv<?> centerDiv);

	/**
	 * Creates a toggle button for the given pane on the component.
	 * <p>
	 * The feature is added to the component
	 *
	 * @param component
	 * @param pane
	 *
	 * @return
	 */
	
	@NotNull
	JQLayoutAddToggleButtonFeature createToggleButton(IComponentHierarchyBase<?,?> component, JQLayoutArea pane);

	/**
	 * Gets the layout div for a pane
	 *
	 * @param area
	 *
	 * @return
	 */
	JQLayoutDiv<?> getPane(JQLayoutArea area);

	/**
	 * Returns the center pane
	 *
	 * @return A Layout pane on the center div
	 */

	JQLayoutDiv<?> getNorth();

	
	@NotNull
	J setNorth(JQLayoutDiv<?> centerDiv);

	/**
	 * Returns the center pane
	 *
	 * @return A Layout pane on the center div
	 */
	@NotNull
	JQLayoutDiv<?> getWest();

	/**
	 * Sets the center pane
	 *
	 * @param westDiv
	 * 		The new center panel
	 */
	
	@NotNull
	J setWest(JQLayoutDiv<?> westDiv);

	/**
	 * Returns the south pane
	 *
	 * @return A Layout pane on the center div
	 */

	JQLayoutDiv<?> getSouth();

	/**
	 * Sets the south pane
	 *
	 * @param southDiv
	 * 		The new center panel
	 */

	
	@NotNull
	J setSouth(JQLayoutDiv<?> southDiv);

	/**
	 * Returns the center pane
	 *
	 * @return A Layout pane on the center div
	 */

	@NotNull
	JQLayoutDiv<?> getEast();

	/**
	 * Sets the center pane
	 *
	 * @param eastDiv
	 * 		The new center panel
	 */

	
	J setEast(JQLayoutDiv<?> eastDiv);

	
	@NotNull
	JQLayoutSlideToggleLayoutDivFeature createSlideToggleButton(JQLayoutArea pane);

	
	@NotNull
	JQLayoutAddSlideToggleButtonFeature createAddSlideToggleButton(JQLayoutArea pane, IComponentHierarchyBase<?,?> pinButton);

	/**
	 * Returns the layout options
	 * <p>
	 *
	 * @return
	 */

	@NotNull
	JQLayoutOptions<?> getOptions();

	/**
	 * Creates a toggle button for the given pane on the component.
	 * <p>
	 * The feature is added to the component
	 *
	 * @param component
	 * @param pane
	 *
	 * @return
	 */
	
	@NotNull
	JQLayoutAddPinButtonFeature createPinButton(IComponentHierarchyBase<?,?> component, JQLayoutArea pane);

	
	@NotNull
	JQLayoutSlideCloseLayoutDivFeature createSlideCloseFeature(JQLayoutArea pane);

	
	@NotNull
	JQLayoutSlideOpenLayoutDivFeature createSlideOpenFeature(JQLayoutArea pane);

	/**
	 * Creates a toggle button for the given pane on the component.
	 * <p>
	 * The feature is added to the component
	 *
	 * @param component
	 * @param pane
	 *
	 * @return
	 */
	
	@NotNull
	JQLayoutCloseLayoutDivFeature createCloseButton(IComponentHierarchyBase<?,?> component, JQLayoutArea pane);

	/**
	 * Creates a toggle button for the given pane on the component.
	 * <p>
	 * The feature is added to the component
	 *
	 * @param component
	 * @param pane
	 *
	 * @return
	 */
	
	@NotNull
	JQLayoutOpenLayoutDivFeature createOpenButton(IComponentHierarchyBase<?,?> component, JQLayoutArea pane);

	/**
	 * Returns the variable ID
	 *
	 * @return
	 */
	@NotNull
	String getVariableID();

	/**
	 * Sets the variable ID. Adds 'lay_' in front and takes all hyphens (-) into underscores (_)
	 *
	 * @param variableID
	 */
	
	J setVariableID(@NotNull String variableID);

	@NotNull
	
	J setFullScreen(boolean fullScreen);
}
