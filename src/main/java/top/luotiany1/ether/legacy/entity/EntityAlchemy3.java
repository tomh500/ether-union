package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityAlchemy4;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityAlchemy3
extends EntityAlchemy4 {
    public World world;
    public int field_92012_e = 3;

    public EntityAlchemy3(World world1) {
        super(world1);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityAlchemy3(World world1, EntityLiving entityliving, double d, double d1, double d2) {
        super(world1, entityliving, d, d1, d2);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityAlchemy3(World world1, double d, double d1, double d2, double d3, double d4, double d5) {
        super(world1, d, d1, d2, d3, d4, d5);
        this.setSize(0.6125f, 0.6125f);
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.extinguish();
    }

    protected void func_40071_a(MovingObjectPosition movingobjectposition) {
        if (!this.worldObj.isRemote) {
            if (movingobjectposition.entityHit != null) {
                // empty if block
            }
            this.worldObj.newExplosion(null, this.posX + 2.0, this.posY, this.posZ, 1.0f, false, this.field_70135_K);
            EntityAngelCreeper entitystonecreeper = new EntityAngelCreeper(this.worldObj);
            entitystonecreeper.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld((Entity)entitystonecreeper);
            this.setDead();
        }
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    protected void onImpact(MovingObjectPosition par1MovingObjectPosition) {
        if (!this.worldObj.isRemote && par1MovingObjectPosition.entityHit != null) {
            int var2;
            if (this.shootingEntity != null) {
                if (par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase)this.shootingEntity), 8.0f) && !par1MovingObjectPosition.entityHit.isEntityAlive()) {
                    this.shootingEntity.heal(5.0f);
                }
            } else {
                par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.magic, 5.0f);
            }
            if (par1MovingObjectPosition.entityHit instanceof EntityLiving) {
                var2 = 20;
                if (this.worldObj.difficultySetting.getDifficultyId() > 1) {
                    if (this.worldObj.difficultySetting.getDifficultyId() == 2) {
                        var2 = 10;
                    } else if (this.worldObj.difficultySetting.getDifficultyId() == 3) {
                        var2 = 40;
                    }
                }
                if (var2 > 0) {
                    ((EntityLiving)par1MovingObjectPosition.entityHit).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 300, 4));
                }
            }
            if (par1MovingObjectPosition.entityHit == null || !par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage((Entity)this, (Entity)this.shootingEntity), 6.0f)) {
                // empty if block
            }
            for (var2 = 0; var2 < 8; ++var2) {
                this.worldObj.spawnParticle("spell", this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0);
            }
            if (!this.worldObj.isRemote) {
                this.setDead();
            }
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource damagesource, float i) {
        return false;
    }

    @Override
    public int getPotionDamage() {
        return 0;
    }
}

