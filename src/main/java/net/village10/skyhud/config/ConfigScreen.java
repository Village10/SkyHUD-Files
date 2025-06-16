package net.village10.skyhud.config;

import dev.isxander.yacl3.api.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.village10.skyhud.config.dungeons.DungeonsConfig;
import net.village10.skyhud.config.farming.FarmingConfig;
import net.village10.skyhud.config.general.GeneralConfig;
import net.village10.skyhud.config.mining.MiningConfig;
import net.village10.skyhud.config.misc.MiscConfig;
import java.util.List;

public class ConfigScreen {
    public ConfigScreen(Screen parent, MyModConfig config) {
        super(parent, config, Text.literal("My Mod Config"));
    }
}