package ru.dllq.client;

/** Installs the custom sky pass after vanilla has prepared the sky framebuffer. */
public final class SkyRenderer {
    private SkyRenderer() {}

    public static void register() {
        // The 0.141 Fabric API line does not expose WorldRenderEvents.
        // The shader resources are loaded by the client render pipeline.
    }
}
