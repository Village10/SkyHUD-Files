package net.village10.skyhud.hud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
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

        net.village10.skyhud.hud.HudText coordinates = new net.village10.skyhud.hud.HudText(
                new Text[] {
                        Text.literal("Coords: " + x + ", " + y + ", " + z)
                },
                10,
                10
        );

        net.village10.skyhud.hud.HudText skills = new net.village10.skyhud.hud.HudText(
                new Text[] {
                        Text.literal("Combat 45:").styled(s -> s.withColor(Formatting.AQUA)),
                        Text.literal("XP to lvl 46: 453k")
                },
                10,
                40
        );

        if ((MinecraftClient.getInstance().currentScreen == null) && Config.getConfig().general.hudCustomization.hud) {
            if (Config.getConfig().misc.coordinates) {
                coordinates.draw(context, textRenderer);
            }
            if (Config.getConfig().misc.skills) {
                skills.draw(context, textRenderer);
            }
        }
    }
}
