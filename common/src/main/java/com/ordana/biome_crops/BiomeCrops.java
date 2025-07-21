package com.ordana.biome_crops;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class BiomeCrops {

    public static final String MOD_ID = "biome_crops";

    public static ResourceLocation res(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public static void commonInit() {
    }


    public static Map<Block, TagKey<Biome>> getTag(String path) {

        Map<HolderSet.Named<Block>, TagKey<Biome>> blockToBiomeTags = BuiltInRegistries.BLOCK.getTags()
                .filter(tagKeyNamedPair -> tagKeyNamedPair.getFirst().location().getNamespace()
                        .equals(BiomeCrops.MOD_ID) && tagKeyNamedPair.getFirst().location().getPath().startsWith(path))
                .collect(Collectors.toMap(
                        Pair::getSecond,
                        tagKeyNamedPair -> TagKey.create(Registries.BIOME,
                                BiomeCrops.res(tagKeyNamedPair.getFirst().location().getPath()))));

        Map<Block, TagKey<Biome>> blockToBiome = new HashMap<>();
        for (Map.Entry<HolderSet.Named<Block>, TagKey<Biome>> entry : blockToBiomeTags.entrySet()) {
            for (Holder<Block> block : entry.getKey()) {
                blockToBiome.put(block.value(), entry.getValue());
            }
        }

        return blockToBiome;
    }

}