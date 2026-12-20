package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityAlchemy1;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderAlchemy2
extends Render {
    private float field_40269_a;

    public RenderAlchemy2(float par1) {
        this.field_40269_a = par1;
    }

    public void doRenderFireball(EntityAlchemy1 par1EntityFireball, double par2, double par4, double par6, float par8, float par9) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)par2), (float)((float)par4), (float)((float)par6));
        GL11.glEnable((int)32826);
        float f = this.field_40269_a;
        GL11.glScalef((float)(f / 1.0f), (float)(f / 1.0f), (float)(f / 1.0f));
        int byte0 = 93;
        IIcon icon = Items.fire_charge.getIconFromDamage(0);
        Tessellator tessellator = Tessellator.instance;
        float f1 = (float)(byte0 % 16 * 16 + 0) / 256.0f;
        float f2 = (float)(byte0 % 16 * 16 + 16) / 256.0f;
        float f3 = (float)(byte0 / 16 * 16 + 0) / 256.0f;
        float f4 = (float)(byte0 / 16 * 16 + 16) / 256.0f;
        float f5 = 1.0f;
        float f6 = 0.5f;
        float f7 = 0.25f;
        GL11.glRotatef((float)(180.0f - this.renderManager.playerViewY), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-this.renderManager.playerViewX), (float)1.0f, (float)0.0f, (float)0.0f);
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        tessellator.addVertexWithUV((double)(0.0f - f6), (double)(0.0f - f7), 0.0, (double)f1, (double)f4);
        tessellator.addVertexWithUV((double)(f5 - f6), (double)(0.0f - f7), 0.0, (double)f2, (double)f4);
        tessellator.addVertexWithUV((double)(f5 - f6), (double)(1.0f - f7), 0.0, (double)f2, (double)f3);
        tessellator.addVertexWithUV((double)(0.0f - f6), (double)(1.0f - f7), 0.0, (double)f1, (double)f3);
        tessellator.draw();
        GL11.glDisable((int)32826);
        GL11.glPopMatrix();
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.doRenderFireball((EntityAlchemy1)par1Entity, par2, par4, par6, par8, par9);
    }

    protected ResourceLocation getFireballTextures(EntityAlchemy1 par1EntityFireball) {
        return TextureMap.locationItemsTexture;
    }

    protected ResourceLocation getEntityTexture(Entity entity) {
        return null;
    }
}

