package com.ordana.biome_crops.mixins;

import com.ordana.biome_crops.BiomeCrops;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BoneMealItem.class)
public class BonemealMixin {

    @Inject(method = "useOn", at = @At(value = "HEAD"), cancellable = true)
    private void bonemealIntercept(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var biome = level.getBiome(pos);
        BlockState state = level.getBlockState(pos);

        var biomeTag = BiomeCrops.getTag("bonemeal_limited/").get(state.getBlock());
        if (biomeTag != null && !biome.is(biomeTag)) cir.setReturnValue(InteractionResult.FAIL);

    }

}
