package net.village10.skyhud.config.categories.general;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.*;

public class General {

    @Expose
    @Accordion
    @ConfigOption(name = "HUD Customization", desc = "")
    public HudCustomization hudCustomization = new HudCustomization();

    @Expose
    @Accordion
    @ConfigOption(name = "Color Palette", desc = "")
    public ColorPalette colorPalette = new ColorPalette();
}
