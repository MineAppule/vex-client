package dev.vex.client;

import net.minecraft.client.MinecraftClient;

public final class ToggleSprint {
    public static void tick(MinecraftClient mc) {
        if (!ModManager.VexMod.TOGGLE_SPRINT.enabled) return;
        var p = mc.player;
        if (p == null || mc.currentScreen != null) return;
        if (mc.options.forwardKey.isPressed()
                && !p.isSneaking()
                && !p.horizontalCollision
                && p.getHungerManager().getFoodLevel() > 6) {
            p.setSprinting(true);
        }
    }
}
