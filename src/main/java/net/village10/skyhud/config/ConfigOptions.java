package net.village10.skyhud.config;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.Social;
import io.github.notenoughupdates.moulconfig.annotations.*;
import io.github.notenoughupdates.moulconfig.common.MyResourceLocation;
import io.github.notenoughupdates.moulconfig.processor.ProcessedCategory;
import net.fabricmc.loader.api.FabricLoader;
import net.village10.skyhud.SkyHUD;
import net.village10.skyhud.config.categories.foraging.Foraging;
import net.village10.skyhud.config.categories.general.General;
import net.village10.skyhud.config.categories.help.Help;
import net.village10.skyhud.config.categories.misc.Misc;
import net.village10.skyhud.hud.HudElements;

import java.util.List;

public class ConfigOptions extends io.github.notenoughupdates.moulconfig.Config {

    private static final MyResourceLocation modrinth = new MyResourceLocation("skyhud", "social/modrinth.png");
    private static final MyResourceLocation github = new MyResourceLocation("skyhud", "social/github.png");

    @Expose
    public HudElements hudElements = new HudElements();

    @Override
    public String getTitle() {
        String version = FabricLoader.getInstance()
                .getModContainer(SkyHUD.MOD_ID)
                .get()
                .getMetadata()
                .getVersion()
                .getFriendlyString();
        return "§b§lSkyHUD§f§r v" + version  +" by Village10";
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
        return List.of(
                Social.forLink("Modrinth", modrinth, "https://modrinth.com/mod/skyhud"),
                Social.forLink("Github", github, "https://https://github.com/Village10/SkyHUD/")
                );
    }

    @Expose
    @Category(name = "General", desc = "")
    public General general = new General();

    @Expose
    @Category(name = "Foraging", desc = "")
    public Foraging foraging = new Foraging();

    @Expose
    @Category(name = "Misc.", desc = "")
    public Misc misc = new Misc();

    @Expose
    @Category(name = "Help", desc="")
    public Help help = new Help();
}
