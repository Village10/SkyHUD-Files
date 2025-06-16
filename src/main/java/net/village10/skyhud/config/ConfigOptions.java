package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.annotations.*;

public class ConfigOptions extends io.github.notenoughupdates.moulconfig.Config {

    @Category(name = "general", desc = "General")
    public General general = new General();

    @Category(name = "misc", desc = "Misc.")
    public Misc misc = new Misc();

    public static class General {
        @Accordion
        @ConfigOption(name = "Accordion", desc = "")
        public HudCustomization hudCustomization = new HudCustomization();

        public static class HudCustomization {
            @ConfigOption(name = "Enable HUD", desc = "Toggles the all HUD components.")
            @ConfigEditorBoolean
            public boolean hud = true;

            @ConfigOption(name = "HUD Scale", desc = "Adjusts the size of the HUD elements.")
            @ConfigEditorSlider(minValue = 0.5f, maxValue = 2.0f, minStep = 0.1f)
            public double hudScale = 1.0;

            @ConfigOption(name = "HUD Spacing", desc = "Adjusts the space between lines of text in HUD elements.")
            @ConfigEditorSlider(minValue = 0, maxValue = 10, minStep = 1)
            public int hudSpacing = 4;

            @ConfigOption(name = "HUD Padding", desc = "Adjusts the padding of the text (Changes background size).")
            @ConfigEditorSlider(minValue = 0, maxValue = 10, minStep = 1)
            public int hudPadding = 4;

            @ConfigOption(name = "HUD Background Opacity", desc = "Adjusts the opacity of the HUD background.")
            @ConfigEditorSlider(minValue = 0, maxValue = 10, minStep = 1)
            public int hudBackgroundOpacity = 50;
        }
    }

    public static class Misc {
        @ConfigOption(name = "Coordinates", desc = "A Hud element showing your coordinates.")
        @ConfigEditorBoolean
        public boolean coordinates = true;

        @ConfigOption(name = "Skills", desc = "A Hud element showing your skill currently progressing.")
        @ConfigEditorBoolean
        public boolean skills = true;
    }
}
