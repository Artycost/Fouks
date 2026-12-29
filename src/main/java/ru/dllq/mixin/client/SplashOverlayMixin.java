package ru.dllq.mixin.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public final class SplashOverlayMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void fouls$renderBrand(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        int pulse = (int) (0xA0 + Math.sin(System.currentTimeMillis() * 0.004) * 0x30);
        int bar = (int) (Math.sin(System.currentTimeMillis() * 0.006) * 28.0 + 36.0);
        int left = width / 2 - 90;
        int top = height / 2 + 18;
        context.fill(left, top, left + 180, top + 3, 0x55301855);
        context.fill(left, top, left + bar * 5, top + 3, 0xFFD06BFF);
        context.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer,
                Text.literal("FOULS"), width / 2, height / 2 - 28, (pulse << 24) | 0xC77DFF);
        context.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer,
                Text.literal("Release (soon)"), width / 2, height / 2 - 12, 0xD8B4FE);
    }
}
