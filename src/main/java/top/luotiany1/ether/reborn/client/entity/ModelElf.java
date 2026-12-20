package top.luotiany1.ether.reborn.client.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MathHelper;

public class ModelElf
extends ModelBase {
    ModelRenderer head;
    ModelRenderer body;
    ModelRenderer rightarm;
    ModelRenderer leftarm;
    ModelRenderer rightleg;
    ModelRenderer leftleg;
    ModelRenderer Shape2;
    ModelRenderer wing1;
    ModelRenderer wing2;
    ModelRenderer leg21;
    ModelRenderer leg22;

    public int getElfSize() {
        return 36;
    }

    public ModelElf() {
        this.textureWidth = 64;
        this.textureHeight = 128;
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 7);
        this.head.setRotationPoint(0.0f, -3.0f, 0.0f);
        this.head.setTextureSize(64, 128);
        this.head.mirror = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 16, 16);
        this.body.addBox(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.body.setRotationPoint(0.0f, -3.0f, 0.0f);
        this.body.setTextureSize(64, 128);
        this.body.mirror = true;
        this.setRotation(this.body, 0.0f, 0.0f, 0.0f);
        this.rightarm = new ModelRenderer((ModelBase)this, 40, 16);
        this.rightarm.addBox(-3.0f, -2.0f, -2.0f, 4, 12, 4);
        this.rightarm.setRotationPoint(-5.0f, -1.0f, 0.0f);
        this.rightarm.setTextureSize(64, 128);
        this.rightarm.mirror = true;
        this.setRotation(this.rightarm, 0.0f, 0.0f, 0.0f);
        this.leftarm = new ModelRenderer((ModelBase)this, 40, 16);
        this.leftarm.addBox(-1.0f, -2.0f, -2.0f, 4, 12, 4);
        this.leftarm.setRotationPoint(5.0f, -1.0f, 0.0f);
        this.leftarm.setTextureSize(64, 128);
        this.leftarm.mirror = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, 0.0f);
        this.rightleg = new ModelRenderer((ModelBase)this, 0, 16);
        this.rightleg.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4);
        this.rightleg.setRotationPoint(-2.0f, 9.0f, 0.0f);
        this.rightleg.setTextureSize(64, 128);
        this.rightleg.mirror = true;
        this.setRotation(this.rightleg, 0.0f, 0.0f, 0.0f);
        this.leftleg = new ModelRenderer((ModelBase)this, 0, 16);
        this.leftleg.addBox(-2.0f, 0.0f, -2.0f, 4, 5, 4);
        this.leftleg.setRotationPoint(2.0f, 9.0f, 0.0f);
        this.leftleg.setTextureSize(64, 128);
        this.leftleg.mirror = true;
        this.setRotation(this.leftleg, 0.0f, 0.0f, 0.0f);
        this.wing2 = new ModelRenderer((ModelBase)this, 0, 60);
        this.wing2.addBox(0.0f, 0.0f, 0.0f, 8, 8, 1);
        this.wing2.setRotationPoint(-4.0f, -3.0f, 2.0f);
        this.wing2.setTextureSize(64, 128);
        this.wing2.mirror = true;
        this.setRotation(this.wing2, 0.0f, 0.0f, 0.0f);
        this.wing1 = new ModelRenderer((ModelBase)this, 0, 100);
        this.wing1.addBox(0.0f, 0.0f, 0.0f, 32, 26, 0);
        this.wing1.setRotationPoint(1.0f, -16.0f, 3.0f);
        this.wing1.setTextureSize(64, 128);
        this.wing1.mirror = true;
        this.setRotation(this.wing1, 0.0f, 0.0f, 0.0f);
        this.wing2 = new ModelRenderer((ModelBase)this, 0, 100);
        this.wing2.addBox(0.0f, 0.0f, 0.0f, 32, 26, 0);
        this.wing2.setRotationPoint(-1.0f, -16.0f, 3.0f);
        this.wing2.setTextureSize(64, 128);
        this.wing2.mirror = true;
        this.setRotation(this.wing2, -3.141593f, 0.0f, 3.141593f);
        this.leg21 = new ModelRenderer((ModelBase)this, 0, 42);
        this.leg21.addBox(0.0f, 0.0f, 0.0f, 4, 7, 4);
        this.leg21.setRotationPoint(0.0f, 14.0f, -2.0f);
        this.leg21.setTextureSize(64, 128);
        this.leg21.mirror = true;
        this.setRotation(this.leg21, 0.5235988f, 0.0f, 0.0f);
        this.leg22 = new ModelRenderer((ModelBase)this, 0, 42);
        this.leg22.addBox(-4.0f, 0.0f, 0.0f, 4, 6, 4);
        this.leg22.setRotationPoint(0.0f, 15.0f, -2.0f);
        this.leg22.setTextureSize(64, 128);
        this.leg22.mirror = true;
        this.setRotation(this.leg22, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.head.render(f5);
        this.body.render(f5);
        this.rightarm.render(f5);
        this.leftarm.render(f5);
        this.rightleg.render(f5);
        this.leftleg.render(f5);
        this.wing2.render(f5);
        this.wing1.render(f5);
        this.wing2.render(f5);
        this.leg21.render(f5);
        this.leg22.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setLivingAnimations(EntityLiving par1EntityLiving, float f1, float f2, float f3) {
        this.wing2.rotateAngleY = MathHelper.cos((float)(f1 * 0.6662f)) * 1.4f * f2;
        this.wing1.rotateAngleY = MathHelper.cos((float)(f1 * 0.6662f)) * 1.4f * f2;
    }

    public void setRotationAngles(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
        this.wing2.rotateAngleY = par3;
        this.wing1.rotateAngleY = -par3;
        this.wing2.rotateAngleY = MathHelper.cos((float)(par3 * -0.3662f)) * 0.5f;
        this.wing1.rotateAngleY = MathHelper.cos((float)(par3 * 0.3662f)) * 0.5f;
    }
}

