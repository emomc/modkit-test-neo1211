package com.emc.emcneo;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(EMCTestNeoForgeMod.MOD_ID)
public class EMCTestNeoForgeMod {
    public static final String MOD_ID = "emcneo";
    private static final Logger LOGGER = LogUtils.getLogger();

    public EMCTestNeoForgeMod(IEventBus modEventBus) {
        LOGGER.info("{} 已加载（Minecraft {}）", MOD_ID, "1.21.1");
    }
}
