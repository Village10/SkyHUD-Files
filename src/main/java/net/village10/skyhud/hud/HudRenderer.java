package net.village10.skyhud.hud;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.config.categories.misc.CustomScoreboard;
import net.village10.skyhud.util.HudText;
import net.village10.skyhud.util.TabData;

import java.util.ArrayList;
import java.util.List;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {

        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        var player = MinecraftClient.getInstance().player;

        if (player != null) {
            Config.getConfig().hudElements.coordinates.setLines(
                    new Text[]{Text.literal("Coords: ")
                            .setStyle(Style.EMPTY.withColor(Config.getConfig().general.colorPalette.secondary.getEffectiveColourRGB()))
                            .append(Text.literal((int) player.getX() + ", " + (int) player.getY() + ", " + (int) player.getZ())
                            .setStyle(Style.EMPTY.withColor(Config.getConfig().general.colorPalette.primary.getEffectiveColourRGB()))
                    )},
                    () -> Config.getConfig().misc.coordinates,
                    val -> Config.getConfig().misc.coordinates = val,
                    false,
                    false
                    );
        }

        Config.getConfig().hudElements.skills.setLines(
                new Text[] {
                        Text.literal("Area:").styled(s -> s.withColor(Formatting.AQUA)),
                        TabData.getSpecific("Area"),
                        TabData.getSpecific("Bank"),
                        TabData.getSpecific("Soulflow")
                },
                () -> Config.getConfig().misc.skills,
                val -> Config.getConfig().misc.skills = val,
                false,
                false
        );

        List<Text> textList = new ArrayList<>();
        if (Config.getConfig().misc.customScoreboard.title) {
            textList.add(Text.literal("§lSKYBLOCK").withColor(Config.getConfig().general.colorPalette.accent.getEffectiveColourRGB()));
        }
        for (CustomScoreboard.ScoreboardItem item : Config.getConfig().misc.customScoreboard.order) {
            textList.add(item.value.get());
        }

        Config.getConfig().hudElements.customScoreboard.setLines(
                textList.toArray(new Text[0]),
                () -> Config.getConfig().misc.customScoreboard.enabled,
                val -> Config.getConfig().misc.customScoreboard.enabled = val,
                Config.getConfig().misc.customScoreboard.anchorRight,
                Config.getConfig().misc.customScoreboard.anchorRight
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
