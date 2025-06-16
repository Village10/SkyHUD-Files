package net.village10.skyhud.config;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.*;

public class ConfigOptions extends io.github.notenoughupdates.moulconfig.Config {

    @Expose
    @Category(name = "General", desc = "")
    public General general = new General();

    @Expose
    @Category(name = "Misc.", desc = "")
    public Misc misc = new Misc();

    public static class General {
        @Expose
        @Accordion
        @ConfigOption(name = "HUD Customization", desc = "")
        public HudCustomization hudCustomization = new HudCustomization();

        public static class HudCustomization {
            @Expose
            @ConfigOption(name = "Enable HUD", desc = "Toggles the all HUD components.")
            @ConfigEditorBoolean
            public boolean hud = true;

            @Expose
            @ConfigOption(name = "HUD Scale", desc = "Adjusts the size of the HUD elements.")
            @ConfigEditorSlider(minValue = 0.5f, maxValue = 2.0f, minStep = 0.1f)
            public double hudScale = 1.0f;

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

    public static class Misc {
        @Expose
        @ConfigOption(name = "Coordinates", desc = "A Hud element showing your coordinates.")
        @ConfigEditorBoolean
        public boolean coordinates = true;

        @Expose
        @ConfigOption(name = "Skills", desc = "A Hud element showing your skill currently progressing.")
        @ConfigEditorBoolean
        public boolean skills = true;
    }
}
