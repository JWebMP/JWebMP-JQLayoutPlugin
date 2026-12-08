package com.jwebmp.plugins.jqlayout.enumerations;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.CHAR_PLUS;
import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.CHAR_UNDERSCORE;

/**
 * Specifies HotKey Entries specific to the layout
 */
public enum CustomHotkeyModifier
{

	/**
	 * Control Key
	 */
	/**
	 * @deprecated the library spells the modifier CTRL, this renders as CTRL
	 */
	@Deprecated
	CNTRL,
	/**
	 * Control Key
	 */
	CTRL,
	/**
	 * Shift Key
	 */
	SHIFT,
	/**
	 * Control and Shift Key
	 */
	/**
	 * @deprecated the library spells the modifier CTRL, this renders as CTRL+SHIFT
	 */
	@Deprecated
	CNTRL_SHIFT,
	/**
	 * Control and Shift Key
	 */
	CTRL_SHIFT;

	/**
	 * Returns the name of the enumerator replacing all underscores with +
	 *
	 * @return
	 */
	@Override
	public String toString()
	{
		return name().replace("CNTRL", "CTRL").replace(CHAR_UNDERSCORE, CHAR_PLUS);
	}
}
