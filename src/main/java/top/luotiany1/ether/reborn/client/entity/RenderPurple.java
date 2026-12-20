package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityElfPurple;
import top.luotiany1.ether.reborn.client.entity.ModelElf;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class RenderPurple
extends RenderLiving {
    private static final ResourceLocation elfTextures = new ResourceLocation("ether:textures/entity/ElfPurple.png");
    private int renderedBatSize;

    public RenderPurple() {
        super((ModelBase)new ModelElf(), 0.25f);
        this.renderedBatSize = ((ModelElf)this.mainModel).getElfSize();
    }

    public void func_82443_a(EntityElfPurple par1EntityElfPurple, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelElf)this.mainModel).getElfSize();
        if (i != this.renderedBatSize) {
            this.renderedBatSize = i;
            this.mainModel = new ModelElf();
        }
        super.doRender((EntityLiving)par1EntityElfPurple, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getelfTextures(EntityElfPurple par1EntityElfPurple) {
        return elfTextures;
    }

    protected void func_82442_a(EntityElfPurple par1EntityElfPurple, float par2) {
        GL11.glScalef((float)0.35f, (float)0.35f, (float)0.35f);
    }

    protected void func_82445_a(EntityElfPurple par1EntityElfPurple, double par2, double par4, double par6) {
        super.renderLivingAt((EntityLivingBase)par1EntityElfPurple, par2, par4, par6);
    }

    protected void func_82444_a(EntityElfPurple par1EntityElfPurple, float par2, float par3, float par4) {
        if (!par1EntityElfPurple.getIsBatHanging()) {
            GL11.glTranslatef((float)0.0f, (float)(MathHelper.cos((float)(par2 * 0.3f)) * 0.1f), (float)0.0f);
        } else {
            GL11.glTranslatef((float)0.0f, (float)-0.1f, (float)0.0f);
        }
        super.rotateCorpse((EntityLivingBase)par1EntityElfPurple, par2, par3, par4);
    }

    public void doRenderLiving(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityElfPurple)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    protected void preRenderCallback(EntityLivingBase par1EntityLivingBase, float par2) {
        this.func_82442_a((EntityElfPurple)par1EntityLivingBase, par2);
    }

    protected void rotateCorpse(EntityLivingBase par1EntityLivingBase, float par2, float par3, float par4) {
        this.func_82444_a((EntityElfPurple)par1EntityLivingBase, par2, par3, par4);
    }

    protected void renderLivingAt(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6) {
        this.func_82445_a((EntityElfPurple)par1EntityLivingBase, par2, par4, par6);
    }

    public void doRenderLiving(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityElfPurple)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getelfTextures((EntityElfPurple)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.func_82443_a((EntityElfPurple)par1Entity, par2, par4, par6, par8, par9);
    }
}

