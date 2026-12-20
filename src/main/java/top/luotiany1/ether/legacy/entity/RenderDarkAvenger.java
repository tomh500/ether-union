package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityDarkAvenger;
import top.luotiany1.ether.legacy.entity.ModelDestroyer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderDarkAvenger
extends RenderLiving {
    private static final ResourceLocation avengerTextures = new ResourceLocation("etherlegacy:textures/entity/boss/darkavenger.png");
    private int field_77068_a;

    public RenderDarkAvenger() {
        super((ModelBase)new ModelDestroyer(), 0.5f);
        this.field_77068_a = ((ModelDestroyer)this.mainModel).func_78104_a();
    }

    public void renderCow(EntityDarkAvenger par1EntityDarkAvenger, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelDestroyer)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelDestroyer();
        }
        super.doRender((EntityLiving)par1EntityDarkAvenger, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getavengerTextures(EntityDarkAvenger par1EntityDarkAvenger) {
        return avengerTextures;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityDarkAvenger)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityDarkAvenger)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getavengerTextures((EntityDarkAvenger)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityDarkAvenger)par1Entity, par2, par4, par6, par8, par9);
    }
}

