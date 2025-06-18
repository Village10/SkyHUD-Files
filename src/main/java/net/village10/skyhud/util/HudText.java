package net.village10.skyhud.util;

import com.google.gson.annotations.Expose;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.hud.HudEditor;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class HudText {
    @Expose
    public int x, y;

    @Expose
    public float scale = 1.0f;  // Use per-element scale

    public int width = -1, height = -1;
    private int backgroundColor;
    private int padding;
    private Text[] lines;
    private final int thickness = 1;
    private static final int HANDLE_SIZE = 4;
    private int handleLeft = x + this.width - HANDLE_SIZE / 2 - thickness;
    private int handleTop = y + this.height - HANDLE_SIZE / 2 - thickness;
    private transient Supplier<Boolean> getEnabled;
    private transient Consumer<Boolean> setEnabled;
    public Boolean selected = false;
    public Integer originalWidth;
    public Integer originalHeight;
    public Float originalScale;

    public HudText() {}

    public HudText(Text[] lines, int x, int y, float scale) {
        this.lines = lines;
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    public void setOriginalDimensions() {
        computeSize(MinecraftClient.getInstance().textRenderer);
        this.originalScale = this.scale;
        this.originalWidth = this.width;
        this.originalHeight = this.height;
    }

    public void setLines(Text[] lines, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        this.getEnabled = getter;
        this.setEnabled = setter;
        this.lines = lines;
        padding = Config.getConfig().general.hudCustomization.hudPadding;
        backgroundColor = Math.min(Math.max((int) (Config.getConfig().general.hudCustomization.hudBackgroundOpacity * 255 / 100), 0), 255) << 24;
    }

    public boolean isEnabled() {
        return getEnabled != null && getEnabled.get();
    }

    public void setEnabled(boolean enabled) {
        if (setEnabled != null) setEnabled.accept(enabled);
    }

    public void draw(DrawContext context, TextRenderer textRenderer) {
        computeSize(textRenderer);

        int lineHeight = textRenderer.fontHeight;
        int spacing = Config.getConfig().general.hudCustomization.hudSpacing;

        // Draw background box (match scaled size)
        context.fill(x, y, x + this.width, y + this.height, backgroundColor);

        // Handle area (not scaled, so use unscaled coordinates)
        handleLeft = x + this.width - HANDLE_SIZE / 2 - thickness;
        handleTop = y + this.height - HANDLE_SIZE / 2 - thickness;

        int handleColor;
        int borderColor;
        if (this.selected) {
            borderColor = 0xFF9AC9E3;
            handleColor = 0xFFC1DFF6;
        } else {
            borderColor = 0xFFAAAAAA;
            handleColor = 0xFFFFFFFF;
        }

        // Draw outline when in editor
        if (MinecraftClient.getInstance().currentScreen instanceof HudEditor) {
            context.fill(x, y, x + this.width, y + thickness, borderColor); // Top
            context.fill(x, y + this.height - thickness, x + this.width, y + this.height, borderColor); // Bottom
            context.fill(x, y, x + thickness, y + this.height, borderColor); // Left
            context.fill(x + this.width - thickness, y, x + this.width, y + this.height, borderColor); // Right
            context.fill(handleLeft, handleTop, handleLeft + HANDLE_SIZE, handleTop + HANDLE_SIZE, handleColor); // Handle
        }

        // Draw text and scale
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0);
        matrices.scale(this.scale, this.scale, 1f);

        int yOffset = padding;
        for (Text line : lines) {
            int color = line.getStyle().getColor() != null
                    ? line.getStyle().getColor().getRgb()
                    : 0xFFFFFF;

            context.drawText(textRenderer, line, padding, yOffset, color, true);
            yOffset += lineHeight + spacing;
        }

        matrices.pop();
    }

    public boolean contains(double mouseX, double mouseY) {
        computeSize(MinecraftClient.getInstance().textRenderer);
        return mouseX >= x && mouseX <= x + width &&
                mouseY >= y && mouseY <= y + height;
    }

    public boolean containsHandle(double mouseX, double mouseY) {
        computeSize(MinecraftClient.getInstance().textRenderer);
        return mouseX >= handleLeft && mouseX <= handleLeft + HANDLE_SIZE &&
                mouseY >= handleTop && mouseY <= handleTop + HANDLE_SIZE;
    }

    public void computeSize(TextRenderer textRenderer) {
        int lineHeight = textRenderer.fontHeight;
        int spacing = Config.getConfig().general.hudCustomization.hudSpacing;

        int textHeight = (lineHeight + spacing) * lines.length - spacing;

        int maxWidth = 0;
        for (Text line : lines) {
            maxWidth = Math.max(maxWidth, textRenderer.getWidth(line));
        }

        width = (int) ((maxWidth + padding * 2) * this.scale);
        height = (int) ((textHeight + padding * 2) * this.scale);
    }

    public void computeScale(double x, double y) {
        computeSize(MinecraftClient.getInstance().textRenderer);
        float scaleX = (float)((this.originalWidth + x - this.x) / this.originalWidth);
        float scaleY = (float)((this.originalHeight + y - this.y) / this.originalHeight);

        scaleX = Math.max(scaleX, 0.3f);
        scaleY = Math.max(scaleY, 0.3f);

        this.scale = this.originalScale * Math.min(scaleX, scaleY);
    }
}


