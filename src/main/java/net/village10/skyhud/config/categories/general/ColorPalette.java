package net.village10.skyhud.config.categories.general;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorColour;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;
import io.github.notenoughupdates.moulconfig.ChromaColour;

public class ColorPalette {

    @ConfigEditorInfoText
    @ConfigOption(name = "Important!", desc = "Color pickers are currently broken visually, however they do change the palette colors correctly.")
    public String notWorking = "";

    @Expose
    @ConfigOption(name = "Primary", desc = "")
    @ConfigEditorColour
    public ChromaColour primary = ChromaColour.fromStaticRGB(255,255,255,255);

    @Expose
    @ConfigOption(name = "Secondary", desc = "")
    @ConfigEditorColour
    public ChromaColour secondary = ChromaColour.fromStaticRGB(0,255,255,255);

    @Expose
    @ConfigOption(name = "Accent", desc = "")
    @ConfigEditorColour
    public ChromaColour accent = ChromaColour.fromStaticRGB(255,0,255,255);

    @Expose
    @ConfigOption(name = "Background", desc = "")
    @ConfigEditorColour
    public ChromaColour background = ChromaColour.fromStaticRGB(0,0,0,255);
}