package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemThunder
extends ItemSword {
    public ItemThunder(int ItemID, ToolMaterial material) {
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
        if (Legacy.itemId(itemstack) == Legacy.itemId(mod_olympian.ThunderSword)) {
            int var0 = itemstack.getMetadata();
            int var1 = 700 - var0;
            list.add("\u00a78 Damage : 5");
            list.add("\u00a78 Rightclick : Special Effect");
            list.add("\u00a78 Durability : " + var1);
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
        MovingObjectPosition movingobjectposition = world.rayTraceBlocks(vec3d, vec3d1, false, true, false);
        if (movingobjectposition == null) {
            return itemstack;
        }
        if (movingobjectposition.typeOfHit == MovingObjectType.BLOCK) {
            int i = movingobjectposition.blockX;
            int j = movingobjectposition.blockY;
            int k = movingobjectposition.blockZ;
            world.spawnEntityInWorld((Entity)new EntityLightningBolt(world, (double)i, (double)j, (double)k));
        }
        itemstack.stackSize = 1;
        itemstack.damageItem(1, (EntityLivingBase)entityplayer);
        return itemstack;
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

