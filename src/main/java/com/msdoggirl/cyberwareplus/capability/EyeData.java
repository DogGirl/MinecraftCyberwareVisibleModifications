package com.msdoggirl.cyberwareplus.capability;

import net.minecraft.nbt.CompoundTag;

public class EyeData implements IEyeData {
    private int eyeHeight = 2;
    private int eyeCount = 2;
    private String style = "default";


    @Override
    public int getEyeHeight() {return eyeHeight;}

    @Override
    public int getEyeCount() {return eyeCount;}

    @Override
    public String getStyle() {return style;}

    @Override
    public void setEyeHeight(int eyeHeight) {this.eyeHeight = eyeHeight;}

    @Override
    public void setEyeCount(int eyeCount) {this.eyeCount = eyeCount;}

    @Override
    public void setStyle(String style) {this.style = style.isEmpty() ? "default" : style;}

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        nbt.putInt("EyeCount", eyeCount);
        nbt.putInt("EyeHeight", eyeHeight);
        nbt.putString("Style", style);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        eyeCount = nbt.getInt("EyeCount");
        eyeHeight = nbt.getInt("EyeHeight");
        style = nbt.contains("Style") ? nbt.getString("Style") : "default";
    }
}
