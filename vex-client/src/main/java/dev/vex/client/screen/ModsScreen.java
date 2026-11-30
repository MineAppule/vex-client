package dev.vex.client.screen;

import dev.vex.client.FpsBoost;
import dev.vex.client.ModManager;
import dev.vex.client.ModManager.VexMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class ModsScreen extends Screen {
    private final Screen parent;

    public ModsScreen(Screen parent) {
        super(Text.literal("Mods"));
        this.parent = parent;
    }

    private static Text label(VexMod m) {
        return Text.literal(m.displayName + ": " + (m.enabled ? "ON" : "OFF"))
                .formatted(m.enabled ? Formatting.GREEN : Formatting.RED);
    }

    @Override
    protected void init() {
        int w = 150, h = 20, gap = 6;
        int startX = width / 2 - (w * 2 + gap) / 2;
        int startY = 50;
        VexMod[] mods = VexMod.values();

        for (int i = 0; i < mods.length; i++) {
            VexMod m = mods[i];
            int x = startX + (i % 2) * (w + gap);
            int y = startY + (i / 2) * (h + gap);
            addDrawableChild(ButtonWidget.builder(label(m), b -> {
                m.enabled = !m.enabled;
                b.setMessage(label(m));
                ModManager.save();
            }).dimensions(x, y, w, h).build());
        }

        int rows = (mods.length + 1) / 2;
        int by = startY + rows * (h + gap) + 10;
        addDrawableChild(ButtonWidget.builder(Text.literal("Boost FPS (low-lag preset)"), b -> {
            FpsBoost.apply(MinecraftClient.getInstance());
            b.setMessage(Text.literal("FPS Boost applied!"));
        }).dimensions(startX, by, w * 2 + gap, h).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"),
                b -> close()).dimensions(startX, by + h + gap, w * 2 + gap, h).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fillGradient(0, 0, width, height, 0xE012081F, 0xE04C1D95);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, "Vex Client - Mods", width / 2, 24, 0xFFC084FC);
    }

    @Override
    public void close() {
        MinecraftClient.getInstance().setScreen(parent);
    }
}
