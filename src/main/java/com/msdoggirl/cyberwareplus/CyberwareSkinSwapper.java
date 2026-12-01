package com.msdoggirl.cyberwareplus;

import com.msdoggirl.dglib.api.SkinSwapperAPI;
import com.msdoggirl.cyberwareplus.config.VisualConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.UUID;

import com.msdoggirl.cyberwareplus.ui.CustomizationMenu;

import static com.msdoggirl.cyberwareplus.CustomizationMenuKey.CUSTOMIZATION_MENU_KEY;

@Mod.EventBusSubscriber(modid = "cyberwareplus", bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class CyberwareSkinSwapper {

    private static final String TEXTURE_PATH_LIMBLESS = "textures/skins/empty_limbless.png";
    private static final List<TextureOption> TEXTURE_OPTIONS = List.of(
            new TextureOption("default", "Default"),
            new TextureOption("create_style", "Create Style")
    );
    private static String activeTexture = "default";
    private static int tickCounter;
    private static final int CHECK_INTERVAL = 20;
    private static LocalPlayer previousPlayer;
    static PlayerVisualState previousState;

    public record TextureOption(String textureName, String displayName) {
    }

    public static List<TextureOption> getTextureOptions() {
        return TEXTURE_OPTIONS;
    }

    public static String getActiveTexture() {
        return activeTexture;
    }

    public static void setActiveTexture(String textureName) {
        activeTexture = textureName;
    }

    public static void reapplyLocalVisualState() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        PlayerVisualState state = ClientCyberwareData.getState(minecraft.player);
        if (state == null) return;
        applyVisualState(minecraft.player.getUUID(), state);
    }

    public static void openGlowCustomization() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return;
        }

        PlayerVisualState state = ClientCyberwareData.getState(minecraft.player);
        if (state == null) return;
        CyberwareGlow.glow(true, state);
    }

    public static class PlayerVisualState {
        boolean syntheticSkin = false;
        boolean cyberEye = false;
        boolean cyberHeart = false;
        boolean humanRightArm = false;
        boolean humanLeftArm = false;
        boolean humanRightLeg = false;
        boolean humanLeftLeg = false;
        boolean cyberRightArm = false;
        boolean cyberLeftArm = false;
        boolean cyberRightLeg = false;
        boolean cyberLeftLeg = false;
        int eyeCount = 0;
        int eyeHeight = 0;
        String style = "default";



        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            PlayerVisualState that = (PlayerVisualState) o;
            return syntheticSkin == that.syntheticSkin &&
                   cyberEye == that.cyberEye &&
                   cyberHeart == that.cyberHeart &&
                   humanRightArm == that.humanRightArm &&
                   humanLeftArm == that.humanLeftArm &&
                   humanRightLeg == that.humanRightLeg &&
                   humanLeftLeg == that.humanLeftLeg &&
                   cyberRightArm == that.cyberRightArm &&
                   cyberLeftArm == that.cyberLeftArm &&
                   cyberRightLeg == that.cyberRightLeg &&
                   cyberLeftLeg == that.cyberLeftLeg &&
                    eyeCount == that.eyeCount &&
                    eyeHeight == that.eyeHeight &&
                    style.equals(that.style);
        }

        @Override
        public int hashCode() {
            // Simple hash for equality
            return Boolean.hashCode(syntheticSkin) ^ Boolean.hashCode(cyberEye) ^
                   Boolean.hashCode(cyberHeart) ^ Boolean.hashCode(humanRightArm) ^
                   Boolean.hashCode(humanLeftArm) ^ Boolean.hashCode(humanRightLeg) ^
                   Boolean.hashCode(humanLeftLeg) ^ Boolean.hashCode(cyberRightArm) ^
                   Boolean.hashCode(cyberLeftArm) ^ Boolean.hashCode(cyberRightLeg) ^
                   Boolean.hashCode(cyberLeftLeg) ^ Integer.hashCode(eyeCount) ^ Integer.hashCode(eyeHeight) ^
                   style.hashCode();
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (previousPlayer != mc.player) {
            previousPlayer = mc.player;
            previousState = null;
            tickCounter = 0;
        }
        if (mc.player == null || mc.level == null) return;
        if (CUSTOMIZATION_MENU_KEY.consumeClick() && mc.screen == null) {
            mc.setScreen(new CustomizationMenu());
        }
        if (++tickCounter < CHECK_INTERVAL) return;
        tickCounter = 0;

        PlayerVisualState state = ClientCyberwareData.getState(mc.player);
        if (state == null || state.equals(previousState)) return;

        if (previousState == null || state.eyeCount != previousState.eyeCount
                || state.eyeHeight != previousState.eyeHeight || !state.style.equals(previousState.style)) {
            NetworkHandler.INSTANCE.sendToServer(new SyncCyberwareC2S(state.eyeCount, state.eyeHeight, state.style));
        }
        applyVisualState(mc.player.getUUID(), state);
        previousState = state;
    }

    public static void applyVisualState(UUID uuid, PlayerVisualState state) {


        if (!VisualConfig.anyVisualsEnabled()) {
            // Hide everything
            SkinSwapperAPI.disableHeadOverlay(uuid);
            SkinSwapperAPI.disableBodyOverlay(uuid);
            SkinSwapperAPI.disableRightArm(uuid);
            SkinSwapperAPI.disableLeftArm(uuid);
            SkinSwapperAPI.disableRightLeg(uuid);
            SkinSwapperAPI.disableLeftLeg(uuid);
            CyberwareGlow.glow(false, state);
            return;
        }
        applyCyberEye(state, uuid);
        applyCyberHeart(state, uuid);
        applyCyberRightArm(state, uuid);
        applyCyberLeftArm(state, uuid);
        applyCyberRightLeg(state, uuid);
        applyCyberLeftLeg(state, uuid);
        CyberwareGlow.glow(false, state);


    }
    public static void applyCyberEye(PlayerVisualState state, UUID uuid) {
        if (VisualConfig.showCyberEye() && state.cyberEye && !state.syntheticSkin) {
            SkinSwapperAPI.enableHeadOverlay(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
            System.out.println("Fetched skin at "+ VisualConfig.path(state.style, state.eyeHeight, state.eyeCount) + " for " + uuid + ". Height: " + state.eyeHeight + " Count: " + state.eyeCount);
        } else {
            SkinSwapperAPI.disableHeadOverlay(uuid);
        }
    }

    public static void applyCyberHeart(PlayerVisualState state, UUID uuid) {
        if (VisualConfig.showCyberHeart() && state.cyberHeart && !state.syntheticSkin) {
            SkinSwapperAPI.enableBodyOverlay(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
        } else {
            SkinSwapperAPI.disableBodyOverlay(uuid);
        }
    }

    public static void applyCyberRightArm(PlayerVisualState state, UUID uuid) {
        if (!VisualConfig.showCyberArms() || state.humanRightArm || (state.cyberRightArm && state.syntheticSkin)) {
            SkinSwapperAPI.disableRightArm(uuid);
        } else if (VisualConfig.showCyberArms() && state.cyberRightArm && !state.syntheticSkin) {
            SkinSwapperAPI.enableRightArm(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
        } else if (!state.humanRightArm && !state.cyberRightArm) {
            SkinSwapperAPI.enableRightArm(uuid, TEXTURE_PATH_LIMBLESS);
        }
    }

    public static void applyCyberLeftArm(PlayerVisualState state, UUID uuid) {
        if (!VisualConfig.showCyberArms() || state.humanLeftArm || (state.cyberLeftArm && state.syntheticSkin)) {
            SkinSwapperAPI.disableLeftArm(uuid);
        } else if (VisualConfig.showCyberArms() && state.cyberLeftArm && !state.syntheticSkin) {
            SkinSwapperAPI.enableLeftArm(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
        } else if (!state.humanLeftArm && !state.cyberLeftArm)  {
            SkinSwapperAPI.enableLeftArm(uuid, TEXTURE_PATH_LIMBLESS);
        }
    }

    public static void applyCyberRightLeg(PlayerVisualState state, UUID uuid) {
        // Right Leg
        if (!VisualConfig.showCyberLegs() || state.humanRightLeg || (state.cyberRightLeg && state.syntheticSkin)) {
            SkinSwapperAPI.disableRightLeg(uuid);
        } else if (VisualConfig.showCyberLegs() && state.cyberRightLeg && !state.syntheticSkin) {
            SkinSwapperAPI.enableRightLeg(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
        } else if (!state.humanRightLeg && !state.cyberRightLeg)  {
            SkinSwapperAPI.enableRightLeg(uuid, TEXTURE_PATH_LIMBLESS);
        }
    }

    public static void applyCyberLeftLeg(PlayerVisualState state, UUID uuid) {
        // Left Leg
        if (!VisualConfig.showCyberLegs() || state.humanLeftLeg || (state.cyberLeftLeg && state.syntheticSkin)) {
            SkinSwapperAPI.disableLeftLeg(uuid);
        } else if (VisualConfig.showCyberLegs() &&  state.cyberLeftLeg && !state.syntheticSkin) {
            SkinSwapperAPI.enableLeftLeg(uuid, VisualConfig.path(state.style, state.eyeHeight, state.eyeCount));
        }  else if (!state.humanLeftLeg && !state.cyberLeftLeg) {
            SkinSwapperAPI.enableLeftLeg(uuid, TEXTURE_PATH_LIMBLESS);
        }
    }
}
