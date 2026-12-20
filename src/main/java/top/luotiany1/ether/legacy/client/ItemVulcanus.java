package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.entity.EntityAngelWave;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemVulcanus
extends ItemSword {
    public ItemVulcanus(int ItemID, ToolMaterial material) {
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

    public void addInformation(ItemStack itemstack, EntityPlayer entityplayer, List list, boolean par4) {
        if (Legacy.itemId(itemstack) == Legacy.itemId(mod_olympian.VulcanusSword)) {
            int var0 = itemstack.getMetadata();
            int var1 = 700 - var0;
            list.add("\u00a78 Damage : 5");
            list.add("\u00a78 Rightclick : Special Effect");
            list.add("\u00a78 Durability : " + var1);
        }
    }

    public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
        if (!world.isRemote) {
            Vec3 look = entityplayer.getLookVec();
            EntityAngelWave fireball2 = new EntityAngelWave(world);
            fireball2.setPosition(entityplayer.posX + look.xCoord * 3.0, entityplayer.posY + look.yCoord * 3.0, entityplayer.posZ + look.zCoord * 3.0);
            fireball2.accelerationX = look.xCoord * 0.1;
            fireball2.accelerationY = look.yCoord * 0.1;
            fireball2.accelerationZ = look.zCoord * 0.1;
            world.spawnEntityInWorld((Entity)fireball2);
        }
        itemstack.stackSize = 1;
        itemstack.damageItem(1, (EntityLivingBase)entityplayer);
        return itemstack;
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

