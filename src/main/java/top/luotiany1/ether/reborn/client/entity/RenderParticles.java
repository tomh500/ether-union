package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityElfGreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.World;

public class RenderParticles {
    private static Minecraft mc = Minecraft.getMinecraft();
    private static World theWorld = RenderParticles.mc.theWorld;
    private static TextureManager renderEngine = RenderParticles.mc.renderEngine;

    public static EntityFX spawnParticle(String particleName, double par2, double par4, double par6, double par8, double par10, double par12) {
        if (mc != null && RenderParticles.mc.renderViewEntity != null && RenderParticles.mc.effectRenderer != null) {
            int var14 = RenderParticles.mc.gameSettings.particleSetting;
            if (var14 == 1 && RenderParticles.theWorld.rand.nextInt(3) == 0) {
                var14 = 2;
            }
            double var15 = RenderParticles.mc.renderViewEntity.posX - par2;
            double var17 = RenderParticles.mc.renderViewEntity.posY - par4;
            double var19 = RenderParticles.mc.renderViewEntity.posZ - par6;
            EntityElfGreen var21 = null;
            double var22 = 16.0;
            if (var15 * var15 + var17 * var17 + var19 * var19 > var22 * var22) {
                return null;
            }
            if (var14 > 1) {
                return null;
            }
            if (particleName.equals("elf")) {
                var21 = new EntityElfGreen(theWorld, par2, par4, par6, (float)par8, (float)par10, (float)par12);
            }
            RenderParticles.mc.effectRenderer.addEffect(var21);
            return var21;
        }
        return null;
    }
}

