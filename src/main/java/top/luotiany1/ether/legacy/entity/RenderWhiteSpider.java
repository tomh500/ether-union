package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.entity.EntityWhiteSpider;
import top.luotiany1.ether.legacy.entity.ModelWhiteSpider;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class RenderWhiteSpider
extends RenderLiving {
    private static final ResourceLocation spiderTextures = new ResourceLocation("etherlegacy:textures/entity/araque.png");

    public RenderWhiteSpider() {
        super((ModelBase)new ModelWhiteSpider(), 1.0f);
        this.setRenderPassModel(new ModelWhiteSpider());
    }

    protected float setSpiderDeathMaxRotation(EntityWhiteSpider par1EntityWhiteSpider) {
        return 180.0f;
    }

    protected int setSpiderEyeBrightness(EntityWhiteSpider par1EntityWhiteSpider, int par2, float par3) {
        if (par2 != 0) {
            return -1;
        }
        float f1 = 1.0f;
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3008);
        GL11.glBlendFunc((int)1, (int)1);
        if (par1EntityWhiteSpider.isInvisible()) {
            GL11.glDepthMask((boolean)false);
        } else {
            GL11.glDepthMask((boolean)true);
        }
        int c0 = 61680;
        int j = c0 % 65536;
        int k = c0 / 65536;
        OpenGlHelper.setLightmapTextureCoords((int)OpenGlHelper.lightmapTexUnit, (float)((float)j / 1.0f), (float)((float)k / 1.0f));
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)f1);
        return 1;
    }

    protected ResourceLocation getSpiderTextures(EntityWhiteSpider par1EntityWhiteSpider) {
        return spiderTextures;
    }

    protected float getDeathMaxRotation(EntityLivingBase par1EntityLivingBase) {
        return this.setSpiderDeathMaxRotation((EntityWhiteSpider)par1EntityLivingBase);
    }

    protected int shouldRenderPass(EntityLivingBase par1EntityLivingBase, int par2, float par3) {
        return this.setSpiderEyeBrightness((EntityWhiteSpider)par1EntityLivingBase, par2, par3);
    }

    protected ResourceLocation getEntityTexture(Entity par1Entity) {
        return this.getSpiderTextures((EntityWhiteSpider)par1Entity);
    }
}

