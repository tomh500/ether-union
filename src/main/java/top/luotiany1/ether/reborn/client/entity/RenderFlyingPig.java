package top.luotiany1.ether.reborn.client.entity;

import top.luotiany1.ether.reborn.client.entity.EntityFlyingPig;
import top.luotiany1.ether.reborn.client.entity.ModelFlyingPig;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderFlyingPig
extends RenderLiving {
    private static final ResourceLocation avengerTextures = new ResourceLocation("ether:textures/entity/FlyPig.png");
    private int field_77068_a;

    public RenderFlyingPig() {
        super((ModelBase)new ModelFlyingPig(), 0.5f);
        this.field_77068_a = ((ModelFlyingPig)this.mainModel).func_78104_a();
    }

    public void renderCow(EntityFlyingPig par1EntityFlyingPig, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelFlyingPig)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelFlyingPig();
        }
        super.doRender((EntityLiving)par1EntityFlyingPig, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getavengerTextures(EntityFlyingPig par1EntityFlyingPig) {
        return avengerTextures;
    }

    public void doRenderLiving(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityFlyingPig)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityFlyingPig)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getavengerTextures((EntityFlyingPig)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityFlyingPig)par1Entity, par2, par4, par6, par8, par9);
    }
}

