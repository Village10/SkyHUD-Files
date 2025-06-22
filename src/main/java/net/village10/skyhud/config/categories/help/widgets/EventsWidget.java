package net.village10.skyhud.config.categories.help.widgets;

import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class EventsWidget {
    @ConfigEditorInfoText
    @ConfigOption(name = "Ends In", desc = "")
    public transient String endsIn = "";
}
