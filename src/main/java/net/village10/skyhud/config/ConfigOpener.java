package net.village10.skyhud.config;

import io.github.notenoughupdates.moulconfig.gui.GuiElementWrapper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class ConfigOpener {

    public static boolean openConfigNextTick = false;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openConfigNextTick) {
                openConfigNextTick = false;
                var editor = Config.getManagedConfig().getEditor();
                MinecraftClient.getInstance().setScreen(new GuiElementWrapper(editor));
            }
        });
    }
}
