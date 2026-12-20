package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityGhasquid;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelGhast;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class RenderGhasquid
extends RenderLiving {
    private static final ResourceLocation ghastTextures = new ResourceLocation("ether:textures/entity/ghast_oblivion.png");
    private static final ResourceLocation ghastShootingTextures = new ResourceLocation("ether:textures/entity/ghast_waterball.png");

    public RenderGhasquid() {
        super((ModelBase)new ModelGhast(), 0.5f);
    }

    protected ResourceLocation func_110867_a(EntityGhasquid par1EntityGhasquid) {
        return par1EntityGhasquid.func_110182_bF() ? ghastShootingTextures : ghastTextures;
    }

    protected void preRenderGhast(EntityGhasquid par1EntityGhasquid, float par2) {
        float f1 = ((float)par1EntityGhasquid.prevAttackCounter + (float)(par1EntityGhasquid.attackCounter - par1EntityGhasquid.prevAttackCounter) * par2) / 20.0f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        f1 = 1.0f / (f1 * f1 * f1 * f1 * f1 * 2.0f + 1.0f);
        float f2 = (8.0f + f1) / 2.0f;
        float f3 = (8.0f + 1.0f / f1) / 2.0f;
        GL11.glScalef((float)f3, (float)f2, (float)f3);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    protected void preRenderCallback(EntityLivingBase par1EntityLivingBase, float par2) {
        this.preRenderGhast((EntityGhasquid)par1EntityLivingBase, par2);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.func_110867_a((EntityGhasquid)par1Entity);
    }
}

