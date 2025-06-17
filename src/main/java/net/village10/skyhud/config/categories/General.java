package net.village10.skyhud.config.categories;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.*;
import net.minecraft.client.MinecraftClient;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.hud.HudEditor;

public class General {
    @Expose
    @Accordion
    @ConfigOption(name = "HUD Customization", desc = "")
    public HudCustomization hudCustomization = new HudCustomization();

    public static class HudCustomization {
        @ConfigOption(name = "Open HUD Editor", desc = "Click to open the HUD editor screen")
        @ConfigEditorButton(buttonText = "Open")
        public transient Runnable openHudEditor = () -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null) {
                mc.setScreen(new HudEditor(Config.getConfig().hudElements.getHudElements()));
            }
        };

        @Expose
        @ConfigOption(name = "Enable HUD", desc = "Toggles the all HUD components.")
        @ConfigEditorBoolean
        public boolean hud = true;

        @Expose
        @ConfigOption(name = "HUD Spacing", desc = "Adjusts the space between lines of text in HUD elements.")
        @ConfigEditorSlider(minValue = 0, maxValue = 10, minStep = 1)
        public int hudSpacing = 4;

        @Expose
        @ConfigOption(name = "HUD Padding", desc = "Adjusts the padding of the text (Changes background size).")
        @ConfigEditorSlider(minValue = 0, maxValue = 10, minStep = 1)
        public int hudPadding = 4;

        @Expose
        @ConfigOption(name = "HUD Background Opacity", desc = "Adjusts the opacity of the HUD background.")
        @ConfigEditorSlider(minValue = 0, maxValue = 100, minStep = 1)
        public int hudBackgroundOpacity = 50;
    }
}
