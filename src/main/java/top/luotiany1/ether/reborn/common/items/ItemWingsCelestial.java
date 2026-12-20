package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.client.entity.ModelWingedArmor;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemWingsCelestial
extends ItemArmor {
    @SideOnly(Side.CLIENT)
    private static ModelWingedArmor Wing1;
    @SideOnly(Side.CLIENT)
    private static ModelWingedArmor Wing2;
    @SideOnly(Side.CLIENT)
    ModelWingedArmor armorModel;

    @SideOnly(Side.CLIENT)
    public ModelBiped getWingModel(int id) {
        if (Wing1 == null) Wing1 = new ModelWingedArmor(1.0f);
        if (Wing2 == null) Wing2 = new ModelWingedArmor(1.0f);
        switch (id) {
            case 0: {
                return Wing1;
            }
            case 1: {
                return Wing2;
            }
        }
        return Wing1;
    }

    public ItemWingsCelestial(ItemArmor.ArmorMaterial par1Material, int par2, int par3) {
        super(par1Material, par2, par3);
        this.setCreativeTab(AOM.tabItems);
    }

    @SideOnly(value=Side.CLIENT)
    public ModelWingedArmor getArmorModel(EntityLivingBase entityLiving, ItemStack itemStack, int armorSlot) {
        if (this.armorModel == null) this.armorModel = (ModelWingedArmor)getWingModel(0);
        if (itemStack != null) {
            if (itemStack.getItem() instanceof ItemWingsCelestial) {
                int type = ((ItemArmor)itemStack.getItem()).armorType;
                this.armorModel = type == 1 || type == 3 ? (ModelWingedArmor)this.getWingModel(0) : (ModelWingedArmor)this.getWingModel(1);
            }
            this.armorModel.bipedHead.showModel = armorSlot == 0;
            this.armorModel.bipedHeadwear.showModel = armorSlot == 0;
            this.armorModel.bipedBody.showModel = armorSlot == 1 || armorSlot == 2;
            this.armorModel.bipedRightArm.showModel = armorSlot == 1;
            this.armorModel.bipedLeftArm.showModel = armorSlot == 1;
            this.armorModel.bipedRightLeg.showModel = armorSlot == 2 || armorSlot == 3;
            this.armorModel.bipedLeftLeg.showModel = armorSlot == 2 || armorSlot == 3;
            this.armorModel.isSneak = entityLiving.isSneaking();
            this.armorModel.isRiding = entityLiving.isRiding();
            this.armorModel.isChild = entityLiving.isChild();
            if (entityLiving instanceof EntityPlayer) {
                this.armorModel.aimedBow = ((EntityPlayer)entityLiving).getItemInUseDuration() > 2;
            }
            return this.armorModel;
        }
        return this.armorModel;
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, String type) {
        if (stack.getItem() == ItemManager.wingsCelestial) {
            return "ether:textures/models/wings/angelCelestial.png";
        }
        if (stack.getItem() == ItemManager.wingsCelestial) {
            return "ether:textures/models/wings/angelCelestial.png";
        }
        return null;
    }
}

