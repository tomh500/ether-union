package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityAlchemy8;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityAlchemy7
extends EntityAlchemy8 {
    public World world;
    public int field_92012_e = 3;

    public EntityAlchemy7(World world1) {
        super(world1);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityAlchemy7(World world1, EntityLiving entityliving, double d, double d1, double d2) {
        super(world1, entityliving, d, d1, d2);
        this.setSize(0.6125f, 0.6125f);
    }

    public EntityAlchemy7(World world1, double d, double d1, double d2, double d3, double d4, double d5) {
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
        if (!this.worldObj.isRemote) {
            if (par1MovingObjectPosition.entityHit != null) {
                if (!par1MovingObjectPosition.entityHit.isImmuneToFire() && par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage((Entity)this, (Entity)this.shootingEntity), 5.0f)) {
                    par1MovingObjectPosition.entityHit.setFire(5);
                }
            } else {
                int var2 = par1MovingObjectPosition.blockX;
                int var3 = par1MovingObjectPosition.blockY;
                int var4 = par1MovingObjectPosition.blockZ;
                switch (par1MovingObjectPosition.sideHit) {
                    case 0: {
                        --var3;
                        break;
                    }
                    case 1: {
                        ++var3;
                        break;
                    }
                    case 2: {
                        --var4;
                        break;
                    }
                    case 3: {
                        ++var4;
                        break;
                    }
                    case 4: {
                        --var2;
                        break;
                    }
                    case 5: {
                        ++var2;
                    }
                }
                if (this.worldObj.isAirBlock(var2, var3, var4)) {
                    Legacy.setBlock(this.worldObj, var2, var3, var4, Legacy.id(Blocks.fire));
                }
            }
            this.setDead();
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

