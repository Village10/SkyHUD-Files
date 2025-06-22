package net.village10.skyhud.config.categories.help.widgets;

import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class ProfileWidget {

    @ConfigEditorInfoText
    @ConfigOption(name = "SB Level", desc = "")
    public transient String sbLevel = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Bank", desc = "")
    public transient String bank = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Soulflow", desc = "")
    public transient String soulflow = "";
}
