package dev.vex.client;

import dev.vex.client.hud.VexHud;
import dev.vex.client.screen.ModsScreen;
import dev.vex.client.screen.VexMenuScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class VexClient implements ClientModInitializer {
    public static final String NAME = "Vex Client";
    private static KeyBinding modsKey;

    @Override
    public void onInitializeClient() {
        ModManager.load();

        // Auto-apply the FPS preset the very first time the client runs.
        if (!ModManager.firstRunDone) {
            ModManager.firstRunDone = true;
            ModManager.save();
            MinecraftClient.getInstance().execute(() -> FpsBoost.apply(MinecraftClient.getInstance()));
        }

        modsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.vexclient.mods", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.vexclient"));

        HudRenderCallback.EVENT.register(VexHud::render);

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            VexHud.tick(mc);
            ToggleSprint.tick(mc);
            while (modsKey.wasPressed()) {
                if (mc.currentScreen == null) mc.setScreen(new ModsScreen(null));
            }
        });

        // Replace the vanilla title screen with the Vex menu.
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (screen instanceof TitleScreen) {
                client.execute(() -> client.setScreen(new VexMenuScreen()));
            }
        });
    }
}
