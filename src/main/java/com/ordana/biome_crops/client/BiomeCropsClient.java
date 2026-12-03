package com.ordana.biome_crops.client;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.client.events.ClientEventDispatcher;
import cc.cassian.asphodel.client.events.ClientRegisterEvent;
import com.ordana.biome_crops.BiomeCrops;
import com.ordana.biome_crops.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import static com.ordana.biome_crops.BiomeCrops.CONFIG;
import static com.ordana.biome_crops.BiomeCrops.MOD_ID;

public class BiomeCropsClient implements ClientRegisterEvent {
	public static ClientEventDispatcher EVENTS = new ClientEventDispatcher(MOD_ID);
	private static final HashMap<Identifier, HashMap<Holder<Biome>, GrowsIn>> BIOME_CROPS = new HashMap<>();

	@Override
	public void onInitializeClient() {
		EVENTS.modifyItemTooltip(event -> {
			if (CONFIG.tooltip.equals(ModConfig.ShowsTooltip.ALWAYS) || (CONFIG.tooltip.equals(ModConfig.ShowsTooltip.WHEN_SHIFTING) && (event.info().hasShiftDown() || event.info().shouldDisplayAllInformation())))
				addInfo(event::wrapAndAccept, event.lines()::add, event.stack());
		});
	}

	@SuppressWarnings("unchecked")
	private static void addInfo(Consumer<MutableComponent> wrappedLines, Consumer<MutableComponent> lines, ItemStack stack) {
		Minecraft mc = Minecraft.getInstance();
		var level = mc.level;
		var player = mc.player;
		if (level != null && player != null && stack.getItem() instanceof BlockItem blockItem) {
			var block = blockItem.getBlock();
			HashMap<Holder<Biome>, GrowsIn> map = BIOME_CROPS.get(block.asphodel$identifier());
			if (map == null) {
				map = new HashMap<>();
				var randomTickTag = BiomeCrops.getTag("random_tick_limited/").get(block);
				for (Holder<Biome> biomeHolder : level.registryAccess().lookupOrThrow(Registries.BIOME).getTagOrEmpty(randomTickTag)) {
					map.put(biomeHolder, GrowsIn.RANDOM_TICKS);
				}
				var bonemealTag = BiomeCrops.getTag("bonemeal_limited/").get(block);
				for (Holder<Biome> biomeHolder : level.registryAccess().lookupOrThrow(Registries.BIOME).getTagOrEmpty(bonemealTag)) {
					if (map.containsKey(biomeHolder)) {
						map.put(biomeHolder, GrowsIn.ALL);
					} else {
						map.put(biomeHolder, GrowsIn.BONE_MEAL);
					}
				}
				BIOME_CROPS.put(block.asphodel$identifier(), map);
			}
			if (map.isEmpty()) {
				return;
			}
			if (map.size()<30) {
				lines.accept(Component.translatable("tooltip.biome_crops.grow_in"));
				for (Map.Entry<Holder<Biome>, GrowsIn> entry : map.entrySet()) {
					Holder<Biome> biomeHolder = entry.getKey();
					GrowsIn growsIn = entry.getValue();
					MutableComponent biome = Component.literal(" - ").append(translate(biomeHolder));
					if (growsIn.equals(GrowsIn.BONE_MEAL)) {
						biome.append(Component.translatable("tooltip.biome_crops.bone_meal"));
					} else if (growsIn.equals(GrowsIn.RANDOM_TICKS)) {
						biome.append(Component.translatable("tooltip.biome_crops.random_ticks"));
					}
					lines.accept(biome);
				}
			} else {
				Holder<Biome>[] values = map.keySet().toArray(Holder[]::new);
				var biomeIn = level.getBiome(player.getOnPos());
				if (List.of(values).contains(biomeIn)) {
					wrappedLines.accept(Component.translatable("tooltip.biome_crops.grows_in_too_many_biomes", map.size(), translate(biomeIn), translate(values[0]), translate(values[1]), translate(values[2]), translate(values[3])));
				} else {
					wrappedLines.accept(Component.translatable("tooltip.biome_crops.grows_in_too_many_biomes", map.size(), translate(values[0]), translate(values[1]), translate(values[2]), translate(values[3]), translate(values[4])));
				}
			}
		}
	}

	private static Component translate(Holder<Biome> biomeHolder) {
		return Component.translatable(biomeHolder.unwrapKey().orElseThrow().identifier().toLanguageKey("biome"));
	}

	public static void clearWorld() {
		BIOME_CROPS.clear();
	}

	private enum GrowsIn {
		RANDOM_TICKS,
		BONE_MEAL,
		ALL
	}
}
