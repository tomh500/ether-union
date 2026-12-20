package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityDestroyer;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityGuardianAngel
extends EntityMob
implements IBossDisplayData {
    private int attack;
    public EntityPlayer entityplayer;
    private int stopLoop;
    private int timer;
    private int spawnNumber;

    public EntityGuardianAngel(World world) {
        super(world);
        this.experienceValue = 100;
        this.stopLoop = 0;
    }

    public int func_41010_ax() {
        return this.dataWatcher.getWatchableObjectInt(16);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(3000.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.8f);
    }

    protected boolean canDespawn() {
        return false;
    }

    public void onLivingUpdate() {
        super.onLivingUpdate();
    }

    public void onDeath(DamageSource damagesource) {
        super.onDeath(damagesource);
        int i = this.rand.nextInt(5);
        for (int j = 0; j < 20; ++j) {
            this.worldObj.spawnParticle("largesmoke", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, 0.0, 0.0, 0.0);
        }
        for (int k = 0; k < 10; ++k) {
            this.worldObj.spawnParticle("explode", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, 0.0, 0.0, 0.0);
        }
        for (int l = 0; l < 20; ++l) {
            this.worldObj.spawnParticle("smoke", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, 0.0, 0.0, 0.0);
        }
    }

    protected float getSoundVolume() {
        return 2.0f;
    }

    protected Entity findPlayerToAttack() {
        EntityPlayer entityplayer1 = this.worldObj.getClosestVulnerablePlayerToEntity((Entity)this, 100.0);
        return entityplayer1;
    }

    public void knockBack(Entity entity, float i, double d, double d1) {
    }

    protected boolean teleportTo(double d, double d1, double d2) {
        int k;
        int j;
        double d3 = this.posX;
        double d4 = this.posY;
        double d5 = this.posZ;
        this.posX = d;
        this.posY = d1;
        this.posZ = d2;
        boolean flag = false;
        int i = MathHelper.floor_double((double)this.posX);
        if (this.worldObj.blockExists(i, j = MathHelper.floor_double((double)this.posY), k = MathHelper.floor_double((double)this.posZ))) {
            boolean flag1 = false;
            while (!flag1 && j > 0) {
                int i1 = Legacy.getBlockId(this.worldObj, i, j - 1, k);
                if (i1 == 0 || !Legacy.block(i1).getMaterial().blocksMovement()) {
                    this.posY -= 1.0;
                    --j;
                    continue;
                }
                flag1 = true;
            }
            if (flag1) {
                this.setPosition(this.posX, this.posY, this.posZ);
                if (this.worldObj.getCollidingBoundingBoxes((Entity)this, this.boundingBox).size() == 0 && !this.worldObj.isAnyLiquid(this.boundingBox)) {
                    flag = true;
                }
            }
        }
        if (!flag) {
            this.setPosition(d3, d4, d5);
            return false;
        }
        int l = 128;
        for (int j1 = 0; j1 < l; ++j1) {
            double d6 = (double)j1 / ((double)l - 1.0);
            float f = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float f1 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            float f2 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            double d7 = d3 + (this.posX - d3) * d6 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            double d8 = d4 + (this.posY - d4) * d6 + this.rand.nextDouble() * (double)this.height;
            double d9 = d5 + (this.posZ - d5) * d6 + (this.rand.nextDouble() - 0.5) * (double)this.width * 2.0;
            this.worldObj.spawnParticle("largesmoke", d7, d8, d9, (double)f, (double)f1, (double)f2);
            this.worldObj.spawnParticle("largesmoke", d7, d8, d9, (double)f, (double)f1, (double)f2);
        }
        return true;
    }

    protected boolean teleportRandomly() {
        double d = this.posX + (this.rand.nextDouble() - 0.5) * 20.0;
        double d1 = this.posY + (double)(this.rand.nextInt(64) - 32);
        double d2 = this.posZ + (this.rand.nextDouble() - 0.5) * 20.0;
        return this.teleportTo(d, d1, d2);
    }

    public boolean attackEntityAsMob(Entity entity, float f) {
        if (super.attackEntityAsMob(entity)) {
            if (entity instanceof EntityLiving) {
                if (!(f > 16.0f) || !(f < 38.0f) || this.attack != 2) {
                    // empty if block
                }
                if (!(f > 16.0f) || !(f < 38.0f) || this.attack != 2) {
                    // empty if block
                }
            }
            return true;
        }
        return false;
    }

    public boolean attackEntityFrom(DamageSource damagesource, float i) {
        if (this.rand.nextInt(5) == 0) {
            this.teleportRandomly();
        }
        if (this.attack == 2) {
            return false;
        }
        return super.attackEntityFrom(damagesource, (float)i);
    }

    protected void attackEntity(Entity entity, float f) {
        double d = entity.posX - this.posX;
        double d1 = entity.posZ - this.posZ;
        double d2 = entity.boundingBox.minY + (double)(entity.height / 2.0f) - (this.posY + (double)(this.height / 2.0f));
        float f1 = MathHelper.sqrt_double((double)(d * d + d1 * d1));
        super.attackEntity(entity, f);
        if (f > 16.0f && f < 38.0f && this.attack != 2) {
            this.motionX = d / (double)f1 * 0.5 * 0.700000011920929 + this.motionX * (double)0.2f;
            this.motionZ = d1 / (double)f1 * 0.5 * 0.700000011920929 + this.motionZ * (double)0.2f;
        }
        if (f < 16.0f && this.rand.nextInt(28) == 0 && this.attack != 2) {
            if (this.rand.nextInt(3) == 0) {
                this.teleportRandomly();
                if (this.rand.nextInt(3) == 0) {
                    EntityDestroyer EntityDestroyer2 = new EntityDestroyer(this.worldObj);
                    EntityDestroyer2.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer2);
                } else {
                    EntityDestroyer EntityDestroyer3 = new EntityDestroyer(this.worldObj);
                    EntityDestroyer3.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer3);
                }
            } else {
                this.teleportRandomly();
            }
        }
        if (f < 16.0f && this.rand.nextInt(125) == 0 && this.attack != 2) {
            EntityDestroyer EntityDestroyer1 = new EntityDestroyer(this.worldObj);
            EntityDestroyer1.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer1);
            this.motionX = d / (double)f1 * 0.5 * 5.800000011920929 + this.motionX * (double)0.2f;
            this.motionZ = d1 / (double)f1 * 0.5 * 5.800000011920929 + this.motionZ * (double)0.2f;
        }
        if (this.stopLoop == 0) {
            EntityDestroyer EntityDestroyer2 = new EntityDestroyer(this.worldObj);
            EntityDestroyer2.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer2);
            this.stopLoop = 1;
            this.attack = 2;
        }
        if (this.attack == 2 && this.timer == 30 && this.spawnNumber <= 10) {
            int i = this.rand.nextInt(10) - this.rand.nextInt(10);
            int j = this.rand.nextInt(10) - this.rand.nextInt(10);
            if (i <= 4 && i >= -4) {
                i = this.rand.nextInt(2) == 0 ? 5 : -5;
            }
            if (j <= 4 && j >= -4) {
                j = this.rand.nextInt(2) == 0 ? 5 : -5;
            }
            EntityDestroyer EntityDestroyer32 = new EntityDestroyer(this.worldObj);
            EntityDestroyer32.setLocationAndAngles(entity.posX + (double)i, entity.posY + 0.2, entity.posZ + (double)j, this.rand.nextFloat() * 360.0f, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer32);
            ++this.spawnNumber;
            this.timer = 0;
        }
        if (this.attack == 2) {
            ++this.timer;
        }
        if (this.attack == 2 && this.timer > 57) {
            this.attack = 0;
            this.timer = 0;
        }
        if (this.attack != 2) {
            // empty if block
        }
        if (this.stopLoop == 1 && this.attack != 2) {
            EntityDestroyer EntityDestroyer3 = new EntityDestroyer(this.worldObj);
            EntityDestroyer3.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer3);
            EntityDestroyer EntityDestroyer31 = new EntityDestroyer(this.worldObj);
            EntityDestroyer31.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer31);
            this.stopLoop = 2;
        }
        if (f < 16.0f && this.rand.nextInt(100) == 0 && this.attack != 2) {
            this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            float f2 = MathHelper.sqrt_float((float)f) * 0.5f;
            EntityLargeFireball EntityLargeFireball2 = new EntityLargeFireball(this.worldObj, (EntityLivingBase)this, d + this.rand.nextGaussian() * (double)f2, d2, d1 + this.rand.nextGaussian() * (double)f2);
            EntityLargeFireball2.posY = this.posY + (double)(this.height / 2.0f) + 0.5;
            this.worldObj.spawnEntityInWorld((Entity)EntityLargeFireball2);
        }
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEFINED;
    }
}

