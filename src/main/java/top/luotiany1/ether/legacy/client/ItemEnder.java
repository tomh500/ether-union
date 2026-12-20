package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.entity.EntityCustomEnderPearl;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemEnder
extends ItemSword {
    public ItemEnder(int ItemID, ToolMaterial material) {
        super(material);
    }

    public boolean hitEntity(ItemStack par1ItemStack, net.minecraft.entity.EntityLivingBase par2EntityLiving, net.minecraft.entity.EntityLivingBase par3EntityLiving) {
        par1ItemStack.damageItem(1, (EntityLivingBase)par3EntityLiving);
        par2EntityLiving.addPotionEffect(new PotionEffect(Potion.wither.id, 200, 2));
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    public void addInformation(ItemStack itemstack, EntityPlayer entityplayer, List list, boolean par4) {
        if (Legacy.itemId(itemstack) == Legacy.itemId(mod_olympian.EnderSword)) {
            int var0 = itemstack.getMetadata();
            int var1 = 700 - var0;
            list.add("\u00a78 Damage : 5");
            list.add("\u00a78 Rightclick : Special Effect");
            list.add("\u00a78 Durability : " + var1);
        }
    }

    public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
        if (!par3EntityPlayer.capabilities.isCreativeMode) {
            // empty if block
        }
        par2World.playSoundAtEntity((Entity)par3EntityPlayer, "random.bow", 0.5f, 0.4f / (itemRand.nextFloat() * 0.4f + 0.8f));
        if (!par2World.isRemote) {
            par2World.spawnEntityInWorld((Entity)new EntityCustomEnderPearl(par2World, par3EntityPlayer));
        }
        return par1ItemStack;
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

