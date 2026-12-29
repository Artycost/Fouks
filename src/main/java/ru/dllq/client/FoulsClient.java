package ru.dllq.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;

public class FoulsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SkyRenderer.register();
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> client.getWindow().setTitle("Fouls | 26.2 | Release (soon)"));
    }
}
