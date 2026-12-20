package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityAngelWarrior;
import top.luotiany1.ether.legacy.entity.ModelDestroyer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderAngelWarrior
extends RenderLiving {
    private static final ResourceLocation blazeTextures = new ResourceLocation("etherlegacy:textures/entity/newangel.png");
    private int field_77068_a;

    public RenderAngelWarrior() {
        super((ModelBase)new ModelDestroyer(), 0.5f);
        this.field_77068_a = ((ModelDestroyer)this.mainModel).func_78104_a();
    }

    public void renderBlaze(EntityAngelWarrior par1EntityAngelWarrior, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelDestroyer)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelDestroyer();
        }
        super.doRender((EntityLiving)par1EntityAngelWarrior, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getBlazeTextures(EntityAngelWarrior par1EntityAngelWarrior) {
        return blazeTextures;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderBlaze((EntityAngelWarrior)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderBlaze((EntityAngelWarrior)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getBlazeTextures((EntityAngelWarrior)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderBlaze((EntityAngelWarrior)par1Entity, par2, par4, par6, par8, par9);
    }
}

