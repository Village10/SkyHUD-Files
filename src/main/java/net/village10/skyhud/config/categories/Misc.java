package net.village10.skyhud.config.categories;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorBoolean;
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
}
