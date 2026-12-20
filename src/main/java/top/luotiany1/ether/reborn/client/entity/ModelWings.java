package top.luotiany1.ether.reborn.client.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MathHelper;

public class ModelWings
extends ModelBiped {
    ModelRenderer wing1;
    ModelRenderer wing2;

    public ModelWings(float f) {
        this.textureWidth = 256;
        this.textureHeight = 256;
        float par2 = 0.0f;
        this.wing1 = new ModelRenderer((ModelBase)this, 0, 38);
        this.wing1.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.wing1.setRotationPoint(1.0f, -21.0f, 5.0f);
        this.wing1.setTextureSize(256, 256);
        this.wing1.mirror = true;
        this.setRotation(this.wing1, 0.0f, 0.0f, 0.017453f);
        this.wing2 = new ModelRenderer((ModelBase)this, 0, 116);
        this.wing2.addBox(0.0f, 0.0f, 0.0f, 60, 40, 0);
        this.wing2.setRotationPoint(0.0f, -21.0f, 5.0f);
        this.wing2.setTextureSize(256, 256);
        this.wing2.mirror = true;
        this.setRotation(this.wing2, -3.141593f, 0.0f, 3.141593f);
        this.bipedBody.addChild(this.wing1);
        this.bipedBody.addChild(this.wing2);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.wing1.render(f5);
        this.wing2.render(f5);
    }

    public int getSize() {
        return 30;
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

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }
}

