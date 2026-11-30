package dev.vex.client.hud;

import dev.vex.client.ModManager.VexMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;

import java.util.ArrayDeque;
import java.util.Deque;

public final class VexHud {
    private static final Deque<Long> CLICKS = new ArrayDeque<>();
    private static boolean wasDown = false;

    /** Counts left clicks (checked every tick, so very high CPS is slightly under-reported). */
    public static void tick(MinecraftClient mc) {
        boolean down = mc.options.attackKey.isPressed();
        if (down && !wasDown) CLICKS.addLast(System.currentTimeMillis());
        wasDown = down;
    }

    private static int cps() {
        long now = System.currentTimeMillis();
        while (!CLICKS.isEmpty() && now - CLICKS.peekFirst() > 1000) CLICKS.pollFirst();
        return CLICKS.size();
    }

    public static void render(DrawContext ctx, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden || mc.getDebugHud().shouldShowDebugHud()) return;

        int y = 6;
        if (VexMod.FPS.enabled) y = line(ctx, mc, "FPS: " + mc.getCurrentFps(), y);
        if (VexMod.CPS.enabled) y = line(ctx, mc, "CPS: " + cps(), y);
        if (VexMod.COORDS.enabled) {
            y = line(ctx, mc, String.format("XYZ: %.0f / %.0f / %.0f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ()), y);
        }
        if (VexMod.KEYSTROKES.enabled) keystrokes(ctx, mc);
    }

    private static int line(DrawContext ctx, MinecraftClient mc, String text, int y) {
        int w = mc.textRenderer.getWidth(text);
        ctx.fill(4, y - 2, 4 + w + 4, y + 10, 0x90000000);
        ctx.drawTextWithShadow(mc.textRenderer, text, 6, y, 0xFFC084FC);
        return y + 14;
    }

    private static void keystrokes(DrawContext ctx, MinecraftClient mc) {
        int s = 22;
        int x = 8;
        int y = ctx.getScaledWindowHeight() / 2 - 20;
        key(ctx, mc, mc.options.forwardKey, x + s, y);
        key(ctx, mc, mc.options.leftKey, x, y + s);
        key(ctx, mc, mc.options.backKey, x + s, y + s);
        key(ctx, mc, mc.options.rightKey, x + s * 2, y + s);
    }

    private static void key(DrawContext ctx, MinecraftClient mc, KeyBinding k, int x, int y) {
        boolean down = k.isPressed();
        ctx.fill(x, y, x + 20, y + 20, down ? 0xC0A855F7 : 0x90000000);
        String label = k.getBoundKeyLocalizedText().getString();
        if (label.length() > 2) label = label.substring(0, 1);
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawTextWithShadow(mc.textRenderer, label, x + 10 - tw / 2, y + 6, 0xFFFFFFFF);
    }
}
