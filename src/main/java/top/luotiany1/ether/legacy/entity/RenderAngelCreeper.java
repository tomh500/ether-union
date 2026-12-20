package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import top.luotiany1.ether.legacy.entity.ModelAngelCreeper;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderAngelCreeper
extends RenderLiving {
    private static final ResourceLocation minionTextures = new ResourceLocation("etherlegacy:textures/entity/AngelCreeper.png");
    private int field_77068_a;

    public RenderAngelCreeper() {
        super((ModelBase)new ModelAngelCreeper(), 0.5f);
        this.field_77068_a = ((ModelAngelCreeper)this.mainModel).func_78104_a();
    }

    public void renderCow(EntityAngelCreeper par1EntityAngelCreeper, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelAngelCreeper)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelAngelCreeper();
        }
        super.doRender((EntityLiving)par1EntityAngelCreeper, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getminionTextures(EntityAngelCreeper par1EntityAngelCreeper) {
        return minionTextures;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityAngelCreeper)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityAngelCreeper)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getminionTextures((EntityAngelCreeper)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityAngelCreeper)par1Entity, par2, par4, par6, par8, par9);
    }
}

