package net.village10.skyhud.config.general.groups;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;

import java.util.List;

public class Skills {
    public static OptionGroup group() {

        StateManager<Boolean> skillsState = StateManager.createSimple(
                false,
                () -> Config.INSTANCE.skills,
                val -> Config.INSTANCE.skills = val
        );

        Option<Boolean> skillsToggle = Option.<Boolean>createBuilder()
                .name(Text.of("Skills Tracker"))
                .description(OptionDescription.of(Text.of("A HUD component with information about the skill currently progressing.")))
                .stateManager(skillsState)
                .controller(TickBoxControllerBuilder::create)
                .build();

        return OptionGroup.createBuilder()
                .name(Text.of("Skills Tracker"))
                .options(List.of(skillsToggle))
                .build();
    }
}
