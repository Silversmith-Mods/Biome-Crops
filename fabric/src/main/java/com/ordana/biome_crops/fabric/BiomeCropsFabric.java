package com.ordana.biome_crops.fabric;

import com.ordana.biome_crops.BiomeCrops;
import net.fabricmc.api.ModInitializer;


public class BiomeCropsFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        BiomeCrops.commonInit();

    }
}
