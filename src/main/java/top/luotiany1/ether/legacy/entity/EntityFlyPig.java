package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EtherFly;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFlyPig
extends EtherFly {
    public int courseChangeCooldown = 0;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    private Entity targetedEntity = null;
    private int aggroCooldown = 0;
    public int prevAttackCounter = 0;
    public int attackCounter = 0;
    protected float moveForward;
    public boolean tamed;
    public String ownerName;
    public boolean stationary = false;
    public float prevLegYaw;
    public float legYaw;
    public float legSwing;
    private boolean leap;
    public float field_752_b;
    public float destPos;
    public float field_757_d;
    public float field_756_e;
    public float field_755_h;
    public int timeUntilNextEgg;
    public int jrem;
    int petalsEaten;
    boolean wellFed;
    boolean followPlayer;
    public boolean jpress;
    public boolean baby;
    public boolean grown;
    public boolean saddled;

    public EntityFlyPig(World par1World) {
        super(par1World);
        this.isImmuneToFire = true;
        this.experienceValue = 5;
        this.setSize(0.9f, 1.3f);
        this.stepHeight = 1.0f;
        this.ignoreFrustumCheck = true;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
    }

    @Override
    protected boolean isMovementCeased() {
        return this.stationary;
    }

    public void moveEntityWithHeading(float par1, float par2) {
        if (this.isInWater()) {
            this.moveFlying(par1, par2, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= (double)0.8f;
            this.motionY *= (double)0.8f;
            this.motionZ *= (double)0.8f;
        } else if (this.handleLavaMovement()) {
            this.moveFlying(par1, par2, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.5;
            this.motionY *= 0.5;
            this.motionZ *= 0.5;
        } else {
            float var3 = 0.91f;
            if (this.onGround) {
                var3 = 0.54600006f;
                int var4 = Legacy.getBlockId(this.worldObj, MathHelper.floor_double((double)this.posX), MathHelper.floor_double((double)this.boundingBox.minY) - 1, MathHelper.floor_double((double)this.posZ));
                if (var4 > 0) {
                    var3 = Legacy.block(var4).slipperiness * 0.91f;
                }
            }
            float var8 = 0.16277136f / (var3 * var3 * var3);
            this.moveFlying(par1, par2, this.onGround ? 0.1f * var8 : 0.02f);
            var3 = 0.91f;
            if (this.onGround) {
                var3 = 0.54600006f;
                int var5 = Legacy.getBlockId(this.worldObj, MathHelper.floor_double((double)this.posX), MathHelper.floor_double((double)this.boundingBox.minY) - 1, MathHelper.floor_double((double)this.posZ));
                if (var5 > 0) {
                    var3 = Legacy.block(var5).slipperiness * 0.91f;
                }
            }
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= (double)var3;
            this.motionY *= (double)var3;
            this.motionZ *= (double)var3;
        }
        this.prevLegYaw = this.legYaw;
        double var10 = this.posX - this.prevPosX;
        double var9 = this.posZ - this.prevPosZ;
        float var7 = MathHelper.sqrt_double((double)(var10 * var10 + var9 * var9)) * 4.0f;
        if (var7 > 1.0f) {
            var7 = 1.0f;
        }
        this.legYaw += (var7 - this.legYaw) * 0.4f;
        this.legSwing += this.legYaw;
    }

    public void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeEntityToNBT(par1NBTTagCompound);
        par1NBTTagCompound.setBoolean("Saddle", this.getSaddled());
    }

    public void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readEntityFromNBT(par1NBTTagCompound);
        this.setSaddled(par1NBTTagCompound.getBoolean("Saddle"));
    }

    public boolean getSaddled() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setSaddled(boolean par1) {
        if (par1) {
            this.dataWatcher.updateObject(16, Byte.valueOf((byte)1));
        } else {
            this.dataWatcher.updateObject(16, Byte.valueOf((byte)0));
        }
    }

    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, Byte.valueOf((byte)0));
        this.dataWatcher.addObject(17, Byte.valueOf((byte)0));
    }

    public void updateRidden() {
        if (this.ridingEntity.isDead) {
            this.ridingEntity = null;
            return;
        }
        this.motionX = 0.0;
        this.motionZ = 0.0;
        this.motionY = 0.0;
        this.onUpdate();
        if (this.ridingEntity == null) {
            return;
        }
        this.ridingEntity.updateRiderPosition();
    }

    public double getMountedYOffset() {
        return (double)this.height * 0.0 + 1.5;
    }

    public boolean interact(EntityPlayer entityplayer) {
        if (this.getSaddled() && !this.worldObj.isRemote && this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer && this.riddenByEntity != entityplayer) {
            this.isJumping = false;
            this.moveStrafing = 0.0f;
            this.moveForward = 0.0f;
            this.randomYawVelocity = 0.0f;
            entityplayer.mountEntity((Entity)this);
            return true;
        }
        if (!this.worldObj.isRemote) {
            entityplayer.mountEntity((Entity)this);
        }
        return true;
    }

    protected boolean canTriggerWalking() {
        return this.onGround;
    }

    @Override
    public void moveEntity(double d, double d1, double d2) {
        if (this.riddenByEntity != null) {
            this.stationary = true;
            this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
            this.rotationPitch = 0.0f;
            this.prevRotationPitch = 0.0f;
            if (this.leap) {
                this.motionX += this.riddenByEntity.motionX * 0.0;
                this.motionZ += this.riddenByEntity.motionZ * 0.0;
                this.motionY += 0.0;
                this.leap = false;
            } else {
                this.motionX += this.riddenByEntity.motionX * 3.0;
                this.motionZ += this.riddenByEntity.motionZ * 3.0;
                EntityPlayer entityplayer = (EntityPlayer)this.riddenByEntity;
                if (entityplayer.isEating() && !this.isJumping) {
                    this.motionY += 0.1;
                }
            }
            if (this.isCollidedHorizontally && this.onGround) {
                this.motionY += (double)0.6f;
            }
            super.moveEntity(this.motionX, this.motionY, this.motionZ);
        } else {
            super.moveEntity(d, d1, d2);
            this.stationary = true;
        }
    }

    protected void updateEntityActionState() {
        byte var12;
        byte var21;
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting.getDifficultyId() == 0) {
            this.setDead();
        }
        this.despawnEntity();
        this.prevAttackCounter = this.attackCounter;
        double var1 = this.waypointX - this.posX;
        double var3 = this.waypointY - this.posY;
        double var5 = this.waypointZ - this.posZ;
        double var7 = var1 * var1 + var3 * var3 + var5 * var5;
        if (var7 < 1.0 || var7 > 3600.0) {
            this.waypointX = this.posX + (double)((this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f);
            this.waypointY = this.posY + (double)((this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f);
            this.waypointZ = this.posZ + (double)((this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f);
        }
        if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 2;
            if (this.isCourseTraversable(this.waypointX, this.waypointY, this.waypointZ, var7 = (double)MathHelper.sqrt_double((double)var7))) {
                this.motionX += var1 / var7 * 0.1;
                this.motionY += var3 / var7 * 0.1;
                this.motionZ += var5 / var7 * 0.1;
            } else {
                this.waypointX = this.posX;
                this.waypointY = this.posY;
                this.waypointZ = this.posZ;
            }
        }
        if (this.targetedEntity != null && this.targetedEntity.isDead) {
            this.targetedEntity = null;
        }
        if (this.targetedEntity == null || this.aggroCooldown-- <= 0) {
            this.targetedEntity = this.worldObj.getClosestVulnerablePlayerToEntity((Entity)this, 100.0);
            if (this.targetedEntity != null) {
                this.aggroCooldown = 20;
            }
        }
        double var9 = 64.0;
        if (this.targetedEntity != null && this.targetedEntity.getDistanceSqToEntity((Entity)this) < var9 * var9) {
            double var11 = this.targetedEntity.posX - this.posX;
            double var13 = this.targetedEntity.boundingBox.minY + (double)(this.targetedEntity.height / 2.0f) - (this.posY + (double)(this.height / 2.0f));
            double var15 = this.targetedEntity.posZ - this.posZ;
            this.renderYawOffset = this.rotationYaw = -((float)Math.atan2(var11, var15)) * 180.0f / (float)Math.PI;
            if (this.canEntityBeSeen(this.targetedEntity)) {
                if (this.attackCounter == 10) {
                    this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1003, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                }
                ++this.attackCounter;
            } else if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        } else {
            this.renderYawOffset = this.rotationYaw = -((float)Math.atan2(this.motionX, this.motionZ)) * 180.0f / (float)Math.PI;
            if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        if (!this.worldObj.isRemote && (var21 = this.dataWatcher.getWatchableObjectByte(17)) != (var12 = (byte)(this.attackCounter > 10 ? 1 : 0))) {
            this.dataWatcher.updateObject(17, (Object)var12);
        }
    }

    public void onUpdate() {
        super.onUpdate();
        byte var1 = this.dataWatcher.getWatchableObjectByte(16);
        this.ignoreFrustumCheck = this.riddenByEntity != null;
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.field_756_e = this.field_752_b;
        this.field_757_d = this.destPos;
        this.destPos = (float)((double)this.destPos + (double)(this.onGround ? -1 : 4) * 0.05);
        if (this.destPos < 0.01f) {
            this.destPos = 0.01f;
        }
        if (this.destPos > 1.0f) {
            this.destPos = 1.0f;
        }
        if (this.onGround) {
            this.destPos = 0.0f;
            this.jpress = false;
        }
        if (!this.onGround && this.field_755_h < 1.0f) {
            this.field_755_h = 1.0f;
        }
        this.field_755_h = (float)((double)this.field_755_h * 0.9);
        if (!this.onGround && this.motionY < 0.0) {
            this.motionY = this.riddenByEntity == null ? (this.motionY *= 0.6) : (this.motionY *= 0.6375);
        }
        this.field_752_b += this.field_755_h * 2.0f;
        if (this.wellFed && this.rand.nextInt(2000) == 0) {
            this.wellFed = false;
        }
        if (!this.saddled || this.riddenByEntity == null) {
            // empty if block
        }
    }

    protected void fall(float par1) {
        super.fall(par1);
        if (par1 > 5.0f && this.riddenByEntity instanceof EntityPlayer) {
            ((EntityPlayer)this.riddenByEntity).triggerAchievement((StatBase)AchievementList.flyPig);
        }
    }

    private boolean isCourseTraversable(double par1, double par3, double par5, double par7) {
        double var9 = (this.waypointX - this.posX) / par7;
        double var11 = (this.waypointY - this.posY) / par7;
        double var13 = (this.waypointZ - this.posZ) / par7;
        AxisAlignedBB var15 = this.boundingBox.copy();
        int var16 = 1;
        while ((double)var16 < par7) {
            var15.offset(var9, var11, var13);
            if (!this.worldObj.getCollidingBoundingBoxes((Entity)this, var15).isEmpty()) {
                return false;
            }
            ++var16;
        }
        return true;
    }

    protected String getLivingSound() {
        return "mob.pig.say";
    }

    protected String getHurtSound() {
        return "mob.pig.say";
    }

    protected String getDeathSound() {
        return "mob.pig.death";
    }

    protected void dropFewItems(boolean par1, int par2) {
        int var4;
        int var3 = this.rand.nextInt(2) + this.rand.nextInt(1 + par2);
        for (var4 = 0; var4 < var3; ++var4) {
            Legacy.dropItem(this, Legacy.itemId(Items.leather), 1);
        }
        var3 = this.rand.nextInt(3) + this.rand.nextInt(1 + par2);
        for (var4 = 0; var4 < var3; ++var4) {
            Legacy.dropItem(this, Legacy.itemId(Items.leather), 1);
        }
    }

    protected float getSoundVolume() {
        return 2.0f;
    }

    protected boolean canDespawn() {
        return false;
    }

    public boolean getCanSpawnHere() {
        return this.rand.nextInt(20) == 0 && super.getCanSpawnHere() && this.worldObj.difficultySetting.getDifficultyId() > 0;
    }

    public int getMaxSpawnedInChunk() {
        return 1;
    }

    private void func_82216_a(int par1, EntityLiving par2EntityLiving) {
        this.func_82209_a(par1, par2EntityLiving.posX, par2EntityLiving.posY + (double)par2EntityLiving.getEyeHeight() * 0.5, par2EntityLiving.posZ, par1 == 0 && this.rand.nextFloat() < 0.001f);
    }

    private void func_82209_a(int par1, double par2, double par4, double par6, boolean par8) {
        this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1014, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        double var9 = this.func_82214_u(par1);
        double var11 = this.func_82208_v(par1);
        double var13 = this.func_82213_w(par1);
        double var15 = par2 - var9;
        double var17 = par4 - var11;
        double var19 = par6 - var13;
        EntitySnowball var21 = new EntitySnowball(this.worldObj, var15, var17, var19);
        var21.posY = var11;
        var21.posX = var9;
        var21.posZ = var13;
        this.worldObj.spawnEntityInWorld((Entity)var21);
    }

    private double func_82213_w(int par1) {
        if (par1 <= 0) {
            return this.posZ;
        }
        float var2 = (this.renderYawOffset + (float)(180 * (par1 - 1))) / 180.0f * (float)Math.PI;
        float var3 = MathHelper.sin((float)var2);
        return this.posZ + (double)var3 * 1.3;
    }

    private double func_82214_u(int par1) {
        if (par1 <= 0) {
            return this.posX;
        }
        float var2 = (this.renderYawOffset + (float)(180 * (par1 - 1))) / 180.0f * (float)Math.PI;
        float var3 = MathHelper.cos((float)var2);
        return this.posX + (double)var3 * 1.3;
    }

    private double func_82208_v(int par1) {
        return par1 <= 0 ? this.posY + 3.0 : this.posY + 2.2;
    }

    public void attackEntityWithRangedAttack(EntityLiving par1EntityLiving) {
        this.func_82216_a(0, par1EntityLiving);
    }
}

