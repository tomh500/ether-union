package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.client.entity.EntityDecomposition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemStaffWither
extends Item {
    public ItemStaffWither(Item.ToolMaterial toolMaterial) {
        this.maxStackSize = 1;
        toolMaterial.getClass();
        this.setCreativeTab(AOM.tabItems);
    }

    public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
        if (!world.isRemote) {
            Vec3 look = entityplayer.getLookVec();
            EntityDecomposition fireball2 = new EntityDecomposition(world);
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
}

