package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelOgre
extends ModelBase {
    ModelRenderer armor1;
    ModelRenderer armor3;
    ModelRenderer armor4;
    ModelRenderer head;
    ModelRenderer body;
    ModelRenderer rightarm;
    ModelRenderer leftarm;
    ModelRenderer rightleg;
    ModelRenderer leftleg;
    ModelRenderer armor2;
    ModelRenderer armor6;
    ModelRenderer armor5;
    ModelRenderer pescoco;
    public int heldItemLeft;
    public int heldItemRight;
    public boolean isSneak;
    public boolean aimedBow;

    public ModelOgre() {
        this.textureWidth = 256;
        this.textureHeight = 256;
        this.armor1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.armor1.addBox(0.0f, 0.0f, 0.0f, 7, 8, 7);
        this.armor1.setRotationPoint(-0.5f, 14.0f, -2.5f);
        this.armor1.setTextureSize(256, 256);
        this.armor1.mirror = true;
        this.setRotation(this.armor1, 0.0f, 0.0f, 0.0f);
        this.armor3 = new ModelRenderer((ModelBase)this, 100, 0);
        this.armor3.addBox(0.0f, 0.0f, 0.0f, 6, 6, 8);
        this.armor3.setRotationPoint(-13.86667f, -13.0f, -3.0f);
        this.armor3.setTextureSize(256, 256);
        this.armor3.mirror = true;
        this.setRotation(this.armor3, 0.0f, 0.0f, 0.0f);
        this.armor4 = new ModelRenderer((ModelBase)this, 100, 0);
        this.armor4.addBox(0.0f, 0.0f, 0.0f, 6, 6, 8);
        this.armor4.setRotationPoint(6.0f, -13.0f, -3.0f);
        this.armor4.setTextureSize(256, 256);
        this.armor4.mirror = true;
        this.setRotation(this.armor4, 0.0f, 0.0f, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 0, 90);
        this.head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8);
        this.head.setRotationPoint(-1.0f, -13.0f, 1.0f);
        this.head.setTextureSize(256, 256);
        this.head.mirror = true;
        this.setRotation(this.head, 0.0f, 0.0f, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 90, 90);
        this.body.addBox(-4.0f, 0.0f, -2.0f, 14, 20, 6);
        this.body.setRotationPoint(-4.0f, -12.0f, 0.0f);
        this.body.setTextureSize(256, 256);
        this.body.mirror = true;
        this.setRotation(this.body, 0.0f, 0.0f, 0.0f);
        this.rightarm = new ModelRenderer((ModelBase)this, 40, 90);
        this.rightarm.addBox(-5.0f, 0.0f, 0.0f, 5, 17, 6);
        this.rightarm.setRotationPoint(-9.0f, -11.0f, -2.0f);
        this.rightarm.setTextureSize(256, 256);
        this.rightarm.mirror = true;
        this.setRotation(this.rightarm, 0.0f, 0.0f, 0.0872665f);
        this.leftarm = new ModelRenderer((ModelBase)this, 40, 90);
        this.leftarm.addBox(0.0f, 0.0f, 0.0f, 5, 17, 6);
        this.leftarm.setRotationPoint(7.0f, -11.0f, -2.0f);
        this.leftarm.setTextureSize(256, 256);
        this.leftarm.mirror = true;
        this.setRotation(this.leftarm, 0.0f, 0.0f, -0.0872665f);
        this.rightleg = new ModelRenderer((ModelBase)this, 90, 16);
        this.rightleg.addBox(-1.0f, 0.0f, -2.0f, 6, 16, 6);
        this.rightleg.setRotationPoint(-6.0f, 8.0f, 0.0f);
        this.rightleg.setTextureSize(256, 256);
        this.rightleg.mirror = true;
        this.setRotation(this.rightleg, 0.0f, 0.0f, 0.0f);
        this.leftleg = new ModelRenderer((ModelBase)this, 90, 16);
        this.leftleg.addBox(-3.0f, 0.0f, -2.0f, 6, 16, 6);
        this.leftleg.setRotationPoint(2.0f, 8.0f, 0.0f);
        this.leftleg.setTextureSize(256, 256);
        this.leftleg.mirror = true;
        this.setRotation(this.leftleg, 0.0f, 0.0f, 0.0f);
        this.armor2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.armor2.addBox(0.0f, 0.0f, 0.0f, 7, 8, 7);
        this.armor2.setRotationPoint(-8.5f, 14.0f, -2.5f);
        this.armor2.setTextureSize(256, 256);
        this.armor2.mirror = true;
        this.setRotation(this.armor2, 0.0f, 0.0f, 0.0f);
        this.armor6 = new ModelRenderer((ModelBase)this, 60, 0);
        this.armor6.addBox(0.0f, 0.0f, 0.0f, 5, 5, 2);
        this.armor6.setRotationPoint(-6.533333f, -10.0f, -3.266667f);
        this.armor6.setTextureSize(256, 256);
        this.armor6.mirror = true;
        this.setRotation(this.armor6, 0.0f, 0.0f, 0.0f);
        this.armor5 = new ModelRenderer((ModelBase)this, 60, 0);
        this.armor5.addBox(0.0f, 0.0f, 0.0f, 5, 5, 2);
        this.armor5.setRotationPoint(0.0f, -10.0f, -3.0f);
        this.armor5.setTextureSize(256, 256);
        this.armor5.mirror = true;
        this.setRotation(this.armor5, 0.0f, 0.0f, 0.0f);
        this.pescoco = new ModelRenderer((ModelBase)this, 120, 128);
        this.pescoco.addBox(0.0f, 0.0f, 0.0f, 6, 2, 6);
        this.pescoco.setRotationPoint(-4.0f, -14.0f, -2.0f);
        this.pescoco.setTextureSize(256, 256);
        this.pescoco.mirror = true;
        this.setRotation(this.pescoco, 0.0f, 0.0f, 0.0f);
    }

    public int func_78104_a() {
        return 8;
    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5);
        this.armor3.render(f5);
        this.armor4.render(f5);
        this.head.render(f5);
        this.body.render(f5);
        this.rightarm.render(f5);
        this.leftarm.render(f5);
        this.rightleg.render(f5);
        this.leftleg.render(f5);
        this.armor6.render(f5);
        this.armor5.render(f5);
        this.pescoco.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5) {
        this.rightleg.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 1.4f * f1;
        this.leftleg.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 1.4f * f1;
        this.leftarm.rotateAngleX = MathHelper.cos((float)(f * 0.6662f)) * 0.4f * f1;
        this.rightarm.rotateAngleX = MathHelper.cos((float)(f * 0.6662f + 3.141593f)) * 0.4f * f1;
    }
}

