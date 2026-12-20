package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelAngelWarrior
extends ModelBase {
    public int heldItemLeft;
    public int heldItemRight;
    public boolean isSneak;
    public boolean aimedBow;
    ModelRenderer head;
    ModelRenderer body;
    ModelRenderer rightarm;
    ModelRenderer leftarm;
    ModelRenderer rightleg;
    ModelRenderer leftleg;
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    ModelRenderer Shape3;

    public ModelAngelWarrior() {
        this.textureWidth = 256;
        this.textureHeight = 256;
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8);
        this.head.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.head.setTextureSize(256, 256);
        this.head.mirror = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 16, 16);
        this.body.addBox(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.body.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.body.setTextureSize(256, 256);
        this.body.mirror = true;
        this.setRotation(this.body, 0.0f, 0.0f, 0.0f);
        this.rightarm = new ModelRenderer((ModelBase)this, 40, 16);
        this.rightarm.addBox(-3.0f, -2.0f, -2.0f, 4, 12, 4);
        this.rightarm.setRotationPoint(-5.0f, 2.0f, 0.0f);
        this.rightarm.setTextureSize(256, 256);
        this.rightarm.mirror = true;
        this.setRotation(this.rightarm, 0.0f, 0.0f, 0.0f);
        this.leftarm = new ModelRenderer((ModelBase)this, 40, 16);
        this.leftarm.addBox(-1.0f, -2.0f, -2.0f, 4, 12, 4);
        this.leftarm.setRotationPoint(5.0f, 2.0f, 0.0f);
        this.leftarm.setTextureSize(256, 256);
        this.leftarm.mirror = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, 0.0f);
        this.rightleg = new ModelRenderer((ModelBase)this, 0, 16);
        this.rightleg.addBox(-2.0f, 0.0f, -2.0f, 4, 12, 4);
        this.rightleg.setRotationPoint(-2.0f, 12.0f, 0.0f);
        this.rightleg.setTextureSize(256, 256);
        this.rightleg.mirror = true;
        this.setRotation(this.rightleg, 0.0f, 0.0f, 0.0f);
        this.leftleg = new ModelRenderer((ModelBase)this, 0, 16);
        this.leftleg.addBox(-2.0f, 0.0f, -2.0f, 4, 12, 4);
        this.leftleg.setRotationPoint(2.0f, 12.0f, 0.0f);
        this.leftleg.setTextureSize(256, 256);
        this.leftleg.mirror = true;
        this.setRotation(this.leftleg, 0.0f, 0.0f, 0.0f);
        this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Shape1.addBox(0.0f, 0.0f, 0.0f, 3, 3, 6);
        this.Shape1.setRotationPoint(-1.0f, -1.0f, 0.0f);
        this.Shape1.setTextureSize(256, 256);
        this.Shape1.mirror = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        this.Shape2 = new ModelRenderer((ModelBase)this, 0, 38);
        this.Shape2.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.Shape2.setRotationPoint(1.0f, -21.0f, 5.0f);
        this.Shape2.setTextureSize(256, 256);
        this.Shape2.mirror = true;
        this.setRotation(this.Shape2, 0.0f, 0.0f, 0.0174533f);
        this.Shape3 = new ModelRenderer((ModelBase)this, 0, 116);
        this.Shape3.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.Shape3.setRotationPoint(0.0f, -21.0f, 5.0f);
        this.Shape3.setTextureSize(256, 256);
        this.Shape3.mirror = true;
        this.setRotation(this.Shape3, -3.141593f, 0.0f, 3.141593f);
    }

    public int func_82903_a() {
        return 32;
    }

    public int func_78104_a() {
        return 8;
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5);
        this.head.render(f5);
        this.body.render(f5);
        this.rightarm.render(f5);
        this.leftarm.render(f5);
        this.rightleg.render(f5);
        this.leftleg.render(f5);
        this.Shape1.render(f5);
        this.Shape2.render(f5);
        this.Shape3.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5) {
        this.rightarm.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 2.0f * f1 * 0.5f;
        this.leftarm.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 2.0f * f1 * 0.5f;
        this.rightarm.rotateAngleZ = 0.0f;
        this.leftarm.rotateAngleZ = 0.0f;
        this.rightleg.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 1.4f * f1;
        this.leftleg.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 1.4f * f1;
        this.rightleg.rotateAngleY = 0.0f;
        this.leftleg.rotateAngleY = 0.0f;
        if (this.isRiding) {
            this.rightarm.rotateAngleX += -0.6283185f;
            this.leftarm.rotateAngleX += -0.6283185f;
            this.rightleg.rotateAngleX = -1.256637f;
            this.leftleg.rotateAngleX = -1.256637f;
            this.rightleg.rotateAngleY = 0.3141593f;
            this.leftleg.rotateAngleY = -0.3141593f;
        }
        if (this.heldItemLeft != 0) {
            this.leftarm.rotateAngleX = this.leftarm.rotateAngleX * 0.5f - 0.3141593f * (float)this.heldItemLeft;
        }
        if (this.heldItemRight != 0) {
            this.rightarm.rotateAngleX = this.rightarm.rotateAngleX * 0.5f - 0.3141593f * (float)this.heldItemRight;
        }
        this.rightarm.rotateAngleY = 0.0f;
        this.leftarm.rotateAngleY = 0.0f;
        if (this.swingProgress > -9990.0f) {
            float f6 = this.swingProgress;
            this.body.rotateAngleY = MathHelper.sin((float)(MathHelper.sqrt_float((float)f6) * 3.141593f * 2.0f)) * 0.2f;
            this.rightarm.rotationPointZ = MathHelper.sin((float)this.body.rotateAngleY) * 5.0f;
            this.rightarm.rotationPointX = -MathHelper.cos((float)this.body.rotateAngleY) * 5.0f;
            this.leftarm.rotationPointZ = -MathHelper.sin((float)this.body.rotateAngleY) * 5.0f;
            this.leftarm.rotationPointX = MathHelper.cos((float)this.body.rotateAngleY) * 5.0f;
            this.rightarm.rotateAngleY += this.body.rotateAngleY;
            this.leftarm.rotateAngleY += this.body.rotateAngleY;
            this.leftarm.rotateAngleX += this.body.rotateAngleY;
            f6 = 1.0f - this.swingProgress;
            f6 *= f6;
            f6 *= f6;
            f6 = 1.0f - f6;
            float f8 = MathHelper.sin((float)(f6 * 3.141593f));
            this.rightarm.rotateAngleX = (float)((double)this.rightarm.rotateAngleX - (double)f8 * 1.2);
            this.rightarm.rotateAngleY += this.body.rotateAngleY * 2.0f;
            this.rightarm.rotateAngleZ = MathHelper.sin((float)(this.swingProgress * 3.141593f)) * -0.4f;
        }
        if (this.isSneak) {
            this.body.rotateAngleX = 0.5f;
            this.rightleg.rotateAngleX -= 0.0f;
            this.leftleg.rotateAngleX -= 0.0f;
            this.rightarm.rotateAngleX += 0.4f;
            this.leftarm.rotateAngleX += 0.4f;
            this.rightleg.rotationPointZ = 4.0f;
            this.leftleg.rotationPointZ = 4.0f;
            this.rightleg.rotationPointY = 9.0f;
            this.leftleg.rotationPointY = 9.0f;
        } else {
            this.body.rotateAngleX = 0.0f;
            this.rightleg.rotationPointZ = 0.0f;
            this.leftleg.rotationPointZ = 0.0f;
            this.rightleg.rotationPointY = 12.0f;
            this.leftleg.rotationPointY = 12.0f;
        }
        this.rightarm.rotateAngleZ += MathHelper.cos((float)(f2 * 0.09f)) * 0.05f + 0.05f;
        this.leftarm.rotateAngleZ -= MathHelper.cos((float)(f2 * 0.09f)) * 0.05f + 0.05f;
        this.rightarm.rotateAngleX += MathHelper.sin((float)(f2 * 0.067f)) * 0.05f;
        this.leftarm.rotateAngleX -= MathHelper.sin((float)(f2 * 0.067f)) * 0.05f;
        if (this.aimedBow) {
            float f7 = 0.0f;
            float f9 = 0.0f;
            this.rightarm.rotateAngleZ = 0.0f;
            this.leftarm.rotateAngleZ = 0.0f;
            this.rightarm.rotateAngleY = -(0.1f - f7 * 0.6f);
            this.leftarm.rotateAngleY = 0.1f - f7 * 0.6f + 0.4f;
            this.rightarm.rotateAngleX = -1.570796f;
            this.leftarm.rotateAngleX = -1.570796f;
            this.rightarm.rotateAngleX -= f7 * 1.2f - f9 * 0.4f;
            this.leftarm.rotateAngleX -= f7 * 1.2f - f9 * 0.4f;
            this.rightarm.rotateAngleZ += MathHelper.cos((float)(f2 * 0.09f)) * 0.05f + 0.05f;
            this.leftarm.rotateAngleZ -= MathHelper.cos((float)(f2 * 0.09f)) * 0.05f + 0.05f;
            this.rightarm.rotateAngleX += MathHelper.sin((float)(f2 * 0.067f)) * 0.05f;
            this.leftarm.rotateAngleX -= MathHelper.sin((float)(f2 * 0.067f)) * 0.05f;
        }
    }
}

