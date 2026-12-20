package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityDestroyer;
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

public class EntityAtlas
extends EntityMob
implements IBossDisplayData {
    private int attack;
    public EntityPlayer entityplayer;
    private int stopLoop;
    private int timer;
    private int spawnNumber;

    public EntityAtlas(World world) {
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

    public void knockBack(Entity entity, float i, double d, double d1) {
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
            // empty if block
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
        if (f < 16.0f && this.rand.nextInt(28) == 0 && this.attack != 2 && this.rand.nextInt(3) == 0) {
            if (this.rand.nextInt(3) == 0) {
                EntityDestroyer EntityDestroyer2 = new EntityDestroyer(this.worldObj);
                EntityDestroyer2.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer2);
            } else {
                EntityDestroyer EntityDestroyer3 = new EntityDestroyer(this.worldObj);
                EntityDestroyer3.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                this.worldObj.spawnEntityInWorld((Entity)EntityDestroyer3);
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

