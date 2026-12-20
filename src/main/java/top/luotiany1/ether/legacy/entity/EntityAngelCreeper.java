package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAngelCreeper
extends EntityMob {
    private int lastActiveTime;
    private int timeSinceIgnited;
    private int fuseTime = 30;
    private int explosionRadius = 3;
    private int charge2;

    public EntityAngelCreeper(World world) {
        super(world);
    }

    public boolean getPowered() {
        return this.dataWatcher.getWatchableObjectByte(17) == 1;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.8f);
    }

    protected String getHurtSound() {
        return "mob.creeper";
    }

    protected String getDeathSound() {
        return "mob.creeperdeath";
    }

    protected boolean canDespawn() {
        return false;
    }

    public void onDeath(DamageSource par1DamageSource) {
        super.onDeath(par1DamageSource);
        if (par1DamageSource.getEntity() instanceof EntitySkeleton) {
            double d = this.rand.nextGaussian() * 0.02;
            double d1 = this.rand.nextGaussian() * 0.02;
            double d2 = this.rand.nextGaussian() * 0.02;
            this.worldObj.spawnParticle("explode", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width, this.posY + (double)(this.rand.nextFloat() * this.height), this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width, d, d1, d2);
        }
    }

    protected void fall(float f) {
    }

    public boolean isOnLadder() {
        return true;
    }

    protected boolean isAIEnabled() {
        return false;
    }

    protected void attackEntity(Entity entity, float f) {
        double d = this.rand.nextGaussian() * 0.02;
        double d1 = this.rand.nextGaussian() * 0.02;
        double d2 = this.rand.nextGaussian() * 0.02;
        double d3 = 10.0;
        super.attackEntity(entity, f);
        boolean stopLoop = false;
        if (f < 5.0f) {
            if (!stopLoop) {
                for (int i = 0; i < 5; ++i) {
                    this.worldObj.spawnParticle("largesmoke", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d * d3, this.posY + (double)(this.rand.nextFloat() * this.height) - d1 * d3, this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d2 * d3, d, d1, d2);
                }
                stopLoop = true;
            }
            if (this.onGround && this.rand.nextInt(17) == 0) {
                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.charge2 = 0;
                this.worldObj.spawnParticle("largesmoke", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d * d3, this.posY + (double)(this.rand.nextFloat() * this.height) - d1 * d3, this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d2 * d3, d, d1, d2);
            }
            if (this.onGround && this.rand.nextInt(17) == 0) {
                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
                this.charge2 = 0;
                this.worldObj.spawnParticle("largesmoke", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d * d3, this.posY + (double)(this.rand.nextFloat() * this.height) - d1 * d3, this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d2 * d3, d, d1, d2);
            }
        } else if (stopLoop) {
            for (int j = 0; j < 5; ++j) {
                this.worldObj.spawnParticle("explode", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d * d3, this.posY + (double)(this.rand.nextFloat() * this.height) - d1 * d3, this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0f) - (double)this.width - d2 * d3, d, d1, d2);
            }
            stopLoop = false;
        }
    }

    public void onLivingUpdate() {
        float f;
        if (this.worldObj.isDaytime() && !this.worldObj.isRemote && (f = this.getBrightness(1.0f)) > 0.5f && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double((double)this.posX), MathHelper.floor_double((double)this.posY), MathHelper.floor_double((double)this.posZ)) && this.rand.nextFloat() * 30.0f < (f - 0.4f) * 2.0f) {
            this.setFire(8);
        }
        super.onLivingUpdate();
    }

    protected void attackEntity(Entity entity, float f, boolean f1) {
        if (f < 2.0f) {
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.hasAttacked);
        }
        this.setDead();
    }
}

