package com.example.aibridge;

import net.neoforged.fml.common.Mod;

@Mod(AiBridgeMod.MODID)
public class AiBridgeMod {
    public static final String MODID = "aibridge";

    public AiBridgeMod() {
        ChatListener.init();
        HttpWorker.start();
    }
}
