package net.village10.skyhud.hud;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.HudText;
import net.village10.skyhud.util.TabData;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {

        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        var player = MinecraftClient.getInstance().player;

        if (player != null) {
            Config.getConfig().hudElements.coordinates.setLines(
                    new Text[]{Text.literal("Coords: " +
                            (int) player.getX() + ", " +
                            (int) player.getY() + ", " +
                            (int) player.getZ()
                    )},
                    () -> Config.getConfig().misc.coordinates,
                    val -> Config.getConfig().misc.coordinates = val
                    );
        }

        Config.getConfig().hudElements.skills.setLines(
                new Text[] {
                        Text.literal("Area:").styled(s -> s.withColor(Formatting.AQUA)),
                        Text.literal(TabData.getArea())
                },
                () -> Config.getConfig().misc.skills,
                val -> Config.getConfig().misc.skills = val
        );

        if (MinecraftClient.getInstance().currentScreen instanceof HudEditor) {
            client.gameRenderer.renderBlur();
        }

        HudElements elements = Config.getConfig().hudElements;

        if (!(MinecraftClient.getInstance().currentScreen instanceof GuiElementWrapper) && Config.getConfig().general.hudCustomization.hud) {
            for (HudText element : elements.getHudElements()) {
                if (element.isEnabled()) {
                    element.draw(context, textRenderer);
                }
            }
        }
    }
}
