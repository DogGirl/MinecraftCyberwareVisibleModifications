package com.msdoggirl.cyberwareplus;

import com.msdoggirl.cyberwareplus.config.VisualConfig;
import com.msdoggirl.dglib.DGLib;
import com.msdoggirl.dglib.api.ColorPickerAPI;
import com.msdoggirl.dglib.api.ColoredSkinGlowLayerAPI;
import com.msdoggirl.dglib.gui.ColorPickerScreen;
import com.msdoggirl.dglib.network.GlowChangePacket;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class CyberwareGlow {
    public static void glow(boolean openPicker, CyberwareSkinSwapper.PlayerVisualState newState) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            UUID uuid = mc.player.getUUID();
            ResourceLocation mask = VisualConfig.glowMask(newState.style, newState.eyeHeight, newState.eyeCount);
            var previous = CyberwareSkinSwapper.previousState;
            System.out.println("Fetched glow path at: " + String.valueOf(mask));
            List<ColorPickerScreen.ColorTab> tabs = new ArrayList<>();
            ColorPickerScreen.ColorTab headTab = null;
            ColorPickerScreen.ColorTab bodyTab = null;
            ColorPickerScreen.ColorTab rightArmTab = null;
            ColorPickerScreen.ColorTab leftArmTab = null;
            ColorPickerScreen.ColorTab rightLegTab = null;
            ColorPickerScreen.ColorTab leftLegTab = null;
            if (VisualConfig.glowEnabled() && VisualConfig.showCyberEye() && newState.cyberEye && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getHeadColor(uuid);
                headTab = new ColorPickerScreen.ColorTab(Component.literal("Eyes"), color, (newColor) -> applyGlow(uuid, "head", newColor, true, mask));
                if (!openPicker && previous != null && !previous.cyberEye) {
                    applyGlow(uuid, "head", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "head", color, true, mask);
                }

                tabs.add(headTab);
            } else {
                applyGlow(uuid, "head", -1, false, mask);
                if (headTab != null) {
                    tabs.remove(headTab);
                }
            }

            if (VisualConfig.glowEnabled() && VisualConfig.showCyberHeart() && newState.cyberHeart && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getBodyColor(uuid);
                bodyTab = new ColorPickerScreen.ColorTab(Component.literal("Heart"), color, (newColor) -> applyGlow(uuid, "body", newColor, true, mask));
                tabs.add(bodyTab);
                if (!openPicker && previous != null && !previous.cyberHeart) {
                    applyGlow(uuid, "body", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "body", color, true, mask);
                }
            } else {
                applyGlow(uuid, "body", -1, false, mask);
                if (bodyTab != null) {
                    tabs.remove(bodyTab);
                }
            }

            if (VisualConfig.glowEnabled() && VisualConfig.showCyberArms() && newState.cyberRightArm && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getRightArmColor(uuid);
                rightArmTab = new ColorPickerScreen.ColorTab(Component.literal("Right Arm"), color, (newColor) -> applyGlow(uuid, "right_arm", newColor, true, mask));
                tabs.add(rightArmTab);
                if (!openPicker && previous != null && !previous.cyberRightArm) {
                    applyGlow(uuid, "right_arm", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "right_arm", color, true, mask);
                }
            } else {
                applyGlow(uuid, "right_arm", -1, false, mask);
                if (rightArmTab != null) {
                    tabs.remove(rightArmTab);
                }
            }

            if (VisualConfig.glowEnabled() && VisualConfig.showCyberArms() && newState.cyberLeftArm && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getLeftArmColor(uuid);
                leftArmTab = new ColorPickerScreen.ColorTab(Component.literal("Left Arm"), color, (newColor) -> applyGlow(uuid, "left_arm", newColor, true, mask));
                tabs.add(leftArmTab);
                if (!openPicker && previous != null && !previous.cyberLeftArm) {
                    applyGlow(uuid, "left_arm", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "left_arm", color, true, mask);
                }
            } else {
                applyGlow(uuid, "left_arm", -1, false, mask);
                if (leftArmTab != null) {
                    tabs.remove(leftArmTab);
                }
            }

            if (VisualConfig.glowEnabled() && VisualConfig.showCyberLegs() && newState.cyberRightLeg && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getRightLegColor(uuid);
                rightLegTab = new ColorPickerScreen.ColorTab(Component.literal("Right Leg"), color, (newColor) -> applyGlow(uuid, "right_leg", newColor, true, mask));
                tabs.add(rightLegTab);
                if (!openPicker && previous != null && !previous.cyberRightLeg) {
                    applyGlow(uuid, "right_leg", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "right_leg", color, true, mask);
                }
            } else {
                applyGlow(uuid, "right_leg", -1, false, mask);
                if (rightLegTab != null) {
                    tabs.remove(rightLegTab);
                }
            }

            if (VisualConfig.glowEnabled() && VisualConfig.showCyberLegs() && newState.cyberLeftLeg && !newState.syntheticSkin) {
                int color = ColoredSkinGlowLayerAPI.getLeftLegColor(uuid);
                leftLegTab = new ColorPickerScreen.ColorTab(Component.literal("Left Leg"), color, (newColor) -> applyGlow(uuid, "left_leg", newColor, true, mask));
                tabs.add(leftLegTab);
                if (!openPicker && previous != null && !previous.cyberLeftLeg) {
                    applyGlow(uuid, "left_leg", -65536, true, mask);
                } else if (!openPicker) {
                    applyGlow(uuid, "left_leg", color, true, mask);
                }
            } else {
                applyGlow(uuid, "left_leg", -1, false, mask);
                if (leftLegTab != null) {
                    tabs.remove(leftLegTab);
                }
            }

            if ((headTab != null || bodyTab != null || rightArmTab != null || leftArmTab != null || rightLegTab != null || leftLegTab != null) && openPicker) {
                ColorPickerAPI.open(Component.literal("Customize Glow Colors"), tabs);
            }

        }
    }

    private static void applyGlow(UUID uuid, String limb, int argbColor, boolean enable, ResourceLocation mask) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player != null) {
            switch (limb.toLowerCase()) {
                case "head" -> ColoredSkinGlowLayerAPI.setHeadGlowColored(uuid, mask, argbColor, enable);
                case "body" -> ColoredSkinGlowLayerAPI.setBodyGlowColored(uuid, mask, argbColor, enable);
                case "right_arm" -> ColoredSkinGlowLayerAPI.setRightArmGlowColored(uuid, mask, argbColor, enable);
                case "left_arm" -> ColoredSkinGlowLayerAPI.setLeftArmGlowColored(uuid, mask, argbColor, enable);
                case "right_leg" -> ColoredSkinGlowLayerAPI.setRightLegGlowColored(uuid, mask, argbColor, enable);
                case "left_leg" -> ColoredSkinGlowLayerAPI.setLeftLegGlowColored(uuid, mask, argbColor, enable);
            }

            DGLib.NETWORK.sendToServer(new GlowChangePacket(uuid, limb, argbColor, enable, mask));

        }
    }
}
