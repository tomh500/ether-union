package top.luotiany1.ether.reborn.client.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MathHelper;

public class ModelWingedArmor
extends ModelBiped {
    ModelRenderer Wing1;
    ModelRenderer Wing2;
    ModelRenderer body;
    ModelRenderer rightarm;
    ModelRenderer leftarm;

    public ModelWingedArmor(float f) {
        this.textureWidth = 256;
        this.textureHeight = 256;
        float par2 = 0.0f;
        this.Wing1 = new ModelRenderer((ModelBase)this, 0, 38);
        this.Wing1.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.Wing1.setRotationPoint(1.0f, -21.0f, 5.0f);
        this.Wing1.setTextureSize(256, 256);
        this.Wing1.mirror = true;
        this.setRotation(this.Wing1, 0.0f, 0.0f, 0.017453f);
        this.Wing2 = new ModelRenderer((ModelBase)this, 0, 116);
        this.Wing2.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.Wing2.setRotationPoint(0.0f, -21.0f, 5.0f);
        this.Wing2.setTextureSize(256, 256);
        this.Wing2.mirror = true;
        this.setRotation(this.Wing2, -3.141593f, 0.0f, 3.141593f);
        this.body = new ModelRenderer((ModelBase)this, 150, 50);
        this.body.addBox(-4.0f, 0.0f, -2.0f, 8, 12, 5);
        this.body.setRotationPoint(0.0f, 0.0f, -0.5f);
        this.body.setTextureSize(256, 256);
        this.body.mirror = true;
        this.setRotation(this.body, 0.0f, 0.0f, 0.0f);
        this.rightarm = new ModelRenderer((ModelBase)this, 150, 35);
        this.rightarm.addBox(-3.0f, -3.0f, -2.0f, 5, 6, 5);
        this.rightarm.setRotationPoint(-6.0f, 2.0f, -0.5f);
        this.rightarm.setTextureSize(256, 256);
        this.rightarm.mirror = true;
        this.setRotation(this.rightarm, 0.0f, 0.0f, 0.0f);
        this.leftarm = new ModelRenderer((ModelBase)this, 150, 35);
        this.leftarm.addBox(-1.0f, -3.0f, -2.0f, 5, 6, 5);
        this.leftarm.setRotationPoint(5.0f, 2.0f, -0.5f);
        this.leftarm.setTextureSize(256, 256);
        this.leftarm.mirror = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, 0.0f);
        this.bipedBody.addChild(this.Wing1);
        this.bipedBody.addChild(this.Wing2);
        this.bipedRightArm.addChild(this.rightarm);
        this.bipedLeftArm.addChild(this.leftarm);
        this.bipedBody.addChild(this.body);
    }

    public int getSize() {
        return 30;
    }

    public void setLivingAnimations(EntityLiving par1EntityLiving, float f1, float f2, float f3) {
        this.Wing1.rotateAngleX = MathHelper.cos((float)(f1 * 0.6662f)) * 1.4f * f2;
        this.Wing2.rotateAngleX = MathHelper.cos((float)(f1 * 0.6662f)) * 1.4f * f2;
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Wing1.render(f5);
        this.Wing2.render(f5);
        this.body.render(f5);
        this.rightarm.render(f5);
        this.leftarm.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
        this.Wing2.rotateAngleY = par3;
        this.Wing1.rotateAngleY = -par3;
        this.Wing2.rotateAngleY = MathHelper.cos((float)(par3 * -0.3662f)) * 0.5f;
        this.Wing1.rotateAngleY = MathHelper.cos((float)(par3 * 0.3662f)) * 0.5f;
        this.rightarm.rotateAngleZ = MathHelper.cos((float)(par1 * 0.6662f + 3.141593f)) * 2.0f * par2 * 0.5f;
        this.leftarm.rotateAngleZ = MathHelper.cos((float)(par1 * 0.6662f)) * 2.0f * par2 * 0.5f;
        if (this.isRiding) {
            this.rightarm.rotateAngleZ += -0.6283186f;
            this.leftarm.rotateAngleZ += -0.6283186f;
        }
    }
}

