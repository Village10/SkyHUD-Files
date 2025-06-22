package net.village10.skyhud.hud;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.ScoreboardData;
import net.village10.skyhud.util.hud.HudOverlay;
import net.village10.skyhud.util.hud.HudText;
import net.village10.skyhud.util.OverlayItem;
import net.village10.skyhud.util.TabData;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

        for (HudOverlay overlay : HudOverlay.overlays) {
            if (overlay.getEnabled() && (Objects.equals(overlay.getArea(), TabData.area) || Objects.equals(overlay.getArea(), "Any")) && !overlay.getOrder().isEmpty()) {
                List<Text> textList = new ArrayList<>();
                if (overlay.getTitle()) {
                    textList.add(Text.literal(overlay.getTitleName()).withColor(Config.getConfig().general.colorPalette.accent.getEffectiveColourRGB()).formatted(Formatting.BOLD));
                }
                for (OverlayItem<?> item : overlay.getOrder()) {
                    textList.add(item.getValue().get());
                }

                overlay.getElement().get().setLines(
                        textList.toArray(new Text[0]),
                        overlay::getEnabled,
                        overlay::setEnabled,
                        overlay.getTitle(),
                        overlay.getAnchorRight()
                );
            }
        }

        if (MinecraftClient.getInstance().currentScreen instanceof HudEditor) {
            client.gameRenderer.renderBlur();
        }

        HudElements elements = Config.getConfig().hudElements;

        if (!(MinecraftClient.getInstance().currentScreen instanceof GuiElementWrapper) && Config.getConfig().general.hudCustomization.hud && ScoreboardData.inSkyblock()) {
            for (HudText element : elements.getHudElements()) {
                if (element.isEnabled()) {
                    element.draw(context, textRenderer);
                }
            }
        }
    }
}
