package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityOgre;
import top.luotiany1.ether.legacy.entity.ModelOgre;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderOgre
extends RenderLiving {
    private static final ResourceLocation ogreTextures = new ResourceLocation("etherlegacy:textures/entity/ogre.png");
    private int field_77068_a;

    public RenderOgre() {
        super((ModelBase)new ModelOgre(), 0.5f);
        this.field_77068_a = ((ModelOgre)this.mainModel).func_78104_a();
    }

    public void renderCow(EntityOgre par1EntityOgre, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelOgre)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelOgre();
        }
        super.doRender((EntityLiving)par1EntityOgre, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getogreTextures(EntityOgre par1EntityOgre) {
        return ogreTextures;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityOgre)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityOgre)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getogreTextures((EntityOgre)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityOgre)par1Entity, par2, par4, par6, par8, par9);
    }
}

