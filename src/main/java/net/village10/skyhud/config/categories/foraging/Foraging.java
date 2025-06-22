package net.village10.skyhud.config.categories.foraging;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.Accordion;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;

public class Foraging {

    @Expose
    @Accordion
    @ConfigOption(name = "Galatea Overlay", desc = "")
    public GalateaOverlay galateaOverlay = new GalateaOverlay();
}
