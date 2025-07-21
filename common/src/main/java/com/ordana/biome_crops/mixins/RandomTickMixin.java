package com.ordana.biome_crops.mixins;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.ordana.biome_crops.BiomeCrops;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockBehaviour.BlockStateBase.class)
public class       RandomTickMixin {

    @WrapWithCondition(method = "randomTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;randomTick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V"))
    protected boolean tickIntercept(Block instance, BlockState state, ServerLevel level, BlockPos pos, RandomSource randomSource) {
        var biome = level.getBiome(pos);

        var biomeTag = BiomeCrops.getTag("random_tick_limited/").get(state.getBlock());
        if (biomeTag == null) return true;
        if (!biome.is(biomeTag)) return false;

        else return true;
    }
}
