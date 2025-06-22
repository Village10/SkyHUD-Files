package net.village10.skyhud.config.categories.help.widgets;

import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class MoongladeBeaconWidget {
    @ConfigEditorInfoText
    @ConfigOption(name = "Fig Fortune", desc = "")
    public transient String figFortune = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Mangrove Fortune", desc = "")
    public transient String mangroveFortune = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Cooldown", desc = "")
    public transient String cooldown = "";
}
