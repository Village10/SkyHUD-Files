package net.village10.skyhud.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.HudText;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class HudEditor extends Screen {
    private final List<HudText> elements;
    private @Nullable HudText dragging = null;
    private @Nullable HudText selected = null;
    private double dragOffsetX = 0, dragOffsetY = 0;
    private boolean resizing = false;

    public HudEditor(List<HudText> elements) {
        super(Text.of("HUD Editor"));
        this.elements = elements;
    }

    @Override
    protected void init() {
        super.init();
    }

    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // No Blur on top of HUD elements
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return false;

        for (HudText element : elements) {
            element.computeSize(MinecraftClient.getInstance().textRenderer);
            if (element.containsHandle(mouseX, mouseY)) {
                if (selected != null) {
                    selected.selected = false;
                }
                dragging = element;
                selected = element;
                element.selected = true;
                element.setOriginalDimensions();
                dragOffsetX = mouseX - element.x;
                dragOffsetY = mouseY - element.y;
                resizing = true;
                return true;
            } else if (element.contains(mouseX, mouseY)) {
                if (selected != null) {
                    selected.selected = false;
                }
                dragging = element;
                selected = element;
                element.selected = true;
                dragOffsetX = mouseX - element.x;
                dragOffsetY = mouseY - element.y;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            dragging = null;
            resizing = false;
        };
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging != null && button == 0) {
            if (resizing) {
                dragging.computeScale(mouseX - dragOffsetX, mouseY - dragOffsetY);
            } else {
                dragging.x = (int) (mouseX - dragOffsetX);
                dragging.y = (int) (mouseY - dragOffsetY);
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) { // Escape Key
            if (selected != null) {
                selected.selected = false;
                selected = null;
            }
            Config.save();
            close();
            return true;
        } else if ((keyCode == 259 || keyCode == 261) && selected != null) { // Backspace or Delete
            selected.setEnabled(false);
            selected.selected = false;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    public void close() {
        client.setScreen(null);
    }
}
