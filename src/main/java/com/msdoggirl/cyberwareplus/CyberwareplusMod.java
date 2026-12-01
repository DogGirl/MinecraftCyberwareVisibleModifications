
package com.msdoggirl.cyberwareplus;


import com.msdoggirl.cyberwareplus.config.CyberwarePlusConfig;
import net.minecraftforge.fml.common.Mod;


@Mod("cyberwareplus")
public class CyberwareplusMod {

    public CyberwareplusMod() {
        CyberwarePlusConfig.register();
        NetworkHandler.init();
    }
}
