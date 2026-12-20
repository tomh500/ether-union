package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemRubyArmor
extends ItemArmor {
    public ItemRubyArmor(int par1, ArmorMaterial par2EnumArmorMaterial, int par3, int par4) {
        super(par2EnumArmorMaterial, par3, par4);
    }

    public String getTextureFile() {
        return "/items.png";
    }

    public void onUpdate(ItemStack par1ItemStack, World par2World, Entity par3Entity, int par4, boolean par5) {
        super.onUpdate(par1ItemStack, par2World, par3Entity, par4, par5);
        par3Entity.fallDistance = 0.0f;
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, int layer) {
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.RubyHelmet) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.RubyPlate) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.RubyBoots)) {
            return "etherlegacy:textures/armor/Ruby_1.png";
        }
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.RubyLegs)) {
            return "etherlegacy:textures/armor/Ruby_2.png";
        }
        return null;
    }
}

