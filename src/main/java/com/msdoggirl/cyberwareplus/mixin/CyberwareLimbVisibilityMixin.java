package com.msdoggirl.cyberwareplus.mixin;

import com.maxwell.cyber_ware_port.client.upgrades.CyberwareRenderEventHandler;
import net.minecraftforge.client.event.RenderPlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CyberwareRenderEventHandler.class, remap = false)
abstract class CyberwareLimbVisibilityMixin {
    // The skin swap already represents missing and replaced limbs. Hiding the mesh
    // here also hides the replacement skin, including on newly tracked players.
    @Inject(method = "onRenderPlayerPre", at = @At("HEAD"), cancellable = true)
    private static void cyberwareplus$useSwappedLimbs(RenderPlayerEvent.Pre event, CallbackInfo ci) {
        ci.cancel();
    }
}
