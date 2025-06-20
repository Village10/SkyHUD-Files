package net.village10.skyhud.util;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.config.ConfigOpener;

public class TickHandler {

    private static int ticks;

    public static void init() {
        ticks = 0;
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ConfigOpener.tick();
            ticks += 1;
            if (ticks >= Config.getConfig().misc.advanced.tabDataUpdateTicks) {
                TabData.getTabData();
                ScoreboardData.getScoreboardData();
                ticks = 0;
            }
        });
    }
}
