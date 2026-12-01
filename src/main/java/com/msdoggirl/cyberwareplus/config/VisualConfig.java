package com.msdoggirl.cyberwareplus.config;

import net.minecraft.resources.ResourceLocation;

public class VisualConfig {


    public static boolean anyVisualsEnabled() {
        return CyberwarePlusConfig.CLIENT.enableAllModifications.get();
    }

    public static boolean showCyberEye() {
        return anyVisualsEnabled() && CyberwarePlusConfig.CLIENT.showCyberEye.get();
    }

    public static boolean showCyberHeart() {
        return anyVisualsEnabled() && CyberwarePlusConfig.CLIENT.showCyberHeart.get();
    }

    public static boolean showCyberArms() {
        return anyVisualsEnabled() && CyberwarePlusConfig.CLIENT.showCyberArms.get();
    }

    public static String path(String style, int height, int count) {
        return "textures/skins/" + ("create_style".equals(style) ? "create_style" : "default") + "_" + height + "_" + count + ".png";
    }

    public static ResourceLocation glowMask(String style, int height, int count) {
        String mask = "create_style".equals(style) ? "create_style_glow_" + height + "_" + count
                : "default_glow_" + count + "_" + height;
        return ResourceLocation.fromNamespaceAndPath("dglib", "textures/skins/" + mask + ".png");
    }


    public static boolean showCyberLegs() {
        return anyVisualsEnabled() && CyberwarePlusConfig.CLIENT.showCyberLegs.get();
    }


    public static boolean glowEnabled() {
        return anyVisualsEnabled() && CyberwarePlusConfig.CLIENT.enableGlow.get();
    }
}
