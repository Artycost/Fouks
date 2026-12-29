package ru.dllq.client;

import net.fabricmc.api.ClientModInitializer;

public class FoulsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SkyRenderer.register();
    }
}
