package net.village10.skyhud.config.misc;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.Labels;

import java.util.List;

public class MiscConfig {
    public static ConfigCategory category() {

        StateManager<Boolean> coordinatesState = StateManager.createSimple(
                true,
                () -> Config.INSTANCE.coordinates,
                val -> Config.INSTANCE.coordinates = val
        );

        Option<Boolean> coordinatesToggle = Option.<Boolean>createBuilder()
                .name(Text.of("Coordinates"))
                .description(OptionDescription.of(Text.of("Enable a HUD element with your coordinates.")))
                .stateManager(coordinatesState)
                .controller(TickBoxControllerBuilder::create)
                .build();

        return ConfigCategory.createBuilder()
                .name(Text.of("Misc."))
                .options(List.of(coordinatesToggle))
                .build();
    }
}
