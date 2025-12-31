package net.yak.scalabletooltips;

import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;

public class ScalableTooltips implements ModInitializer {
	public static final String MOD_ID = "scalabletooltips";

	@Override
	public void onInitialize() {
		MidnightConfig.init(MOD_ID, ScalableTooltipsConfig.class);
	}
}