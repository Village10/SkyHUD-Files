package net.village10.skyhud.config.categories.foraging;

import com.google.gson.annotations.Expose;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorBoolean;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorButton;
import io.github.notenoughupdates.moulconfig.annotations.ConfigEditorDraggableList;
import io.github.notenoughupdates.moulconfig.annotations.ConfigOption;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.village10.skyhud.config.Config;
import net.village10.skyhud.util.ScoreboardData;
import net.village10.skyhud.util.TabData;
import net.village10.skyhud.util.hud.HudOverlay;
import net.village10.skyhud.util.OverlayItem;
import net.village10.skyhud.util.hud.HudText;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class GalateaOverlay extends HudOverlay {

    public enum OverlayItem implements net.village10.skyhud.util.OverlayItem {
        BLANK("Blank", Text::empty),
        FOREST_WHISPERS("Forest Whispers", () -> TabData.getSpecific("Forest Whispers")),
        SWEEP("Beacon Cooldown", () -> TabData.getSpecific("Sweep")),
        FORAGING_FORTUNE("Foraging Fortune", () -> TabData.getSpecific("Foraging Fortune")),
        RESPIRATION("Respiration", () -> TabData.getSpecific("Respiration")),
        PRESSURE_RESISTANCE("Pressure Resistance", () -> TabData.getSpecific("Pressure Resistance")),
        MOONGLADE_BEACON("Moonglade Beacon", () -> TabData.getSpecific("Moonglade Beacon")),
        FIG_FORTUNE("Fig Fortune", () -> TabData.getSpecific("Fig Fortune")),
        MANGROVE_FORTUNE("Mangrove Fortune", () -> TabData.getSpecific("Mangrove Fortune")),
        COOLDOWN("Beacon Cooldown", () -> TabData.getSpecific("Cooldown")),
        AGATHA_CONTEST("Agatha Contest", () -> TabData.getSpecificWithException("Agatha's Contest", "Not in a contest.")),
        AGATHA_BRACKET("Agatha Bracket", () -> TabData.getSpecificWithException(" with ", null)),
        AGATHA_NEXT_BRACKET("Next Agatha Bracket", () -> TabData.getSpecificWithException(" requires ", null)),
        ENDS_IN("Ends In: (Agatha Contest)", () -> TabData.getSpecific("Ends In")),
        SHARD_TRAPS("Shard Traps", () -> TabData.getSpecificWithException("Shard Traps", "No Traps!")),
        TRAP_1("Trap 1", () -> TabData.getSpecificWithException("Trap 1", null)),
        TRAP_2("Trap 2", () -> TabData.getSpecificWithException("Trap 2", null)),
        TRAP_3("Trap 3", () -> TabData.getSpecificWithException("Trap 3", null)),
        TRAP_4("Trap 4", () -> TabData.getSpecificWithException("Trap 4", null)),
        TRAP_5("Trap 5", () -> TabData.getSpecificWithException("Trap 5", null));

        public final String displayName;
        public final Supplier<Text> value;

        OverlayItem(String displayName, Supplier<Text> value) {
            this.displayName = displayName;
            this.value = value;
        }

        @Override
        public Supplier<Text> getValue() {
            return value;
        }
    }

    public String titleName = "GALATEA";
    public boolean anchorRight = false;
    public Supplier<HudText> getElement = () -> Config.getConfig().hudElements.galateaOverlay;
    public String area = "Galatea";

    @Expose
    @ConfigOption(name = "Galatea Overlay", desc = "A Hud element that provides info when on Galatea.")
    @ConfigEditorBoolean
    public boolean enabled = true;

    @Expose
    @ConfigOption(name = "Title", desc = "Shows \"GALATEA\" on the overlay.")
    @ConfigEditorBoolean
    public boolean title = true;

    @ConfigOption(name = "Add Blank", desc = "Click to add a blank to the galatea display.")
    @ConfigEditorButton(buttonText = "Add")
    public transient Runnable addBlank = this::addBlank;

    @Expose
    @ConfigEditorDraggableList
    @ConfigOption(name="Order", desc = "Items on the custom scoreboard.")
    public List<OverlayItem> order = new ArrayList<>(Arrays.asList(
            OverlayItem.FOREST_WHISPERS,
            OverlayItem.SWEEP,
            OverlayItem.FORAGING_FORTUNE,
            OverlayItem.RESPIRATION,
            OverlayItem.PRESSURE_RESISTANCE,
            OverlayItem.BLANK,
            OverlayItem.MOONGLADE_BEACON,
            OverlayItem.FIG_FORTUNE,
            OverlayItem.MANGROVE_FORTUNE,
            OverlayItem.COOLDOWN,
            OverlayItem.BLANK,
            OverlayItem.AGATHA_CONTEST,
            OverlayItem.AGATHA_BRACKET,
            OverlayItem.AGATHA_NEXT_BRACKET,
            OverlayItem.ENDS_IN,
            OverlayItem.BLANK,
            OverlayItem.SHARD_TRAPS,
            OverlayItem.TRAP_1,
            OverlayItem.TRAP_2,
            OverlayItem.TRAP_3,
            OverlayItem.TRAP_3,
            OverlayItem.TRAP_4,
            OverlayItem.TRAP_5
    ));

    private void addBlank() {
        order.add(OverlayItem.BLANK);
    }
}
