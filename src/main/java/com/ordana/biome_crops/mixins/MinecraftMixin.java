package com.ordana.biome_crops.mixins;

import com.ordana.biome_crops.client.BiomeCropsClient;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {

	@Inject(method = "disconnectFromWorld", at = @At(value = "RETURN"))
	private void clearCached(Component message, CallbackInfo ci) {
		BiomeCropsClient.clearWorld();
	}
}
