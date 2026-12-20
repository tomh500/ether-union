package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemHammer
extends Item {
    private int weaponDamage;
    int achievementTrigger;
    private Object toolMaterial;

    public ItemHammer(int ItemID, ToolMaterial material) {
        super();
    }

    public float getStrVsBlock(ItemStack var1, Block var2) {
        return Legacy.id(var2) != Legacy.id(Blocks.stone) ? 1.5f : 5.0f;
    }

    public boolean hitEntity(ItemStack var1, net.minecraft.entity.EntityLivingBase var2, net.minecraft.entity.EntityLivingBase var3) {
        ++this.achievementTrigger;
        if (var2 instanceof EntityLiving) ((EntityLiving)var2).spawnExplosionParticle();
        var1.damageItem(1, (EntityLivingBase)var3);
        var2.motionY += (double)0.7225f;
        if (this.achievementTrigger == 50) {
            // empty if block
        }
        return true;
    }

    public boolean onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5, EntityLiving var6) {
        var1.damageItem(1, (EntityLivingBase)var6);
        return true;
    }

    public int getDamageVsEntity(Entity var1) {
        return this.weaponDamage;
    }

    public boolean isFull3D() {
        return true;
    }

    public EnumAction getItemUseAction(ItemStack var1) {
        return EnumAction.block;
    }

    public int getMaxItemUseDuration(ItemStack var1) {
        return 72000;
    }

    public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
        if (var3.onGround) {
            var3.motionY += 1.0;
            return var1;
        }
        return var1;
    }

    public boolean canItemHarvestBlock(Block var1) {
        return Legacy.id(var1) == Legacy.id(Blocks.stone);
    }
}

