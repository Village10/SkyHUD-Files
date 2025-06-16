package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.core.Option;

public class Config {
    public Option.BooleanOption enableFeature;
    public Option.IntOption someNumber;

    public Config() {
        super("config");

        // Initialize options
        enableFeature = OptionBuilder.createBoolean()
                .name("Enable Feature")
                .description("Toggle the feature on or off")
                .defaultValue(true)
                .build();
        someNumber = OptionBuilder.createInt()
                .name("Some Number")
                .description("An integer option")
                .defaultValue(5)
                .min(0)
                .max(10)
                .build();

        // Add options to config
        addOption(enableFeature);
        addOption(someNumber);
    }
}
