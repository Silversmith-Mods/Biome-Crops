package com.ordana.biome_crops;

import cc.cassian.asphodel.Platform;
import com.mojang.datafixers.util.Pair;
import com.ordana.biome_crops.config.ModConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class BiomeCrops {

    public static final String MOD_ID = "biome_crops";
    public static ModConfig CONFIG = ModConfig.createToml(Platform.INSTANCE.configPath(), "", MOD_ID, ModConfig.class);

    public static Identifier res(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    public static void commonInit() {
    }


    public static Map<Block, TagKey<Biome>> getTag(String path) {

        Map<HolderSet.Named<Block>, TagKey<Biome>> blockToBiomeTags = BuiltInRegistries.BLOCK.getTags()
                .filter(tagKeyNamedPair -> tagKeyNamedPair.key().location().getNamespace()
                        .equals(BiomeCrops.MOD_ID) && tagKeyNamedPair.key().location().getPath().startsWith(path))
                .collect(Collectors.toMap(
                        c->c,
                        tagKeyNamedPair -> TagKey.create(Registries.BIOME,
                                BiomeCrops.res(tagKeyNamedPair.key().location().getPath()))));

        Map<Block, TagKey<Biome>> blockToBiome = new HashMap<>();
        for (Map.Entry<HolderSet.Named<Block>, TagKey<Biome>> entry : blockToBiomeTags.entrySet()) {
            for (Holder<Block> block : entry.getKey()) {
                blockToBiome.put(block.value(), entry.getValue());
            }
        }

        return blockToBiome;
    }

}