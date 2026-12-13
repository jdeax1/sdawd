package com.malzemeiadesi;

import net.fabricmc.api.ModInitializer;

public class MalzemeIadesi implements ModInitializer {
    @Override
    public void onInitialize() {
        Config.get(); // ayar dosyası oyun açılırken oluşsun
    }
}
