package com.msdoggirl.cyberwareplus;

import com.msdoggirl.cyberwareplus.capability.CapabilityHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

record SyncCyberwareC2S(int eyeCount, int eyeHeight, String style) {
    static void encode(SyncCyberwareC2S msg, FriendlyByteBuf buf) {
        buf.writeVarInt(msg.eyeCount);
        buf.writeVarInt(msg.eyeHeight);
        buf.writeUtf(msg.style, 32);
    }

    static SyncCyberwareC2S decode(FriendlyByteBuf buf) {
        return new SyncCyberwareC2S(buf.readVarInt(), buf.readVarInt(), buf.readUtf(32));
    }

    static void handle(SyncCyberwareC2S msg, Supplier<NetworkEvent.Context> supplier) {
        var context = supplier.get();
        var sender = context.getSender();
        if (sender != null && msg.eyeCount >= 1 && msg.eyeCount <= 2 && msg.eyeHeight >= 2 && msg.eyeHeight <= 5
                && ("default".equals(msg.style) || "create_style".equals(msg.style))) {
            context.enqueueWork(() -> sender.getCapability(CapabilityHandler.CUSTOMIZATION_CAPABILITY).ifPresent(data -> {
                data.setEyeCount(msg.eyeCount);
                data.setEyeHeight(msg.eyeHeight);
                data.setStyle(msg.style);
            }));
        }
        context.setPacketHandled(true);
    }
}
