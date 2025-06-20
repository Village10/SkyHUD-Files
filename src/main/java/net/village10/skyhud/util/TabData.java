package net.village10.skyhud.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import net.village10.skyhud.mixin.PlayerListAccessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TabData {

    public static List<Text> tabData = new ArrayList<Text>();

    public static void getTabData() {
        ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();

        if (networkHandler != null) {
            List<PlayerListEntry> playerList = networkHandler.getPlayerList()
                    .stream()
                    .sorted(PlayerListAccessor.getOrdering())
                    .toList();
            tabData = playerList.stream()
                    .map(PlayerListEntry::getDisplayName)
                    .filter(Objects::nonNull)
                    .map(text -> text.getString().isBlank() ? null : text)
                    .filter(Objects::nonNull)
                    .filter(text -> text.getString().contains(":"))
                    .toList();
        }
    }

    public static Text getSpecific(String data) {
        return tabData
                .stream()
                .filter(text -> text.getString().startsWith(data) || text.getString().startsWith(" " + data))
                .findFirst()
                .orElse(Text.literal("Enable " + data + " in /tablist"));
    }
}
