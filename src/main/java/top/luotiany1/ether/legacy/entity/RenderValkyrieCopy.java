package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityValkyrieCopy;
import top.luotiany1.ether.legacy.entity.ModelGuardianValkyrie;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class RenderValkyrieCopy
extends RenderLiving {
    private static final ResourceLocation spiderTextures = new ResourceLocation("etherlegacy:textures/entity/boss/duplicate.png");

    public RenderValkyrieCopy() {
        super((ModelBase)new ModelGuardianValkyrie(), 1.0f);
        this.setRenderPassModel(new ModelGuardianValkyrie());
    }

    protected float setSpiderDeathMaxRotation(EntityValkyrieCopy par1EntityValkyrieCopy) {
        return 180.0f;
    }

    protected ResourceLocation getSpiderTextures(EntityValkyrieCopy par1EntityValkyrieCopy) {
        return spiderTextures;
    }

    protected float getDeathMaxRotation(EntityLivingBase par1EntityLivingBase) {
        return this.setSpiderDeathMaxRotation((EntityValkyrieCopy)par1EntityLivingBase);
    }

    protected void scaleSpider(EntityValkyrieCopy par1EntityValkyrieCopy, float par2) {
        double var3 = par1EntityValkyrieCopy.spiderScaleAmount();
        GL11.glScaled((double)var3, (double)var3, (double)var3);
    }

    protected void preRenderCallback(EntityLiving par1EntityLiving, float par2) {
        this.scaleSpider((EntityValkyrieCopy)par1EntityLiving, par2);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getSpiderTextures((EntityValkyrieCopy)par1Entity);
    }
}

