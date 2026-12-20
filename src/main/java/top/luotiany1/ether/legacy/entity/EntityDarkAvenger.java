package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityDarkAvenger
extends EntityMob {
    private int teleportDelay = 0;
    private int field_70826_g = 0;

    public EntityDarkAvenger(World par1World) {
        super(par1World);
        this.setSize(0.6f, 2.9f);
        this.stepHeight = 1.0f;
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

    private boolean shouldAttackPlayer(EntityPlayer par1EntityPlayer) {
        ItemStack var2 = par1EntityPlayer.inventory.armorInventory[3];
        if (var2 != null && Legacy.itemId(var2) == Legacy.id(Blocks.pumpkin)) {
            return false;
        }
        Vec3 var3 = par1EntityPlayer.getLook(1.0f).normalize();
        Vec3 var4 = net.minecraft.util.Vec3.createVectorHelper(this.posX - par1EntityPlayer.posX, this.boundingBox.minY + (double)(this.height / 2.0f) - (par1EntityPlayer.posY + (double)par1EntityPlayer.getEyeHeight()), this.posZ - par1EntityPlayer.posZ);
        double var5 = var4.lengthVector();
        double var7 = var3.dotProduct(var4 = var4.normalize());
        return var7 > 1.0 - 0.025 / var5 ? par1EntityPlayer.canEntityBeSeen((Entity)this) : false;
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
            int var4;
            int var3;
            int var2;
            if (this.rand.nextInt(20) == 0) {
                var1 = MathHelper.floor_double((double)(this.posX - 2.0 + this.rand.nextDouble() * 4.0));
                var2 = MathHelper.floor_double((double)(this.posY + this.rand.nextDouble() * 3.0));
                var3 = MathHelper.floor_double((double)(this.posZ - 2.0 + this.rand.nextDouble() * 4.0));
                var4 = Legacy.getBlockId(this.worldObj, var1, var2, var3);
            } else if (this.rand.nextInt(2000) == 0) {
                var1 = MathHelper.floor_double((double)(this.posX - 1.0 + this.rand.nextDouble() * 2.0));
                var2 = MathHelper.floor_double((double)(this.posY + this.rand.nextDouble() * 2.0));
                var3 = MathHelper.floor_double((double)(this.posZ - 1.0 + this.rand.nextDouble() * 2.0));
                var4 = Legacy.getBlockId(this.worldObj, var1, var2, var3);
                int var5 = Legacy.getBlockId(this.worldObj, var1, var2 - 1, var3);
                if (var4 != 0 || var5 <= 0 || Legacy.block(var5).renderAsNormalBlock()) {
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

    protected boolean teleportToEntity(Entity par1Entity) {
        Vec3 var2 = net.minecraft.util.Vec3.createVectorHelper(this.posX - par1Entity.posX, this.boundingBox.minY + (double)(this.height / 2.0f) - par1Entity.posY + (double)par1Entity.getEyeHeight(), this.posZ - par1Entity.posZ);
        var2 = var2.normalize();
        double var3 = 16.0;
        double var5 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - var2.xCoord * var3;
        double var7 = this.posY + (double)(this.rand.nextInt(16) - 8) - var2.yCoord * var3;
        double var9 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - var2.zCoord * var3;
        return this.teleportTo(var5, var7, var9);
    }

    protected boolean teleportTo(double par1, double par3, double par5) {
        int var18;
        int var16;
        int var15;
        double var7 = this.posX;
        double var9 = this.posY;
        double var11 = this.posZ;
        this.posX = par1;
        this.posY = par3;
        this.posZ = par5;
        boolean var13 = false;
        int var14 = MathHelper.floor_double((double)this.posX);
        if (this.worldObj.blockExists(var14, var15 = MathHelper.floor_double((double)this.posY), var16 = MathHelper.floor_double((double)this.posZ))) {
            boolean var17 = false;
            while (!var17 && var15 > 0) {
                var18 = Legacy.getBlockId(this.worldObj, var14, var15 - 1, var16);
                if (var18 != 0 && Legacy.block(var18).getMaterial().blocksMovement()) {
                    var17 = true;
                    continue;
                }
                this.posY -= 1.0;
                --var15;
            }
            if (var17) {
                this.setPosition(this.posX, this.posY, this.posZ);
                if (this.worldObj.getCollidingBoundingBoxes((Entity)this, this.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(this.boundingBox)) {
                    var13 = true;
                }
            }
        }
        if (!var13) {
            this.setPosition(var7, var9, var11);
            return false;
        }
        int var30 = 128;
        for (var18 = 0; var18 < var30; ++var18) {
            double var19 = (double)var18 / ((double)var30 - 1.0);
            float var21 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float var22 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float var23 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            double var24 = var7 + (this.posX - var7) * var19 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            double var26 = var9 + (this.posY - var9) * var19 + this.rand.nextDouble() * (double)this.height;
            double var28 = var11 + (this.posZ - var11) * var19 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            this.worldObj.spawnParticle("smoke", var24, var26, var28, (double)var21, (double)var22, (double)var23);
        }
        return true;
    }

    protected int legacyDropItemId() {
        return Legacy.itemId(Items.golden_apple);
    }

    protected void dropFewItems(boolean par1, int par2) {
        int var3 = this.legacyDropItemId();
        if (var3 > 0) {
            int var4 = this.rand.nextInt(2 + par2);
            for (int var5 = 0; var5 < var4; ++var5) {
                Legacy.dropItem(this, var3, 1);
            }
        }
    }

    public void setCarryingData(int par1) {
        this.dataWatcher.updateObject(17, (Object)((byte)(par1 & 0xFF)));
    }

    public boolean attackEntityFrom(DamageSource par1DamageSource, float par2) {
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
    @Override protected net.minecraft.item.Item getDropItem() {
        return net.minecraft.item.Item.getItemById(legacyDropItemId());
    }
}
