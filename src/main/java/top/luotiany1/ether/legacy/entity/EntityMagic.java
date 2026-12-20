package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityMagic
extends EntityFireball {
    public EntityMagic(World par1World) {
        super(par1World);
        this.setSize(0.3125f, 0.3125f);
    }

    public EntityMagic(World par1World, EntityLiving par2EntityLiving, double par3, double par5, double par7) {
        super(par1World, (EntityLivingBase)par2EntityLiving, par3, par5, par7);
        this.setSize(0.3125f, 0.3125f);
    }

    protected float getMotionFactor() {
        return this.isInvulnerable() ? 0.73f : super.getMotionFactor();
    }

    @SideOnly(value=Side.CLIENT)
    public EntityMagic(World par1World, double par2, double par4, double par6, double par8, double par10, double par12) {
        super(par1World, par2, par4, par6, par8, par10, par12);
        this.setSize(0.3125f, 0.3125f);
    }

    public boolean isBurning() {
        return false;
    }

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
                    int var2 = 0;
                    if (this.worldObj.difficultySetting.getDifficultyId() > 1) {
                        if (this.worldObj.difficultySetting.getDifficultyId() == 2) {
                            var2 = 10;
                        } else if (this.worldObj.difficultySetting.getDifficultyId() == 3) {
                            var2 = 40;
                        }
                    }
                    if (var2 > 0) {
                        ((EntityLiving)par1MovingObjectPosition.entityHit).addPotionEffect(new PotionEffect(Potion.wither.id, 20 * var2, 1));
                    }
                }
            }
            this.worldObj.newExplosion((Entity)this, this.posX, this.posY, this.posZ, 1.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
            this.setDead();
        }
    }

    public boolean canBeCollidedWith() {
        return false;
    }

    public boolean attackEntityFrom(DamageSource par1DamageSource, float par2) {
        return false;
    }

    protected void entityInit() {
        this.dataWatcher.addObject(10, Byte.valueOf((byte)0));
    }

    public boolean isInvulnerable() {
        return this.dataWatcher.getWatchableObjectByte(10) == 1;
    }

    public void setInvulnerable(boolean par1) {
        this.dataWatcher.updateObject(10, (Object)((byte)(par1 ? 1 : 0)));
    }
}

