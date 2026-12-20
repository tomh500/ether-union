package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemEssenceOlympian
extends ItemFood {
    public ItemEssenceOlympian(int par1, int par2, float par3, boolean par4) {
        super(par2, par3, par4);
        this.setHasSubtypes(true);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() > 0;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    protected void onFoodEaten(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
        if (par1ItemStack.getMetadata() > 0) {
            if (!par2World.isRemote) {
                par3EntityPlayer.addPotionEffect(new PotionEffect(Potion.resistance.id, 5000, 2));
                par3EntityPlayer.addPotionEffect(new PotionEffect(Potion.waterBreathing.id, 6000, 1));
                par3EntityPlayer.addPotionEffect(new PotionEffect(Potion.nightVision.id, 6000, 1));
                par3EntityPlayer.addPotionEffect(new PotionEffect(Potion.heal.id, 900, 0));
            }
        } else {
            super.onFoodEaten(par1ItemStack, par2World, par3EntityPlayer);
        }
    }

    public EnumAction getItemUseAction(ItemStack par1ItemStack) {
        return EnumAction.drink;
    }

    @SideOnly(value=Side.CLIENT)
    public void getSubItems(net.minecraft.item.Item par1, CreativeTabs par2CreativeTabs, List par3List) {
        par3List.add(Legacy.stack(par1, 1, 0));
        par3List.add(Legacy.stack(par1, 1, 1));
    }
}

