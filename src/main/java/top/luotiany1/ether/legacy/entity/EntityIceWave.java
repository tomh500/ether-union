package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import top.luotiany1.ether.legacy.entity.EntityIcedWave;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityIceWave
extends EntityIcedWave {
    public World world;
    public int field_92012_e = 10;

    public EntityIceWave(World world1) {
        super(world1);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityIceWave(World world1, EntityLiving entityliving, double d, double d1, double d2) {
        super(world1, entityliving, d, d1, d2);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityIceWave(World world1, double d, double d1, double d2, double d3, double d4, double d5) {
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

    public boolean attackEntityFrom(DamageSource damagesource, int i, World par3World) {
        return false;
    }

    @Override
    protected void onImpact(MovingObjectPosition par1MovingObjectPosition) {
        if (!this.worldObj.isRemote) {
            if (par1MovingObjectPosition.entityHit != null) {
                if (this.shootingEntity != null) {
                    if (par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase)this.shootingEntity), 8.0f) && !par1MovingObjectPosition.entityHit.isEntityAlive()) {
                        this.shootingEntity.heal(5.0f);
                    }
                } else {
                    par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.magic, 5.0f);
                }
                if (par1MovingObjectPosition.entityHit instanceof EntityLiving) {
                    int var2 = 20;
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
            }
            this.worldObj.newExplosion((Entity)this, this.posX, this.posY, this.posZ, 1.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
            this.setDead();
        }
    }

    public int getPotionDamage() {
        return 0;
    }
}

