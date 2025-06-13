package net.village10.skyhud.config;

import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.gui.YACLScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

public class ConfigBackground extends YACLScreen {
    public ConfigBackground(Screen parent, YetAnotherConfigLib config) {
        super(config, parent);
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, (Math.min(Math.max((int) (Config.INSTANCE.configBackgroundOpacity * 255 / 100), 0), 255) << 24));
    }
}
