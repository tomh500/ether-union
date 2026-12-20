package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelAerbunny
extends ModelBase {
    public ModelRenderer swingProgress;
    public ModelRenderer isRiding;
    public ModelRenderer b2;
    public ModelRenderer b3;
    public ModelRenderer e1;
    public ModelRenderer e2;
    public ModelRenderer ff1;
    public ModelRenderer ff2;
    public ModelRenderer g;
    public ModelRenderer g2;
    public ModelRenderer h;
    public ModelRenderer h2;
    public float puffiness;

    public ModelAerbunny() {
        int byte0 = 16;
        this.swingProgress = new ModelRenderer((ModelBase)this, 0, 0);
        this.swingProgress.addBox(-2.0f, -1.0f, -4.0f, 4, 4, 6, 0.0f);
        this.swingProgress.setRotationPoint(0.0f, (float)(-1 + byte0), -4.0f);
        this.g = new ModelRenderer((ModelBase)this, 14, 0);
        this.g.addBox(-2.0f, -5.0f, -3.0f, 1, 4, 2, 0.0f);
        this.g.setRotationPoint(0.0f, (float)(-1 + byte0), -4.0f);
        this.g2 = new ModelRenderer((ModelBase)this, 14, 0);
        this.g2.addBox(1.0f, -5.0f, -3.0f, 1, 4, 2, 0.0f);
        this.g2.setRotationPoint(0.0f, (float)(-1 + byte0), -4.0f);
        this.h = new ModelRenderer((ModelBase)this, 20, 0);
        this.h.addBox(-4.0f, 0.0f, -3.0f, 2, 3, 2, 0.0f);
        this.h.setRotationPoint(0.0f, (float)(-1 + byte0), -4.0f);
        this.h2 = new ModelRenderer((ModelBase)this, 20, 0);
        this.h2.addBox(2.0f, 0.0f, -3.0f, 2, 3, 2, 0.0f);
        this.h2.setRotationPoint(0.0f, (float)(-1 + byte0), -4.0f);
        this.isRiding = new ModelRenderer((ModelBase)this, 0, 10);
        this.isRiding.addBox(-3.0f, -4.0f, -3.0f, 6, 8, 6, 0.0f);
        this.isRiding.setRotationPoint(0.0f, (float)(0 + byte0), 0.0f);
        this.b2 = new ModelRenderer((ModelBase)this, 0, 24);
        this.b2.addBox(-2.0f, 4.0f, -2.0f, 4, 3, 4, 0.0f);
        this.b2.setRotationPoint(0.0f, (float)(0 + byte0), 0.0f);
        this.b3 = new ModelRenderer((ModelBase)this, 29, 0);
        this.b3.addBox(-3.5f, -3.5f, -3.5f, 7, 7, 7, 0.0f);
        this.b3.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.e1 = new ModelRenderer((ModelBase)this, 24, 16);
        this.e1.addBox(-2.0f, 0.0f, -1.0f, 2, 2, 2);
        this.e1.setRotationPoint(3.0f, (float)(3 + byte0), -3.0f);
        this.e2 = new ModelRenderer((ModelBase)this, 24, 16);
        this.e2.addBox(0.0f, 0.0f, -1.0f, 2, 2, 2);
        this.e2.setRotationPoint(-3.0f, (float)(3 + byte0), -3.0f);
        this.ff1 = new ModelRenderer((ModelBase)this, 16, 24);
        this.ff1.addBox(-2.0f, 0.0f, -4.0f, 2, 2, 4);
        this.ff1.setRotationPoint(3.0f, (float)(3 + byte0), 4.0f);
        this.ff2 = new ModelRenderer((ModelBase)this, 16, 24);
        this.ff2.addBox(0.0f, 0.0f, -4.0f, 2, 2, 4);
        this.ff2.setRotationPoint(-3.0f, (float)(3 + byte0), 4.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5);
        if (this.isChild) {
            float f6 = 2.0f;
            GL11.glPushMatrix();
            GL11.glTranslatef((float)0.0f, (float)f5, (float)f5);
            this.swingProgress.render(f5);
            this.g.render(f5);
            this.g2.render(f5);
            this.h.render(f5);
            this.h2.render(f5);
            GL11.glPopMatrix();
            GL11.glScalef((float)(1.0f / f6), (float)(1.0f / f6), (float)(1.0f / f6));
            GL11.glTranslatef((float)0.0f, (float)(18.0f * f5), (float)0.0f);
            this.isRiding.render(f5);
            this.b2.render(f5);
            this.e1.render(f5);
            this.e2.render(f5);
            this.ff1.render(f5);
            this.ff2.render(f5);
            float f8 = 1.0f + this.puffiness * 0.5f;
            GL11.glTranslatef((float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glScalef((float)f8, (float)f8, (float)f8);
            this.b3.render(f5);
        } else {
            this.swingProgress.render(f5);
            this.g.render(f5);
            this.g2.render(f5);
            this.h.render(f5);
            this.h2.render(f5);
            this.isRiding.render(f5);
            this.b2.render(f5);
            GL11.glPushMatrix();
            float f7 = 1.0f + this.puffiness * 0.5f;
            GL11.glTranslatef((float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glScalef((float)f7, (float)f7, (float)f7);
            this.b3.render(f5);
            GL11.glPopMatrix();
            this.e1.render(f5);
            this.e2.render(f5);
            this.ff1.render(f5);
            this.ff2.render(f5);
        }
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5) {
        this.swingProgress.rotateAngleX = -(f4 / 57.29578f);
        this.swingProgress.rotateAngleY = f3 / 57.29578f;
        this.g.rotateAngleX = this.swingProgress.rotateAngleX;
        this.g.rotateAngleY = this.swingProgress.rotateAngleY;
        this.g2.rotateAngleX = this.swingProgress.rotateAngleX;
        this.g2.rotateAngleY = this.swingProgress.rotateAngleY;
        this.h.rotateAngleX = this.swingProgress.rotateAngleX;
        this.h.rotateAngleY = this.swingProgress.rotateAngleY;
        this.h2.rotateAngleX = this.swingProgress.rotateAngleX;
        this.h2.rotateAngleY = this.swingProgress.rotateAngleY;
        this.isRiding.rotateAngleX = 1.570796f;
        this.b2.rotateAngleX = 1.570796f;
        this.b3.rotateAngleX = 1.570796f;
        this.e1.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 1.0f * f1;
        this.ff1.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 1.2f * f1;
        this.e2.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 1.0f * f1;
        this.ff2.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 1.2f * f1;
    }
}

