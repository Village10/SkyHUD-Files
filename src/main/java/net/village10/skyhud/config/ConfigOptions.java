package net.village10.skyhud.config;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.Social;
import io.github.notenoughupdates.moulconfig.annotations.*;
import io.github.notenoughupdates.moulconfig.common.MyResourceLocation;
import io.github.notenoughupdates.moulconfig.processor.ProcessedCategory;
import net.village10.skyhud.config.categories.general.General;
import net.village10.skyhud.config.categories.misc.Misc;
import net.village10.skyhud.hud.HudElements;

import java.util.List;

public class ConfigOptions extends io.github.notenoughupdates.moulconfig.Config {

    private static final MyResourceLocation modrinth = new MyResourceLocation("skyhud", "social/modrinth.png");

    @Expose
    public HudElements hudElements = new HudElements();

    @Override
    public String getTitle() {
        return "§b§lSkyHUD§f§r by Village10";
    }

    @Override
    public String formatCategoryName(ProcessedCategory category, boolean isSelected) {
        if (isSelected) {
            return "§b§l" + category.getDisplayName();
        } else if (category.getParentCategoryId() == null) {
            return "§7" + category.getDisplayName();
        } else {
            return "§8" + category.getDisplayName();
        }
    }

    @Override
    public List<Social> getSocials() {
        return List.of(Social.forLink("Modrinth", modrinth, "https://modrinth.com/mod/skyhud"));
    }

    @Expose
    @Category(name = "General", desc = "")
    public General general = new General();

    @Expose
    @Category(name = "Misc.", desc = "")
    public Misc misc = new Misc();
}
