package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityEtherMissile
extends EntityFireball {
    public World world;
    public EntityLiving shootingEntity;

    public EntityEtherMissile(World world1) {
        super(world1);
        this.setSize(1.2125f, 1.2125f);
    }

    public EntityEtherMissile(World world1, EntityLiving entityliving, double d, double d1, double d2) {
        super(world1, (EntityLivingBase)entityliving, d, d1, d2);
        this.setSize(1.2125f, 1.2125f);
    }

    public EntityEtherMissile(World world1, double d, double d1, double d2, double d3, double d4, double d5) {
        super(world1, d, d1, d2, d3, d4, d5);
        this.setSize(1.2125f, 1.2125f);
    }

    public void onUpdate() {
        super.onUpdate();
        this.extinguish();
        this.worldObj.spawnParticle("largesmoke", this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0);
        this.motionX *= 0.9;
        this.motionZ *= 0.9;
        this.motionY *= 0.9;
    }

    protected void func_40071_a(MovingObjectPosition movingobjectposition) {
        AxisAlignedBB axisalignedbb = this.boundingBox.expand(4.0, 2.0, 4.0);
        List<Entity> list = this.worldObj.getEntitiesWithinAABB(EntityLiving.class, axisalignedbb);
        if (!this.worldObj.isRemote) {
            if (movingobjectposition.entityHit != null) {
                for (Entity entity : list) {
                    ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 180, 0));
                }
                if (movingobjectposition.entityHit.attackEntityFrom(DamageSource.causeFireballDamage((EntityFireball)this, (Entity)this.shootingEntity), 2.0f)) {
                    // empty if block
                }
            }
            this.setDead();
        }
    }

    public boolean canBeCollidedWith() {
        return false;
    }

    public boolean attackEntityFrom(DamageSource damagesource, float i) {
        return false;
    }

    protected void onImpact(MovingObjectPosition var1) {
    }
}

