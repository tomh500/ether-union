package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityDestroyer;
import top.luotiany1.ether.reborn.client.entity.ModelDestroyer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class RenderDestroyer
extends RenderLiving {
    private static final ResourceLocation creeperTextures = new ResourceLocation("ether:textures/entity/destroyer.png");

    public RenderDestroyer() {
        super((ModelBase)new ModelDestroyer(), 0.25f);
    }

    public void func_82443_a(EntityDestroyer par1EntityDestroyer, double par2, double par4, double par6, float par8, float par9) {
        super.doRender((EntityLiving)par1EntityDestroyer, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getcreeperTextures(EntityDestroyer par1EntityDestroyer) {
        return creeperTextures;
    }

    protected void func_82445_a(EntityDestroyer par1EntityDestroyer, double par2, double par4, double par6) {
        super.renderLivingAt((EntityLivingBase)par1EntityDestroyer, par2, par4, par6);
    }

    protected void func_82444_a(EntityDestroyer par1EntityDestroyer, float par2, float par3, float par4) {
        GL11.glTranslatef((float)0.0f, (float)-0.1f, (float)0.0f);
        super.rotateCorpse((EntityLivingBase)par1EntityDestroyer, par2, par3, par4);
    }

    public void doRenderLiving(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityDestroyer)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    protected void rotateCorpse(EntityLivingBase par1EntityLivingBase, float par2, float par3, float par4) {
        this.func_82444_a((EntityDestroyer)par1EntityLivingBase, par2, par3, par4);
    }

    protected void renderLivingAt(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6) {
        this.func_82445_a((EntityDestroyer)par1EntityLivingBase, par2, par4, par6);
    }

    public void doRenderLiving(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityDestroyer)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getcreeperTextures((EntityDestroyer)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityDestroyer)par1Entity, par2, par4, par6, par8, par9);
    }
}

