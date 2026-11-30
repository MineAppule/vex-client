package dev.vex.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.client.option.ParticlesMode;

/** One-click preset that trades looks for frames. */
public final class FpsBoost {
    public static void apply(MinecraftClient mc) {
        GameOptions o = mc.options;
        o.getViewDistance().setValue(8);
        o.getSimulationDistance().setValue(6);
        o.getGraphicsMode().setValue(GraphicsMode.FAST);
        o.getParticles().setValue(ParticlesMode.MINIMAL);
        o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
        o.getEntityShadows().setValue(false);
        o.getBobView().setValue(false);
        o.getAo().setValue(false);
        o.getBiomeBlendRadius().setValue(1);
        o.getMipmapLevels().setValue(0);
        o.getEntityDistanceScaling().setValue(0.75);
        o.getEnableVsync().setValue(false);
        o.getMaxFps().setValue(260); // 260 = unlimited
        o.write();
    }
}
