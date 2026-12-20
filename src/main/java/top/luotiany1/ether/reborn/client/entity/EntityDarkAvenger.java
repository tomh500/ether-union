package top.luotiany1.ether.reborn.client.entity;

import cpw.mods.fml.common.eventhandler.Event;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;

public class EntityDarkAvenger
extends EntityMob {
    private int teleportDelay = 0;
    private int stareTimer = 0;

    public EntityDarkAvenger(World par1World) {
        super(par1World);
        this.setSize(0.6f, 2.9f);
        this.stepHeight = 1.0f;
    }

    public boolean getCanSpawnHere() {
        return true;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(5.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.8f);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(17, (Object)0);
    }

    public int getAttackStrength(Entity par1Entity) {
        return 3;
    }

    public void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readEntityFromNBT(par1NBTTagCompound);
    }

    private boolean shouldAttackPlayer(EntityPlayer par1EntityPlayer) {
        ItemStack itemstack = par1EntityPlayer.inventory.armorInventory[3];
        if (itemstack != null && itemstack.getItem() == Item.getItemFromBlock((Block)Blocks.pumpkin)) {
            return false;
        }
        Vec3 vec3 = par1EntityPlayer.getLook(1.0f).normalize();
        Vec3 vec31 = Vec3.createVectorHelper((double)(this.posX - par1EntityPlayer.posX), (double)(this.boundingBox.minY + (double)(this.height / 2.0f) - (par1EntityPlayer.posY + (double)par1EntityPlayer.getEyeHeight())), (double)(this.posZ - par1EntityPlayer.posZ));
        double d0 = vec31.lengthVector();
        double d1 = vec3.dotProduct(vec31 = vec31.normalize());
        return d1 > 1.0 - 0.025 / d0 ? par1EntityPlayer.canEntityBeSeen((Entity)this) : false;
    }

    protected void attackEntity(Entity par1Entity, float par2) {
        float var3 = this.getBrightness(1.0f);
        if (var3 > 0.5f && this.rand.nextInt(100) == 0) {
            this.entityToAttack = null;
        } else if (par2 > 2.0f && par2 < 6.0f && this.rand.nextInt(10) == 0) {
            if (this.onGround) {
                double var4 = par1Entity.posX - this.posX;
                double var6 = par1Entity.posZ - this.posZ;
                float var8 = MathHelper.sqrt_double((double)(var4 * var4 + var6 * var6));
                this.motionX = var4 / (double)var8 * 0.5 * (double)0.8f + this.motionX * (double)0.2f;
                this.motionZ = var6 / (double)var8 * 0.5 * (double)0.8f + this.motionZ * (double)0.2f;
                this.motionY = 0.4f;
            }
        } else {
            super.attackEntity(par1Entity, par2);
        }
    }

    public void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeEntityToNBT(par1NBTTagCompound);
    }

    public void onLivingUpdate() {
        float var6;
        int var1;
        if (this.isWet()) {
            this.attackEntityFrom(DamageSource.drown, 1);
        }
        if (!this.worldObj.isRemote) {
            // empty if block
        }
        if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
            Block var4;
            int var3;
            int Vec32;
            if (this.rand.nextInt(20) == 0) {
                var1 = MathHelper.floor_double((double)(this.posX - 2.0 + this.rand.nextDouble() * 4.0));
                Vec32 = MathHelper.floor_double((double)(this.posY + this.rand.nextDouble() * 3.0));
                var3 = MathHelper.floor_double((double)(this.posZ - 2.0 + this.rand.nextDouble() * 4.0));
                var4 = this.worldObj.getBlock(var1, Vec32, var3);
            } else if (this.rand.nextInt(2000) == 0) {
                var1 = MathHelper.floor_double((double)(this.posX - 1.0 + this.rand.nextDouble() * 2.0));
                Vec32 = MathHelper.floor_double((double)(this.posY + this.rand.nextDouble() * 2.0));
                var3 = MathHelper.floor_double((double)(this.posZ - 1.0 + this.rand.nextDouble() * 2.0));
                var4 = this.worldObj.getBlock(var1, Vec32, var3);
                Block var5 = this.worldObj.getBlock(var1, Vec32 - 1, var3);
                if (var4.getMaterial() != Material.air || var5.getMaterial() == Material.air || var5.renderAsNormalBlock()) {
                    // empty if block
                }
            }
        }
        for (var1 = 0; var1 < 2; ++var1) {
            this.worldObj.spawnParticle("smoke", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height - 0.25, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, (this.rand.nextDouble() - 0.5) * 2.0, -this.rand.nextDouble(), (this.rand.nextDouble() - 0.5) * 2.0);
        }
        if (this.worldObj.isDaytime() && !this.worldObj.isRemote && (var6 = this.getBrightness(1.0f)) > 0.5f && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double((double)this.posX), MathHelper.floor_double((double)this.posY), MathHelper.floor_double((double)this.posZ)) && this.rand.nextFloat() * 30.0f < (var6 - 0.4f) * 2.0f) {
            this.entityToAttack = null;
            this.teleportRandomly();
        }
        if (this.isWet() || this.isBurning()) {
            this.entityToAttack = null;
            this.teleportRandomly();
        }
        this.isJumping = false;
        if (this.entityToAttack != null) {
            this.faceEntity(this.entityToAttack, 100.0f, 100.0f);
        }
        if (!this.worldObj.isRemote && this.isEntityAlive()) {
            if (this.entityToAttack != null) {
                if (this.entityToAttack instanceof EntityPlayer && this.shouldAttackPlayer((EntityPlayer)this.entityToAttack)) {
                    this.moveForward = 0.0f;
                    this.moveStrafing = 0.0f;
                    if (this.entityToAttack.getDistanceSqToEntity((Entity)this) < 6.0) {
                        this.teleportRandomly();
                    }
                    this.teleportDelay = 0;
                } else if (this.entityToAttack.getDistanceSqToEntity((Entity)this) > 256.0 && this.teleportDelay++ >= 30 && this.teleportToEntity(this.entityToAttack)) {
                    this.teleportDelay = 0;
                }
            } else {
                this.teleportDelay = 0;
            }
        }
        super.onLivingUpdate();
    }

    protected boolean teleportRandomly() {
        double var1 = this.posX + (this.rand.nextDouble() - 0.5) * 6.0;
        double var3 = this.posY + (double)(this.rand.nextInt(64) - 32);
        double var5 = this.posZ + (this.rand.nextDouble() - 0.5) * 6.0;
        return this.teleportTo(var1, var3, var5);
    }

    protected boolean teleportToEntity(Entity p_70816_1_) {
        Vec3 vec3 = Vec3.createVectorHelper((double)(this.posX - p_70816_1_.posX), (double)(this.boundingBox.minY + (double)(this.height / 2.0f) - p_70816_1_.posY + (double)p_70816_1_.getEyeHeight()), (double)(this.posZ - p_70816_1_.posZ));
        vec3 = vec3.normalize();
        double d0 = 16.0;
        double d1 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.xCoord * d0;
        double d2 = this.posY + (double)(this.rand.nextInt(16) - 8) - vec3.yCoord * d0;
        double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.zCoord * d0;
        return this.teleportTo(d1, d2, d3);
    }

    protected boolean teleportTo(double par1, double par3, double par5) {
        int k;
        int j;
        EnderTeleportEvent event = new EnderTeleportEvent((EntityLivingBase)this, par1, par3, par5, 0.0f);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return false;
        }
        double d3 = this.posX;
        double d4 = this.posY;
        double d5 = this.posZ;
        this.posX = event.targetX;
        this.posY = event.targetY;
        this.posZ = event.targetZ;
        boolean flag = false;
        int i = MathHelper.floor_double((double)this.posX);
        if (this.worldObj.blockExists(i, j = MathHelper.floor_double((double)this.posY), k = MathHelper.floor_double((double)this.posZ))) {
            boolean flag1 = false;
            while (!flag1 && j > 0) {
                Block block = this.worldObj.getBlock(i, j - 1, k);
                if (block.getMaterial().blocksMovement()) {
                    flag1 = true;
                    continue;
                }
                this.posY -= 1.0;
                --j;
            }
            if (flag1) {
                this.setPosition(this.posX, this.posY, this.posZ);
                if (this.worldObj.getCollidingBoundingBoxes((Entity)this, this.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(this.boundingBox)) {
                    flag = true;
                }
            }
        }
        if (!flag) {
            this.setPosition(d3, d4, d5);
            return false;
        }
        int short1 = 128;
        for (int l = 0; l < short1; ++l) {
            double d6 = (double)l / ((double)short1 - 1.0);
            float f = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float f1 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float f2 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            double d7 = d3 + (this.posX - d3) * d6 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            double d8 = d4 + (this.posY - d4) * d6 + this.rand.nextDouble() * (double)this.height;
            double d9 = d5 + (this.posZ - d5) * d6 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            this.worldObj.spawnParticle("portal", d7, d8, d9, (double)f, (double)f1, (double)f2);
        }
        this.worldObj.playSoundEffect(d3, d4, d5, "mob.endermen.portal", 1.0f, 1.0f);
        this.playSound("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }

    protected Item getDropItem() {
        return Items.ender_pearl;
    }

    public void setCarryingData(int par1) {
        this.dataWatcher.updateObject(17, (Object)((byte)(par1 & 0xFF)));
    }

    public boolean attackEntityFrom(DamageSource par1DamageSource, int par2) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (par1DamageSource instanceof EntityDamageSourceIndirect) {
            for (int var3 = 0; var3 < 64; ++var3) {
                if (!this.teleportRandomly()) continue;
                return true;
            }
            return false;
        }
        return super.attackEntityFrom(par1DamageSource, (float)par2);
    }

    public boolean isScreaming() {
        return this.dataWatcher.getWatchableObjectByte(18) > 0;
    }

    public int getDragonHealth() {
        return this.dataWatcher.getWatchableObjectInt(16);
    }
}

