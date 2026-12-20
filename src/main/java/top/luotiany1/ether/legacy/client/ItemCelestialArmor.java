package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class ItemCelestialArmor
extends ItemArmor {
    public ItemCelestialArmor(int par1, ArmorMaterial par2EnumArmorMaterial, int par3, int par4) {
        super(par2EnumArmorMaterial, par3, par4);
    }

    public String getTextureFile() {
        return "/items.png";
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    public String getArmorTexture(ItemStack stack, Entity entity, int slot, int layer) {
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.CelestialHelmet) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.CelestialPlate) || Legacy.itemId(this) == Legacy.itemId(mod_olympian.CelestialBoots)) {
            return "etherlegacy:textures/armor/celestial_1.png";
        }
        if (Legacy.itemId(this) == Legacy.itemId(mod_olympian.CelestialLegs)) {
            return "etherlegacy:textures/armor/celestial_2.png";
        }
        return null;
    }
}

