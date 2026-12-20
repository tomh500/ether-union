package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MathHelper;

public class ModelFlyPig
extends ModelBase {
    ModelRenderer head;
    ModelRenderer body;
    ModelRenderer leg1;
    ModelRenderer leg2;
    ModelRenderer leg3;
    ModelRenderer leg4;
    ModelRenderer asa1;
    ModelRenderer asa2;

    public ModelFlyPig() {
        this.textureWidth = 64;
        this.textureHeight = 128;
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.addBox(-4.0f, -4.0f, -8.0f, 8, 8, 8);
        this.head.setRotationPoint(0.0f, 12.0f, -6.0f);
        this.head.setTextureSize(64, 128);
        this.head.mirror = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 28, 8);
        this.body.addBox(-5.0f, -10.0f, -7.0f, 10, 16, 8);
        this.body.setRotationPoint(0.0f, 11.0f, 3.0f);
        this.body.setTextureSize(64, 128);
        this.body.mirror = true;
        this.setRotation(this.body, 1.570796f, 0.0f, 0.0f);
        this.leg1 = new ModelRenderer((ModelBase)this, 0, 16);
        this.leg1.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4);
        this.leg1.setRotationPoint(-3.0f, 18.0f, 7.0f);
        this.leg1.setTextureSize(64, 128);
        this.leg1.mirror = true;
        this.setRotation(this.leg1, 0.0f, 0.0f, 0.0f);
        this.leg2 = new ModelRenderer((ModelBase)this, 0, 16);
        this.leg2.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4);
        this.leg2.setRotationPoint(3.0f, 18.0f, 7.0f);
        this.leg2.setTextureSize(64, 128);
        this.leg2.mirror = true;
        this.setRotation(this.leg2, 0.0f, 0.0f, 0.0f);
        this.leg3 = new ModelRenderer((ModelBase)this, 0, 16);
        this.leg3.addBox(-2.0f, 18.0f, -2.0f, 4, 6, 4);
        this.leg3.setRotationPoint(-3.0f, 0.0f, -5.0f);
        this.leg3.setTextureSize(64, 128);
        this.leg3.mirror = true;
        this.setRotation(this.leg3, 0.0f, 0.0f, 0.0f);
        this.leg4 = new ModelRenderer((ModelBase)this, 0, 16);
        this.leg4.addBox(-2.0f, 0.0f, -2.0f, 4, 6, 4);
        this.leg4.setRotationPoint(3.0f, 18.0f, -5.0f);
        this.leg4.setTextureSize(64, 128);
        this.leg4.mirror = true;
        this.setRotation(this.leg4, 0.0f, 0.0f, 0.0f);
        this.asa1 = new ModelRenderer((ModelBase)this, 0, 41);
        this.asa1.addBox(0.0f, 0.0f, 0.0f, 0, 37, 15);
        this.asa1.setRotationPoint(-5.0f, 10.0f, -10.0f);
        this.asa1.setTextureSize(64, 128);
        this.asa1.mirror = true;
        this.setRotation(this.asa1, 1.570796f, 0.0f, -1.134464f);
        this.asa2 = new ModelRenderer((ModelBase)this, 0, 41);
        this.asa2.addBox(0.0f, 0.0f, 0.0f, 0, 37, 15);
        this.asa2.setRotationPoint(5.0f, 10.0f, -9.0f);
        this.asa2.setTextureSize(64, 128);
        this.asa2.mirror = true;
        this.setRotation(this.asa2, 1.570796f, 0.0f, 1.134464f);
    }

    public int func_78104_a() {
        return 8;
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.head.render(f5);
        this.body.render(f5);
        this.leg1.render(f5);
        this.leg2.render(f5);
        this.leg3.render(f5);
        this.leg4.render(f5);
        this.asa1.render(f5);
        this.asa2.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
        this.head.rotateAngleX = par5 / 57.295776f;
        this.head.rotateAngleY = par4 / 57.295776f;
        this.body.rotateAngleX = 1.5707964f;
        this.asa1.rotateAngleZ = par3;
        this.asa2.rotateAngleZ = -par3;
        this.asa1.rotateAngleZ = MathHelper.cos((float)(par3 * 0.3662f)) * 0.5f;
        this.asa2.rotateAngleZ = MathHelper.cos((float)(par3 * 0.3662f)) * -0.5f;
    }

    public void setLivingAnimations(EntityLiving par1EntityLiving, float f1, float f2, float f3) {
    }
}

