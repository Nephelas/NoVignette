package com.nephelas.novignette.client.mixin;

import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class VignetteMixin {
	@Inject(at = @At("HEAD"), method = "extractVignette", cancellable = true)
	private void removeVignette(CallbackInfo ci) {
		ci.cancel();
	}
}