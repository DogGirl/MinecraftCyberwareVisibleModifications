package com.msdoggirl.cyberwareplus.mixin;

import com.maxwell.cyber_ware_port.common.capability.CyberwareCapabilityProvider;
import com.maxwell.cyber_ware_port.common.network.ClientPacketHandler;
import com.maxwell.cyber_ware_port.common.network.SyncCyberwareDataPacket;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ClientPacketHandler.class, remap = false)
abstract class ClientCyberwareSyncMixin {
    @Inject(method = "handleSyncPacket", at = @At("HEAD"), cancellable = true)
    private static void cyberwareplus$routeInventory(SyncCyberwareDataPacket packet, CallbackInfo ci) {
        var tag = packet.data();
        if (!tag.hasUUID("CyberwarePlusOwner")) return;
        ci.cancel();
        var mc = Minecraft.getInstance();
        if (mc.level == null) return;
        var player = mc.level.getPlayerByUUID(tag.getUUID("CyberwarePlusOwner"));
        if (player != null) {
            player.getCapability(CyberwareCapabilityProvider.CYBERWARE_CAPABILITY)
                    .ifPresent(data -> data.deserializeNBT(tag));
        }
    }
}
