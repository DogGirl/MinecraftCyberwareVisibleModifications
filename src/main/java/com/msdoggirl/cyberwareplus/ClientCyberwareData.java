
package com.msdoggirl.cyberwareplus;

import com.maxwell.cyber_ware_port.common.capability.CyberwareCapabilityProvider;
import com.maxwell.cyber_ware_port.init.ModItems;
import com.msdoggirl.cyberwareplus.config.CyberwarePlusConfig;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;


@OnlyIn(Dist.CLIENT)
public class ClientCyberwareData {
    static CyberwareSkinSwapper.PlayerVisualState getState(LocalPlayer player) {
        return player.getCapability(CyberwareCapabilityProvider.CYBERWARE_CAPABILITY).filter(data -> data.isInitialized()).map(data -> {
            var state = new CyberwareSkinSwapper.PlayerVisualState();
            state.syntheticSkin = data.isCyberwareInstalled(ModItems.SYNTHETIC_SKIN.get());
            state.cyberEye = data.isCyberwareInstalled(ModItems.CYBER_EYE.get());
            state.cyberHeart = data.isCyberwareInstalled(ModItems.CARDIOMECHANIC_PUMP.get());
            state.humanRightArm = data.isCyberwareInstalled(ModItems.HUMAN_RIGHT_ARM.get());
            state.humanLeftArm = data.isCyberwareInstalled(ModItems.HUMAN_LEFT_ARM.get());
            state.humanRightLeg = data.isCyberwareInstalled(ModItems.HUMAN_RIGHT_LEG.get());
            state.humanLeftLeg = data.isCyberwareInstalled(ModItems.HUMAN_LEFT_LEG.get());
            state.cyberRightArm = data.hasCyberRightArm();
            state.cyberLeftArm = data.hasCyberLeftArm();
            state.cyberRightLeg = data.hasCyberRightLeg();
            state.cyberLeftLeg = data.hasCyberLeftLeg();
            state.eyeCount = CyberwarePlusConfig.CLIENT.eyeCount.get();
            state.eyeHeight = CyberwarePlusConfig.CLIENT.eyeHeight.get();
            state.style = CyberwareSkinSwapper.getActiveTexture();
            return state;
        }).orElse(null);
    }
}
