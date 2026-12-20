package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelCentaur
extends ModelBase {
    ModelRenderer tail;
    ModelRenderer neck;
    ModelRenderer body;
    ModelRenderer leg1;
    ModelRenderer leg2;
    ModelRenderer leg3;
    ModelRenderer leg4;
    ModelRenderer arm1;
    ModelRenderer arm2;
    ModelRenderer head;

    public ModelCentaur() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        this.tail = new ModelRenderer((ModelBase)this, 0, 14);
        this.tail.addBox(0.0f, 0.0f, 0.0f, 3, 11, 3);
        this.tail.setRotationPoint(-2.5f, 6.333333f, 8.0f);
        this.tail.setTextureSize(64, 32);
        this.tail.mirror = true;
        this.setRotation(this.tail, 0.669215f, 0.0f, 0.0f);
        this.neck = new ModelRenderer((ModelBase)this, 70, 0);
        this.neck.addBox(0.0f, 0.0f, 0.0f, 8, 7, 4);
        this.neck.setRotationPoint(-5.0f, -1.533333f, -8.0f);
        this.neck.setTextureSize(64, 32);
        this.neck.mirror = true;
        this.setRotation(this.neck, 0.0f, 0.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 45, 98);
        this.body.addBox(-6.0f, -10.0f, -7.0f, 8, 20, 10);
        this.body.setRotationPoint(1.0f, 8.0f, 2.0f);
        this.body.setTextureSize(64, 32);
        this.body.mirror = true;
        this.setRotation(this.body, 1.570796f, 0.0f, 0.0f);
        this.leg1 = new ModelRenderer((ModelBase)this, 0, 50);
        this.leg1.addBox(-3.0f, 0.0f, -2.0f, 3, 12, 3);
        this.leg1.setRotationPoint(-2.0f, 12.0f, 10.0f);
        this.leg1.setTextureSize(64, 32);
        this.leg1.mirror = true;
        this.setRotation(this.leg1, 0.0f, 0.0f, 0.0f);
        this.leg2 = new ModelRenderer((ModelBase)this, 0, 50);
        this.leg2.addBox(-1.0f, 0.0f, -2.0f, 3, 12, 3);
        this.leg2.setRotationPoint(1.0f, 12.0f, 10.0f);
        this.leg2.setTextureSize(64, 32);
        this.leg2.mirror = true;
        this.setRotation(this.leg2, 0.0f, 0.0f, 0.0f);
        this.leg3 = new ModelRenderer((ModelBase)this, 30, 50);
        this.leg3.addBox(-3.0f, 0.0f, -3.0f, 3, 10, 3);
        this.leg3.setRotationPoint(-2.0f, 14.0f, -4.666667f);
        this.leg3.setTextureSize(64, 32);
        this.leg3.mirror = true;
        this.setRotation(this.leg3, 0.0f, 0.0f, 0.0f);
        this.leg4 = new ModelRenderer((ModelBase)this, 30, 50);
        this.leg4.addBox(-1.0f, 0.0f, -3.0f, 3, 10, 3);
        this.leg4.setRotationPoint(1.0f, 14.0f, -4.7f);
        this.leg4.setTextureSize(64, 32);
        this.leg4.mirror = true;
        this.setRotation(this.leg4, 0.0f, 0.0f, 0.0f);
        this.arm1 = new ModelRenderer((ModelBase)this, 22, 0);
        this.arm1.addBox(0.0f, 0.0f, 0.0f, 4, 12, 4);
        this.arm1.setRotationPoint(-9.0f, -1.5f, -8.0f);
        this.arm1.setTextureSize(64, 32);
        this.arm1.mirror = true;
        this.setRotation(this.arm1, 0.0f, 0.0f, 0.0f);
        this.arm2 = new ModelRenderer((ModelBase)this, 22, 0);
        this.arm2.addBox(3.0f, -5.0f, -4.0f, 4, 12, 4);
        this.arm2.setRotationPoint(0.0f, 3.5f, -4.0f);
        this.arm2.setTextureSize(64, 32);
        this.arm2.mirror = true;
        this.setRotation(this.arm2, 0.0f, 0.0f, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 70, 30);
        this.head.addBox(0.0f, 0.0f, 0.0f, 8, 8, 8);
        this.head.setRotationPoint(-5.0f, -9.5f, -10.0f);
        this.head.setTextureSize(64, 32);
        this.head.mirror = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.tail.render(f5);
        this.neck.render(f5);
        this.body.render(f5);
        this.leg1.render(f5);
        this.leg2.render(f5);
        this.leg3.render(f5);
        this.leg4.render(f5);
        this.arm1.render(f5);
        this.arm2.render(f5);
        this.head.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float par1, float par2, float par3, float par4, float par5, float par6, Entity par7Entity) {
        this.head.rotateAngleX = par4 / 0.75f;
        this.body.rotateAngleX = 1.5707964f;
        this.leg1.rotateAngleX = MathHelper.cos((float)(par1 * 0.6662f)) * 1.4f * par2;
        this.leg2.rotateAngleX = MathHelper.cos((float)(par1 * 0.6662f + (float)Math.PI)) * 1.4f * par2;
        this.leg3.rotateAngleX = MathHelper.cos((float)(par1 * 0.6662f + (float)Math.PI)) * 1.4f * par2;
        this.leg4.rotateAngleX = MathHelper.cos((float)(par1 * 0.6662f)) * 1.4f * par2;
    }
}

