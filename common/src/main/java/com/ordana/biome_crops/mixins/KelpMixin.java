package com.ordana.biome_crops.mixins;

import com.ordana.biome_crops.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpBlock;
import net.minecraft.world.level.block.KelpPlantBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GrowingPlantHeadBlock.class)
public abstract class KelpMixin {

    @Inject(method = "randomTick", at = @At(value = "HEAD"), cancellable = true)
    protected void tickIntercept(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo cir) {
        if (state.is(ModTags.WHEAT_CROPS) && !level.getBiome(pos).is(ModTags.WHEAT_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.BEETROOT_CROPS) && !level.getBiome(pos).is(ModTags.BEETROOT_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.CARROT_CROPS) && !level.getBiome(pos).is(ModTags.CARROT_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.POTATO_CROPS) && !level.getBiome(pos).is(ModTags.POTATO_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.PUMPKIN_CROPS) && !level.getBiome(pos).is(ModTags.PUMPKIN_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.MELON_CROPS) && !level.getBiome(pos).is(ModTags.MELON_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.TORCHFLOWER_CROPS) && !level.getBiome(pos).is(ModTags.TORCHFLOWER_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.PITCHER_PLANT_CROPS) && !level.getBiome(pos).is(ModTags.PITCHER_PLANT_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.BAMBOO_CROPS) && !level.getBiome(pos).is(ModTags.BAMBOO_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.SUGARCANE_CROPS) && !level.getBiome(pos).is(ModTags.SUGARCANE_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.CACTUS_CROPS) && !level.getBiome(pos).is(ModTags.CACTUS_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.KELP_CROPS) && !level.getBiome(pos).is(ModTags.KELP_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.CHORUS_CROPS) && !level.getBiome(pos).is(ModTags.CHORUS_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.BERRY_BUSH_CROPS) && !level.getBiome(pos).is(ModTags.BERRY_BUSH_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.GLOW_BERRIES_CROPS) && !level.getBiome(pos).is(ModTags.GLOW_BERRIES_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.COCOA_CROPS) && !level.getBiome(pos).is(ModTags.COCOA_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.RED_MUSHROOMS_CROPS) && !level.getBiome(pos).is(ModTags.RED_MUSHROOMS_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.BROWN_MUSHROOMS_CROPS) && !level.getBiome(pos).is(ModTags.BROWN_MUSHROOMS_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.SEA_PICKLES_CROPS) && !level.getBiome(pos).is(ModTags.SEA_PICKLES_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.NETHER_WART_CROPS) && !level.getBiome(pos).is(ModTags.NETHER_WART_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.CRIMSON_FUNGI_CROPS) && !level.getBiome(pos).is(ModTags.CRIMSON_FUNGI_GROWABLE_IN)) cir.cancel();
        if (state.is(ModTags.WARPED_FUNGI_CROPS) && !level.getBiome(pos).is(ModTags.WARPED_FUNGI_GROWABLE_IN)) cir.cancel();

    }


}