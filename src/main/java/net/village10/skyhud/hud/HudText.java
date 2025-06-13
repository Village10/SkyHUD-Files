package net.village10.skyhud.hud;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class HudText {
    private final String text;
    private final int x;
    private final int y;
    private final int textColor;
    private final int backgroundColor;
    private final int padding;

    public HudText(String text, int x, int y, int textColor, int backgroundColor, int padding) {
        this.text = text;
        this.x = x;
        this.y = y;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.padding = padding;
    }

    public HudText(String text, int x, int y, int textColor, int backgroundColor) {
        this(text, x, y, textColor, backgroundColor, 2);
    }

    public void draw(DrawContext context, TextRenderer textRenderer, float scale) {
        int textWidth = textRenderer.getWidth(text);
        int textHeight = textRenderer.fontHeight;

        int scaledPadding = (int)(padding);
        int totalWidth = (int)((textWidth + scaledPadding * 2 + 4) * scale);
        int totalHeight = (int)((textHeight + scaledPadding * 2 + 4) * scale);

        // Now x, y is text's top-left — offset background to center on text
        int left = (int)(x - (totalWidth - textWidth * scale) / 2);
        int top = (int)(y - (totalHeight - textHeight * scale) / 2);

        // Draw background rectangle (unscaled)
        context.fill(left, top, left + totalWidth, top + totalHeight, backgroundColor);

        // Apply transform for scaled text at (x, y)
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0); // text top-left
        matrices.scale(scale, scale, 1f);

        // Draw text relative to scaled origin
        context.drawText(textRenderer, text, 0, 0, textColor, true);

        matrices.pop();
    }


}
