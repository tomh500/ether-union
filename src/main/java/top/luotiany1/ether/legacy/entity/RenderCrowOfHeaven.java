package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityCowOfHeaven;
import top.luotiany1.ether.legacy.entity.ModelBalckHorse;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

@SideOnly(value=Side.CLIENT)
public class RenderCrowOfHeaven
extends RenderLiving {
    private static final ResourceLocation cowTextures = new ResourceLocation("etherlegacy:textures/entity/ethercow.png");
    private int field_77068_a;

    public RenderCrowOfHeaven() {
        super((ModelBase)new ModelBalckHorse(), 0.5f);
        this.field_77068_a = ((ModelBalckHorse)this.mainModel).func_78104_a();
    }

    public void renderCow(EntityCowOfHeaven par1EntityCowOfHeaven, double par2, double par4, double par6, float par8, float par9) {
        int i = ((ModelBalckHorse)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelBalckHorse();
        }
        super.doRender((EntityLiving)par1EntityCowOfHeaven, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getcowTextures(EntityCowOfHeaven par1EntityCowOfHeaven) {
        return cowTextures;
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityCowOfHeaven)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void renderPlayer(EntityLivingBase par1EntityLivingBase, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityCowOfHeaven)par1EntityLivingBase, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getcowTextures((EntityCowOfHeaven)par1Entity);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderCow((EntityCowOfHeaven)par1Entity, par2, par4, par6, par8, par9);
    }
}

