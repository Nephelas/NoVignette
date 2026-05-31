package com.nephelas.novignette.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class VignetteMixin {
	@Inject(at = @At("HEAD"), method = "extractVignette", cancellable = true)
	private void removeVignette(GuiGraphicsExtractor extractor, Entity entity, CallbackInfo ci) {
		if (entity == null) {
			ci.cancel();
			return;
		}

		WorldBorder worldBorder = Minecraft.getInstance().level.getWorldBorder();
		float distanceToBorder = (float) worldBorder.getDistanceToBorder(entity);
		double lerpSpeedXWarningTime = worldBorder.getLerpSpeed() * worldBorder.getWarningTime();
		double borderChange = Math.min(Math.abs(worldBorder.getLerpTarget() - worldBorder.getSize()), lerpSpeedXWarningTime);
		double warningThreshold = Math.max(worldBorder.getWarningBlocks(), borderChange);
		float borderFactor = distanceToBorder < warningThreshold ? 1.0f - distanceToBorder / (float) warningThreshold : 0.0f;

		if (borderFactor <= 0.0f) {
			ci.cancel();
		}
	}
}
