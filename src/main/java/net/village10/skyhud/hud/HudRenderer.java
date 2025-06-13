package net.village10.skyhud.hud;

import dev.isxander.yacl3.gui.YACLScreen;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.village10.skyhud.config.Config;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        Screen current = MinecraftClient.getInstance().currentScreen;

        int x = (int) client.player.getX();
        int y = (int) client.player.getY();
        int z = (int) client.player.getZ();

        net.village10.skyhud.hud.HudText helloText = new net.village10.skyhud.hud.HudText(
                "Coords: " + x + ", " + y + ", " + z,
                10,
                10,
                0xFFFFFFFF,
                (Math.min(Math.max((int) (Config.INSTANCE.hudBackgroundOpacity * 255 / 100), 0), 255) << 24),
                Config.INSTANCE.hudPadding
        );

        if (!(current instanceof YACLScreen) && Config.INSTANCE.hud) {
            if (Config.INSTANCE.coordinates) {
                helloText.draw(context, textRenderer, (float) Config.INSTANCE.hudTextSize / 9);
            }
        }
    }
}
