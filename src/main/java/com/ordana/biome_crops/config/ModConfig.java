package com.ordana.biome_crops.config;

import folk.sisby.kaleido.api.WrappedConfig;
import folk.sisby.kaleido.lib.quiltconfig.api.annotations.Comment;

public class ModConfig extends WrappedConfig {
	@Comment("Adds a tooltip to crops showing what biomes they can grow in.")
	public ShowsTooltip tooltip = ShowsTooltip.WHEN_SHIFTING;
	@Comment("Prevent placing crops that cannot grow.")
	public boolean preventPlacingInvalidCrops = true;

	public enum ShowsTooltip {
		ALWAYS,
		WHEN_SHIFTING,
		NEVER;
	}
}
