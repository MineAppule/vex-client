package dev.vex.client.screen;

import dev.vex.client.FpsBoost;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class VexMenuScreen extends Screen {
    public VexMenuScreen() {
        super(Text.literal("Vex Client"));
    }

    @Override
    protected void init() {
        MinecraftClient mc = MinecraftClient.getInstance();
        int w = 200, h = 22, x = width / 2 - w / 2, y = height / 2 - 40;

        addDrawableChild(ButtonWidget.builder(Text.literal("Singleplayer"),
                b -> mc.setScreen(new SelectWorldScreen(this))).dimensions(x, y, w, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Multiplayer"),
                b -> mc.setScreen(new MultiplayerScreen(this))).dimensions(x, y + 26, w, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Mods"),
                b -> mc.setScreen(new ModsScreen(this))).dimensions(x, y + 52, w, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Boost FPS"), b -> {
            FpsBoost.apply(mc);
            b.setMessage(Text.literal("FPS Boost applied!"));
        }).dimensions(x, y + 78, w, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Options"),
                b -> mc.setScreen(new OptionsScreen(this, mc.options))).dimensions(x, y + 104, 98, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Quit"),
                b -> mc.scheduleStop()).dimensions(x + 102, y + 104, 98, h).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fillGradient(0, 0, width, height, 0xFF12081F, 0xFF4C1D95);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.getMatrices().push();
        ctx.getMatrices().scale(3f, 3f, 1f);
        ctx.drawCenteredTextWithShadow(textRenderer, "VEX CLIENT", width / 2 / 3, (height / 2 - 100) / 3, 0xFFC084FC);
        ctx.getMatrices().pop();
        ctx.drawCenteredTextWithShadow(textRenderer, "Minecraft 1.21.4", width / 2, height / 2 - 72, 0xFFA78BFA);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
