package com.ordana.biome_crops;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static final TagKey<Biome> WHEAT_GROWABLE_IN = registerBiomeTag("wheat_growable_in");
    public static final TagKey<Biome> BEETROOT_GROWABLE_IN = registerBiomeTag("beetroots_growable_in");
    public static final TagKey<Biome> CARROT_GROWABLE_IN = registerBiomeTag("carrots_growable_in");
    public static final TagKey<Biome> POTATO_GROWABLE_IN = registerBiomeTag("potatos_growable_in");
    public static final TagKey<Biome> PUMPKIN_GROWABLE_IN = registerBiomeTag("pumpkins_growable_in");
    public static final TagKey<Biome> MELON_GROWABLE_IN = registerBiomeTag("melons_growable_in");
    public static final TagKey<Biome> TORCHFLOWER_GROWABLE_IN = registerBiomeTag("torchflowers_growable_in");
    public static final TagKey<Biome> PITCHER_PLANT_GROWABLE_IN = registerBiomeTag("pitcher_plants_growable_in");

    public static final TagKey<Biome> BAMBOO_GROWABLE_IN = registerBiomeTag("bamboo_growable_in");
    public static final TagKey<Biome> SUGARCANE_GROWABLE_IN = registerBiomeTag("sugarcane_growable_in");
    public static final TagKey<Biome> CACTUS_GROWABLE_IN = registerBiomeTag("cactus_growable_in");
    public static final TagKey<Biome> KELP_GROWABLE_IN = registerBiomeTag("kelp_growable_in");
    public static final TagKey<Biome> CHORUS_GROWABLE_IN = registerBiomeTag("chorus_growable_in");

    public static final TagKey<Biome> BERRY_BUSH_GROWABLE_IN = registerBiomeTag("berry_bushes_growable_in");
    public static final TagKey<Biome> GLOW_BERRIES_GROWABLE_IN = registerBiomeTag("glow_berries_growable_in");
    public static final TagKey<Biome> COCOA_GROWABLE_IN = registerBiomeTag("cocoa_beans_growable_in");

    public static final TagKey<Biome> RED_MUSHROOMS_GROWABLE_IN = registerBiomeTag("red_mushrooms_growable_in");
    public static final TagKey<Biome> BROWN_MUSHROOMS_GROWABLE_IN = registerBiomeTag("brown_mushrooms_growable_in");
    public static final TagKey<Biome> SEA_PICKLES_GROWABLE_IN = registerBiomeTag("sea_pickles_growable_in");
    public static final TagKey<Biome> NETHER_WART_GROWABLE_IN = registerBiomeTag("nether_wart_growable_in");
    public static final TagKey<Biome> CRIMSON_FUNGI_GROWABLE_IN = registerBiomeTag("crimson_fungi_growable_in");
    public static final TagKey<Biome> WARPED_FUNGI_GROWABLE_IN = registerBiomeTag("warped_fungi_growable_in");

    private static TagKey<Biome> registerBiomeTag(String id) {
        return TagKey.create(Registries.BIOME, BiomeCrops.res(id));
    }

    public static final TagKey<Block> WHEAT_CROPS = registerBlockTag("wheat_crops");
    public static final TagKey<Block> BEETROOT_CROPS = registerBlockTag("beetroot_crops");
    public static final TagKey<Block> CARROT_CROPS = registerBlockTag("carrot_crops");
    public static final TagKey<Block> POTATO_CROPS = registerBlockTag("potato_crops");
    public static final TagKey<Block> PUMPKIN_CROPS = registerBlockTag("pumpkin_crops");
    public static final TagKey<Block> MELON_CROPS = registerBlockTag("melon_crops");
    public static final TagKey<Block> TORCHFLOWER_CROPS = registerBlockTag("torchflower_crops");
    public static final TagKey<Block> PITCHER_PLANT_CROPS = registerBlockTag("pitcher_plant_crops");

    public static final TagKey<Block> BAMBOO_CROPS = registerBlockTag("bamboo_crops");
    public static final TagKey<Block> SUGARCANE_CROPS = registerBlockTag("sugarcane_crops");
    public static final TagKey<Block> CACTUS_CROPS = registerBlockTag("cactus_crops");
    public static final TagKey<Block> KELP_CROPS = registerBlockTag("kelp_crops");
    public static final TagKey<Block> CHORUS_CROPS = registerBlockTag("chorus_crops");

    public static final TagKey<Block> BERRY_BUSH_CROPS = registerBlockTag("berry_bush_crops");
    public static final TagKey<Block> GLOW_BERRIES_CROPS = registerBlockTag("glow_berries_crops");
    public static final TagKey<Block> COCOA_CROPS = registerBlockTag("cocoa_crops");

    public static final TagKey<Block> RED_MUSHROOMS_CROPS = registerBlockTag("red_mushroom_crops");
    public static final TagKey<Block> BROWN_MUSHROOMS_CROPS = registerBlockTag("brown_mushroom_crops");
    public static final TagKey<Block> SEA_PICKLES_CROPS = registerBlockTag("sea_pickle_crops");
    public static final TagKey<Block> NETHER_WART_CROPS = registerBlockTag("nether_wart_crops");
    public static final TagKey<Block> CRIMSON_FUNGI_CROPS = registerBlockTag("crimson_fungi_crops");
    public static final TagKey<Block> WARPED_FUNGI_CROPS = registerBlockTag("warped_fungi_crops");

    private static TagKey<Block> registerBlockTag(String id) {
        return TagKey.create(Registries.BLOCK, BiomeCrops.res(id));
    }
}