package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityAtlas;
import top.luotiany1.ether.reborn.client.entity.ModelAtlas;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderAtlas
extends RenderLiving {
    private static final ResourceLocation witherTextures = new ResourceLocation("ether:textures/entity/boss/boss_heaven.png");
    private int field_82419_a;
    private static final String __OBFID = "CL_00001034";

    public RenderAtlas() {
        super((ModelBase)new ModelAtlas(), 1.0f);
        this.field_82419_a = ((ModelAtlas)this.mainModel).func_82903_a();
    }

    public void doRender(EntityAtlas par1EntityAtlas, double par2, double par4, double par6, float par8, float par9) {
        BossStatus.setBossStatus((IBossDisplayData)par1EntityAtlas, (boolean)true);
        int i = ((ModelAtlas)this.mainModel).func_82903_a();
        if (i != this.field_82419_a) {
            this.field_82419_a = i;
            this.mainModel = new ModelAtlas();
        }
        super.doRender((EntityLiving)par1EntityAtlas, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(EntityAtlas par1EntityAtlas) {
        return witherTextures;
    }

    protected int inheritRenderPass(EntityAtlas par1EntityAtlas, int par2, float par3) {
        return -1;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.doRender((EntityAtlas)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    protected int inheritRenderPass(EntityLivingBase par1EntityLivingBase, int par2, float par3) {
        return this.inheritRenderPass((EntityAtlas)par1EntityLivingBase, par2, par3);
    }

    public void doRender(EntityLivingBase par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.doRender((EntityAtlas)par1Entity, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getEntityTexture((EntityAtlas)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.doRender((EntityAtlas)par1Entity, par2, par4, par6, par8, par9);
    }
}

