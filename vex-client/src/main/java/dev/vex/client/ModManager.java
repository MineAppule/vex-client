package dev.vex.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

/** Holds the on/off state of every Vex mod and saves it to config/vexclient.json. */
public final class ModManager {
    public enum VexMod {
        FPS("FPS Display", true),
        CPS("CPS Display", true),
        COORDS("Coordinates", false),
        KEYSTROKES("Keystrokes", true),
        TOGGLE_SPRINT("Toggle Sprint", false);

        public final String displayName;
        public boolean enabled;

        VexMod(String displayName, boolean enabled) {
            this.displayName = displayName;
            this.enabled = enabled;
        }
    }

    public static boolean firstRunDone = false;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("vexclient.json");
    }

    public static void load() {
        try {
            Path f = file();
            if (!Files.exists(f)) return;
            JsonObject o = GSON.fromJson(Files.readString(f), JsonObject.class);
            if (o == null) return;
            for (VexMod m : VexMod.values()) {
                if (o.has(m.name())) m.enabled = o.get(m.name()).getAsBoolean();
            }
            if (o.has("firstRunDone")) firstRunDone = o.get("firstRunDone").getAsBoolean();
        } catch (Exception e) {
            System.err.println("[Vex] Could not load config: " + e);
        }
    }

    public static void save() {
        try {
            JsonObject o = new JsonObject();
            for (VexMod m : VexMod.values()) o.addProperty(m.name(), m.enabled);
            o.addProperty("firstRunDone", firstRunDone);
            Files.writeString(file(), GSON.toJson(o));
        } catch (Exception e) {
            System.err.println("[Vex] Could not save config: " + e);
        }
    }
}
