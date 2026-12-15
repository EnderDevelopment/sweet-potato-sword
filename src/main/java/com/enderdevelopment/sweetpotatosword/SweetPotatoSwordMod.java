package com.enderdevelopment.sweetpotatosword;

import net.fabricmc.api.ModInitializer;

public class SweetPotatoSwordMod implements ModInitializer {
    public static final String MOD_ID = "sweetpotatosword";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
