package net.village10.skyhud.config.general;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.config.general.groups.ConfigMenu;
import net.village10.skyhud.config.general.groups.HudBackground;
import net.village10.skyhud.config.general.groups.HudMisc;

import java.util.List;

public class GeneralConfig {
    public static ConfigCategory category() {

        return ConfigCategory.createBuilder()
                .name(Text.of("General"))
                .groups(List.of(ConfigMenu.group(), HudBackground.group(), HudMisc.group()))
                .build();
    }
}
