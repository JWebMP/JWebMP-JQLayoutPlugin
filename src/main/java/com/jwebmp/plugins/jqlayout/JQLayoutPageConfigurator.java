package com.jwebmp.plugins.jqlayout;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;

import jakarta.validation.constraints.NotNull;

/**
 * Declares jQuery UI Layout 2.x (npm {@code layout-jquery3}, the maintained jQuery 4 build of allpro/layout) for the
 * Angular build.
 * <p>
 * The library is a jQuery plugin that needs the global jQuery 4 build supplied by the jQuery plugin (sort order 1 and 2)
 * and, for draggable resizers and the slide effects, the jQuery UI build supplied by the jQuery UI plugin (sort order
 * 15). It is therefore loaded after both, at sort order 20.
 * <p>
 * Note that the {@code layout-jquery3} package name is historical: version 2 requires jQuery 4. The version range is
 * pinned to the 2.x line.
 */
@PluginInformation(pluginName = "JQuery UI Layout",
		pluginUniqueName = "jquery-layout",
		pluginDescription = "The UI Layout plug-in can create any UI look you want - from simple headers or sidebars, to a complex application with toolbars, menus, help-panels, status bars, sub-forms, etc.",
		pluginVersion = "2.0.1",
		pluginDependancyUniqueIDs = "jwebmp-jquery,jquery-ui",
		pluginCategories = "jquery, layouts,border layout, jwebswing",
		pluginSubtitle = "The Ultimate Page Layout Manager",
		pluginGitUrl = "https://github.com/JWebMP/JWebMP-JQLayoutPlugin",
		pluginSourceUrl = "https://github.com/GedMarc/layout",
		pluginWikiUrl = "https://github.com/JWebMP/JWebMP-JQLayoutPlugin/wiki",
		pluginOriginalHomepage = "https://gedmarc.github.io/layout/",
		pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/jq-layout",
		pluginIconUrl = "",
		pluginIconImageUrl = "",
		pluginLastUpdatedDate = "2026/12/09",
		pluginGroupId = "com.jwebmp.plugins",
		pluginArtifactId = "jq-layout",
		pluginModuleName = "com.jwebmp.plugins.jqlayout",
		pluginStatus = PluginStatus.Released
)
@TsDependency(value = "layout-jquery3", version = "^2.0.1")
@NgScript(value = "node_modules/layout-jquery3/dist/jquery.layout_and_plugins.js", sortOrder = 20)
@NgStyleSheet("node_modules/layout-jquery3/dist/layout-default.css")
public class JQLayoutPageConfigurator
		implements IPageConfigurator<JQLayoutPageConfigurator>
{
	/**
	 * If this configurator is enabled
	 */
	private static boolean enabled = true;

	/**
	 * Configures the page
	 */
	public JQLayoutPageConfigurator()
	{
		//Nothing Needed
	}

	/**
	 * Method isEnabled returns the enabled of this JQLayoutPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @return the enabled (type boolean) of this JQLayoutPageConfigurator object.
	 */
	public static boolean isEnabled()
	{
		return JQLayoutPageConfigurator.enabled;
	}

	/**
	 * Method setEnabled sets the enabled of this JQLayoutPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @param mustEnable
	 * 		the enabled of this JQLayoutPageConfigurator object.
	 */
	public static void setEnabled(boolean mustEnable)
	{
		JQLayoutPageConfigurator.enabled = mustEnable;
	}

	@NotNull
	@Override
	public IPage<?> configure(IPage<?> page)
	{
		return page;
	}

	@Override
	public boolean enabled()
	{
		return JQLayoutPageConfigurator.enabled;
	}
}
