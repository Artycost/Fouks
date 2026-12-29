package ru.dllq.client;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import com.mojang.blaze3d.systems.RenderSystem;

/** Installs the custom sky pass after vanilla has prepared the sky framebuffer. */
public final class SkyRenderer {
    private SkyRenderer() {}

    public static void register() {
        WorldRenderEvents.AFTER_SKY.register(SkyRenderer::render);
    }

    private static void render(WorldRenderContext context) {
        float time = (context.world().getTime() % 24000L) / 24000.0f;
        float pulse = (float) (Math.sin(time * Math.PI * 2.0) * 0.08 + 0.08);
        RenderSystem.setShaderColor(0.42f + pulse, 0.12f + pulse, 0.72f + pulse, 1.0f);
    }
}
