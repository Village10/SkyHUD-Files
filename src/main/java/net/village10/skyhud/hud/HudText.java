package net.village10.skyhud.hud;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;

public class HudText {
    private final int x;
    private final int y;
    private final int backgroundColor = Math.min(Math.max((int) (Config.getConfig().general.hudCustomization.hudBackgroundOpacity * 255 / 100), 0), 255) << 24;
    private final int padding = Config.getConfig().general.hudCustomization.hudPadding;
    private final Text[] lines;

    public HudText(Text[] lines, int x, int y) {
        this.lines = lines;
        this.x = x;
        this.y = y;
    }

    public void draw(DrawContext context, TextRenderer textRenderer) {
        float scale = (float) Config.getConfig().general.hudCustomization.hudScale / 9;
        int lineHeight = textRenderer.fontHeight;
        int spacing = Config.getConfig().general.hudCustomization.hudSpacing;

        int textHeight = (lineHeight + spacing) * lines.length - spacing;

        int maxWidth = 0;
        for (Text line : lines) {
            maxWidth = Math.max(maxWidth, textRenderer.getWidth(line));
        }

        int totalWidth = (int) ((maxWidth + padding * 2 + 4) * scale);
        int totalHeight = (int) ((textHeight + padding * 2 + 4) * scale);

        int left = (int) (x - (totalWidth - maxWidth * scale) / 2);
        int top = (int) (y - (totalHeight - textHeight * scale) / 2);

        context.fill(left, top, left + totalWidth, top + totalHeight, backgroundColor);

        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0);
        matrices.scale(scale, scale, 1f);

        int yOffset = 0;
        for (Text line : lines) {
            int color = line.getStyle().getColor() != null
                    ? line.getStyle().getColor().getRgb()
                    : 0xFFFFFF;

            context.drawText(textRenderer, line, 0, yOffset, color, true);
            yOffset += lineHeight + spacing;
        }

        matrices.pop();
    }
}
