package top.luotiany1.ether.reborn.common.items;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemThunder
extends ItemSword {
    public ItemThunder(Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.setCreativeTab(AOM.tabItems);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMaxStackSize() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    public void addInformation(ItemStack itemstack, EntityPlayer entityplayer, List list, boolean par4) {
        if (itemstack.getItem() == ItemManager.ThunderSword) {
            int var0 = itemstack.getMaxStackSize();
            int var1 = 700 - var0;
            list.add("\u00ef\u00bf\u00bd8 Damage : 5");
            list.add("\u00ef\u00bf\u00bd8 Rightclick : Special Effect");
            list.add("\u00ef\u00bf\u00bd8 Durability : " + var1);
        }
    }

    public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
        float f9;
        float f6;
        float f8;
        double d3;
        float f5;
        float f = 1.0f;
        float f1 = entityplayer.prevRotationPitch + (entityplayer.rotationPitch - entityplayer.prevRotationPitch) * f;
        float f2 = entityplayer.prevRotationYaw + (entityplayer.rotationYaw - entityplayer.prevRotationYaw) * f;
        double d = entityplayer.prevPosX + (entityplayer.posX - entityplayer.prevPosX) * (double)f;
        double d1 = entityplayer.prevPosY + (entityplayer.posY - entityplayer.prevPosY) * (double)f + 1.62 - (double)entityplayer.yOffset;
        double d2 = entityplayer.prevPosZ + (entityplayer.posZ - entityplayer.prevPosZ) * (double)f;
        Vec3 vec3d = Vec3.createVectorHelper((double)d, (double)d1, (double)d2);
        float f3 = MathHelper.cos((float)(-f2 * 0.01745329f - 3.141593f));
        float f4 = MathHelper.sin((float)(-f2 * 0.01745329f - 3.141593f));
        float f7 = f4 * (f5 = -MathHelper.cos((float)(-f1 * 0.01745329f)));
        Vec3 vec3d1 = vec3d.addVector((double)f7 * (d3 = 5000.0), (double)(f8 = (f6 = MathHelper.sin((float)(-f1 * 0.01745329f)))) * d3, (double)(f9 = f3 * f5) * d3);
        MovingObjectPosition movingobjectposition = world.rayTraceBlocks(vec3d, vec3d1);
        if (movingobjectposition == null) {
            return itemstack;
        }
        int i = movingobjectposition.blockX;
        int j = movingobjectposition.blockY;
        int k = movingobjectposition.blockZ;
        world.spawnEntityInWorld((Entity)new EntityLightningBolt(world, (double)i, (double)j, (double)k));
        itemstack.stackSize = 1;
        itemstack.damageItem(1, (EntityLivingBase)entityplayer);
        return itemstack;
    }
}

