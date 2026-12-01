package com.ryouhei.teamVoice;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(Main.MOD_ID)
public class Main {
    public static final String MOD_ID = "teamvoice";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Main() {
        ModGameRules.init();
    }
}
