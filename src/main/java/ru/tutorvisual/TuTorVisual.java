package ru.tutorvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class TuTorVisual implements ClientModInitializer {

    private static final int PURPLE = 0xFFAA66FF;
    private static final int PANEL = 0xCC171321;
    private static final int WHITE = 0xFFFFFFFF;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((draw, tickCounter) -> {
            renderHud(draw);
        });
    }

    private void renderHud(DrawContext draw) {
        MinecraftClient mc = MinecraftClient.getInstance();

        if (mc.player == null || mc.options.hudHidden) {
            return;
        }

        int fps = MinecraftClient.getCurrentFps();
        int ping = mc.player.networkHandler
                .getPlayerListEntry(mc.player.getUuid()) != null
                ? mc.player.networkHandler
                .getPlayerListEntry(mc.player.getUuid())
                .getLatency()
                : 0;

        // Watermark
        draw.fill(10, 10, 145, 43, PANEL);
        draw.fill(10, 10, 13, 43, PURPLE);

        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("TuTor Visual"),
                20, 15, PURPLE
        );

        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("FPS: " + fps + "  Ping: " + ping),
                20, 28, WHITE
        );

        // Coordinates
        String coords = String.format(
                "XYZ: %.1f / %.1f / %.1f",
                mc.player.getX(),
                mc.player.getY(),
                mc.player.getZ()
        );

        draw.fill(10, 48, 175, 66, PANEL);
        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal(coords),
                16, 53, WHITE
        );

        // Keystrokes
        int x = 10;
        int y = draw.getScaledWindowHeight() - 75;

        draw.fill(x, y, x + 100, y + 65, PANEL);

        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("W"),
                x + 43, y + 5, PURPLE
        );

        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("A     S     D"),
                x + 20, y + 20, WHITE
        );

        draw.drawTextWithShadow(
                mc.textRenderer,
                Text.literal("TuTor Visual 1.0"),
                x + 10, y + 45, PURPLE
        );
    }
}
