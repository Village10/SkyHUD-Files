package net.village10.skyhud.config.categories.misc;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.Accordion;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorBoolean;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorSlider;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class Misc {
    @Expose
    @ConfigOption(name = "Coordinates", desc = "A Hud element showing your coordinates.")
    @ConfigEditorBoolean
    public boolean coordinates = true;

    @Expose
    @ConfigOption(name = "Skills", desc = "A Hud element showing your skill currently progressing.")
    @ConfigEditorBoolean
    public boolean skills = true;

    @Expose
    @Accordion
    @ConfigOption(name = "Custom Scoreboard", desc = "")
    public CustomScoreboard customScoreboard = new CustomScoreboard();

    @Expose
    @Accordion
    @ConfigOption(name = "Advanced", desc = "")
    public Advanced advanced = new Advanced();

    public static class Advanced {
        @Expose
        @ConfigOption(name = "Tab Data Ticks", desc = "How often HUD should be updated from the tab data.")
        @ConfigEditorSlider(minValue = 10, maxValue = 1000, minStep = 10)
        public int tabDataUpdateTicks = 40;
    }
}
