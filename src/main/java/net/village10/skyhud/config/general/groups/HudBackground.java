package net.village10.skyhud.config.general.groups;

import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.StateManager;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;

import java.util.List;

public class HudBackground {
    public static OptionGroup group() {

        StateManager<Integer> hudBackgroundOpacityState = StateManager.createSimple(
                50,
                () -> Config.INSTANCE.hudBackgroundOpacity,
                val -> Config.INSTANCE.hudBackgroundOpacity = val
        );

        StateManager<Integer> hudPaddingState = StateManager.createSimple(
                4,
                () -> Config.INSTANCE.hudPadding,
                val -> Config.INSTANCE.hudPadding = val
        );

        Option<Integer> hudBackgroundOpacitySlider = Option.<Integer>createBuilder()
                .name(Text.of("Opacity"))
                .description(OptionDescription.of(Text.of("Adjusts the opacity of the HUD component backgrounds.")))
                .stateManager(hudBackgroundOpacityState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(0, 100)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "%")))
                .build();

        Option<Integer> hudPaddingSlider = Option.<Integer>createBuilder()
                .name(Text.of("Padding"))
                .description(OptionDescription.of(Text.of("Adjusts the padding of the HUD component backgrounds.")))
                .stateManager(hudPaddingState)
                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                        .range(1, 8)
                        .step(1)
                        .valueFormatter(val -> Text.literal(val + "px")))
                .build();

        return OptionGroup.createBuilder()
                .name(Text.of("HUD Background"))
                .options(List.of(hudBackgroundOpacitySlider, hudPaddingSlider))
                .build();
    };
}
