package net.village10.skyhud.config.categories.help.widgets;

import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class StatsWidget {
    @ConfigEditorInfoText
    @ConfigOption(name = "Sweep", desc = "")
    public transient String sweep = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Foraging Fortune", desc = "")
    public transient String foragingFortune = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Respiration", desc = "")
    public transient String respiration = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Pressure Resistance", desc = "")
    public transient String pressureResistance = "";

}
