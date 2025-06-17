package net.village10.skyhud.hud;

import com.google.gson.annotations.Expose;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class HudElements {

    private final Text[] loading = new Text[]{Text.literal("Loading...")};

    @Expose
    public net.village10.skyhud.hud.HudText coordinates = new net.village10.skyhud.hud.HudText(
            loading,
            10,
            10,
            1
    );

    @Expose
    public net.village10.skyhud.hud.HudText skills = new net.village10.skyhud.hud.HudText(
            loading,
            10,
            40,
            1
    );

    public List<HudText> getHudElements() {
        return new ArrayList<>(List.of(
                this.skills,
                this.coordinates
        ));
    };
}
