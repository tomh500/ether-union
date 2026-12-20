package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.world.World;

public class ItemIce
extends ItemSword {
    public ItemIce(int ItemID, ToolMaterial material) {
        super(material);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    public boolean onItemUse(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
        if (par7 == 0) {
            --par5;
        }
        if (par7 == 1) {
            ++par5;
        }
        if (par7 == 2) {
            --par6;
        }
        if (par7 == 3) {
            ++par6;
        }
        if (par7 == 4) {
            --par4;
        }
        if (par7 == 5) {
            ++par4;
        }
        if (!par2EntityPlayer.canPlayerEdit(par4, par5, par6, par7, par1ItemStack)) {
            return false;
        }
        int i1 = Legacy.getBlockId(par3World, par4, par5, par6);
        if (i1 == 0) {
            par3World.playSoundEffect((double)par4 + 0.5, (double)par5 + 0.5, (double)par6 + 0.5, "fire.ignite", 1.0f, itemRand.nextFloat() * 0.4f + 0.8f);
            Legacy.setBlock(par3World, par4 + 0, par5 + 1, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 1, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 1, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 1, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 2, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 2, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 2, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 2, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 3, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 3, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 3, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 0, par5 + 3, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 0, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 0, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 1, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 1, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 2, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 2, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 3, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 3, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 4, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 1, par5 + 4, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 0, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 0, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 1, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 1, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 2, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 2, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 3, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 3, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 4, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 2, par5 + 4, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 1, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 1, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 1, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 1, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 2, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 2, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 2, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 2, par6 + 3, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 3, par6 + 0, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 3, par6 + 1, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 3, par6 + 2, Legacy.id(Blocks.ice));
            Legacy.setBlock(par3World, par4 + 3, par5 + 3, par6 + 3, Legacy.id(Blocks.ice));
        }
        par1ItemStack.damageItem(1, (EntityLivingBase)par2EntityPlayer);
        return true;
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

