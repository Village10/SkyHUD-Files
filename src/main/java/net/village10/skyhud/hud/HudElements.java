package net.village10.skyhud.hud;

import com.google.gson.annotations.Expose;
import net.minecraft.text.Text;
import net.village10.skyhud.util.HudText;

import java.util.ArrayList;
import java.util.List;

public class HudElements {

    private final Text[] loading = new Text[]{Text.literal("Loading...")};

    @Expose
    public HudText coordinates = new HudText(
            loading,
            10,
            10,
            1
    );

    @Expose
    public HudText skills = new HudText(
            loading,
            10,
            10,
            1
    );

    @Expose
    public HudText customScoreboard = new HudText(
            loading,
            10,
            10,
            1
    );

    public List<HudText> getHudElements() {
        return new ArrayList<>(List.of(
                this.skills,
                this.coordinates,
                this.customScoreboard
        ));
    };
}
