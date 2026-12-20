package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.common.IPlantable;

public class ItemAppleSeeds
extends Item
implements IPlantable {
    private int blockType;
    private int soilBlockID;

    public ItemAppleSeeds(int par1, int par2, int par3) {
        super();
        this.blockType = par2;
        this.soilBlockID = par3;
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    public boolean onItemUse(ItemStack par1ItemStack, EntityPlayer par2EntityPlayer, World par3World, int par4, int par5, int par6, int par7, float par8, float par9, float par10) {
        if (par7 != 1) {
            return false;
        }
        if (par2EntityPlayer.canPlayerEdit(par4, par5, par6, par7, par1ItemStack) && par2EntityPlayer.canPlayerEdit(par4, par5 + 1, par6, par7, par1ItemStack)) {
            int i1 = Legacy.getBlockId(par3World, par4, par5, par6);
            Block soil = Legacy.block(i1);
            if (soil != null && soil.canSustainPlant(par3World, par4, par5, par6, ForgeDirection.UP, (IPlantable)this) && par3World.isAirBlock(par4, par5 + 1, par6)) {
                Legacy.setBlock(par3World, par4, par5 + 1, par6, this.blockType);
                --par1ItemStack.stackSize;
                return true;
            }
            return false;
        }
        return false;
    }

    public EnumPlantType getPlantType(net.minecraft.world.IBlockAccess world, int x, int y, int z) {
        return this.blockType == Legacy.id(Blocks.nether_wart) ? EnumPlantType.Nether : EnumPlantType.Crop;
    }

    public Block getPlant(net.minecraft.world.IBlockAccess world, int x, int y, int z) {
        return Legacy.block(this.blockType);
    }

    public int getPlantMetadata(net.minecraft.world.IBlockAccess world, int x, int y, int z) {
        return 0;
    }
}

