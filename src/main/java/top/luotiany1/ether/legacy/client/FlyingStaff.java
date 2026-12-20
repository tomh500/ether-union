package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class FlyingStaff
extends Item {
    public FlyingStaff(int ItemID) {
        super();
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.epic : EnumRarity.epic;
    }

    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player) {
        double calculatedY;
        player.motionY = 0.7;
        double calculatedX = 10.0 * (double)(-MathHelper.sin((float)(player.rotationYaw / 180.0f * (float)Math.PI)) * MathHelper.cos((float)(player.rotationPitch / 180.0f * (float)Math.PI)) * 0.4f);
        double calculatedZ = 10.0 * (double)(MathHelper.cos((float)(player.rotationYaw / 180.0f * (float)Math.PI)) * MathHelper.cos((float)(player.rotationPitch / 180.0f * (float)Math.PI)) * 0.4f);
        player.motionY = calculatedY = 10.0 * (double)(-MathHelper.sin((float)(player.rotationPitch / 180.0f * (float)Math.PI)) * 0.4f);
        player.motionX = calculatedX;
        player.motionZ = calculatedZ;
        player.fallDistance = 0.0f;
        return itemStack;
    }

    public void onUpdate(ItemStack par1ItemStack, World par2World, Entity par3Entity, int par4, boolean par5) {
        super.onUpdate(par1ItemStack, par2World, par3Entity, par4, par5);
        par3Entity.fallDistance = 0.0f;
    }

    public boolean onUsingItemTick(ItemStack par1ItemStack, Entity par2EntityLivingBase, EntityLiving par3EntityLivingBase) {
        float var4 = 1.0f;
        int i = (int)(par2EntityLivingBase.motionX + ((double)par2EntityLivingBase.chunkCoordX - par2EntityLivingBase.motionX) * (double)var4);
        int j = (int)(par2EntityLivingBase.motionY + ((double)par2EntityLivingBase.chunkCoordY - par2EntityLivingBase.motionY) * (double)var4 + 1.62 - par2EntityLivingBase.motionY);
        int k = (int)(par2EntityLivingBase.motionZ + ((double)par2EntityLivingBase.chunkCoordY - par2EntityLivingBase.motionZ) * (double)var4);
        par3EntityLivingBase.motionY += 2.0;
        return true;
    }

    public EnumAction getItemUseAction(ItemStack itemstack1) {
        return EnumAction.block;
    }

    public String getTextureFile() {
        return "/items.png";
    }
}

