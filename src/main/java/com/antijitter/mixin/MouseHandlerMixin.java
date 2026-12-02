package com.antijitter.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {

    @Shadow
    private double accumulatedDX;

    @Shadow
    private double accumulatedDY;

    // 1-2 saat sonra oluşan mikro titreme eşiği (Gerekirse 0.15 - 0.35 arası ayarlanabilir)
    private static final double JITTER_DEADZONE = 0.20;

    @Inject(method = "turnPlayer", at = @At("HEAD"))
    private void filterMobileJitter(double movementTime, CallbackInfo ci) {
        if (Math.abs(this.accumulatedDX) < JITTER_DEADZONE) {
            this.accumulatedDX = 0.0;
        }
        if (Math.abs(this.accumulatedDY) < JITTER_DEADZONE) {
            this.accumulatedDY = 0.0;
        }
    }
}
