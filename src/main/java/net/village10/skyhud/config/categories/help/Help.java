package net.village10.skyhud.config.categories.help;

import io.github.notenoughupdates.moulconfig.annotations.Accordion;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorButton;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorInfoText;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;
import net.minecraft.client.MinecraftClient;
import net.village10.skyhud.config.categories.help.widgets.*;

public class Help {
    @ConfigEditorInfoText
    @ConfigOption(name = "Enable Tablist", desc = "If something says to enable ____ in /tablist, search this menu for it (Top Right). " +
            "If it is an accordion(Group), it is a widget, if it is in a accordion, then it is a setting inside a widget.")
    public transient String enableTablist = "";

    @ConfigOption(name = "Tablist", desc = "Once you know where it is, open /tablist, and enable the widget " +
            "(If it is inside a widget, you will have to right click on that widget)")
    @ConfigEditorButton(buttonText = "Open")
    public transient Runnable tablist = () -> {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player.networkHandler.sendChatCommand("tablist");
        }
    };

    @ConfigEditorInfoText
    @ConfigOption(name = "Important!", desc = "Make sure after enabling it that it is shown when you press tab (Preview at top of Tablist). " +
            "If it is not, hover over the hopper and change it's priority.")
    public transient String enableTablist2 = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Important!", desc = "You may need to enable third column (Bookshelf) in the tablist menu in order to fit widgets. You may also need to disable spacing in some widgets.")
    public transient String enableTablist3 = "";

    @ConfigEditorInfoText
    @ConfigOption(name = "Agatha / Traps", desc = "If the Galatea Overlay is saying not in a contest or no traps, make sure they are in your tablist with the steps above.")
    public transient String agathaAndTraps = "";

    @Accordion
    @ConfigOption(name = "General Widget", desc = "")
    public transient ProfileWidget profileWidget = new ProfileWidget();

    @Accordion
    @ConfigOption(name = "Stats Widget", desc = "")
    public transient StatsWidget statsWidget = new StatsWidget();

    @Accordion
    @ConfigOption(name = "Moonglade Beacon Widget", desc = "")
    public transient MoongladeBeaconWidget moongladeBeaconWidget = new MoongladeBeaconWidget();

    @Accordion
    @ConfigOption(name = "Events Widget", desc = "")
    public transient EventsWidget eventsWidget = new EventsWidget();

    @Accordion
    @ConfigOption(name = "Agatha's Contest Widget", desc = "")
    public transient AgathasContestWidget agathasContestWidget = new AgathasContestWidget();

    @Accordion
    @ConfigOption(name = "Shard Traps Widget", desc = "")
    public transient ShardTrapsWidget shardTrapsWidget = new ShardTrapsWidget();

}
