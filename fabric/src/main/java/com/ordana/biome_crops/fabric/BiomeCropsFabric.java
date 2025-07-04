package com.ordana.biome_crops.fabric;

import net.fabricmc.api.ModInitializer;
import com.ordana.biome_crops.BiomeCrops;


public class BiomeCropsFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        BiomeCrops.commonInit();

    }
}
