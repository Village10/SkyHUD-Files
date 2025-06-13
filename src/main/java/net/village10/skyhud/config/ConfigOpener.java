package net.village10.skyhud.config;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public class ConfigOpener {

    public static boolean openConfigNextTick = false;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openConfigNextTick) {
                openConfigNextTick = false;

                Screen current = MinecraftClient.getInstance().currentScreen;
                MinecraftClient.getInstance().setScreen(new ConfigBackground(current, ConfigScreen.getConfig()));
            }
        });
    }
}
