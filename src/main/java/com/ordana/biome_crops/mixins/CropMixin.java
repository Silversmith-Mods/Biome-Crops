package com.ordana.biome_crops.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.ordana.biome_crops.BiomeCrops;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CropBlock.class)
public class CropMixin {

    @ModifyReturnValue(method = "canSurvive", at = @At(value = "RETURN"))
    private boolean placeIntercept(boolean original, BlockState state, LevelReader level, BlockPos pos) {
        if (BiomeCrops.CONFIG.preventPlacingInvalidCrops) {
            var biome = level.getBiome(pos);
            var randomTickTag = BiomeCrops.getTag("random_tick_limited/").get(state.getBlock());
            var bonemealTag = BiomeCrops.getTag("bonemeal_limited/").get(state.getBlock());
            if ((randomTickTag != null && !biome.is(randomTickTag)) && (bonemealTag != null && !biome.is(bonemealTag))) return false;
        }
        return original;
    }

}
