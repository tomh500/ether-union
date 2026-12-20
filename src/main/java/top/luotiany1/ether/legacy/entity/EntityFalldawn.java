package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityFalldawn
extends EntityFireball {
    public World world;
    public int age;
    public EntityLiving shootingEntity;

    public EntityFalldawn(World world1) {
        super(world1);
        this.setSize(1.2125f, 1.2125f);
    }

    public EntityFalldawn(World world1, EntityLiving entityliving, double d, double d1, double d2) {
        super(world1, (EntityLivingBase)entityliving, d, d1, d2);
        this.setSize(1.2125f, 1.2125f);
    }

    public EntityFalldawn(World world1, double d, double d1, double d2, double d3, double d4, double d5) {
        super(world1, d, d1, d2, d3, d4, d5);
        this.setSize(1.2125f, 1.2125f);
    }

    public void onUpdate() {
        super.onUpdate();
        ++this.age;
        if (this.age >= 7) {
            this.setDead();
        }
        this.extinguish();
        if (this.age > 3) {
            this.worldObj.spawnParticle("explode", this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0);
        }
        this.motionX *= 1.9;
        this.motionZ *= 1.9;
        this.motionY *= 1.0;
    }

    protected void func_40071_a(MovingObjectPosition movingobjectposition) {
        AxisAlignedBB axisalignedbb = this.boundingBox.expand(4.0, 2.0, 4.0);
        List<Entity> list = this.worldObj.getEntitiesWithinAABB(EntityAnimal.class, axisalignedbb);
        List<Entity> list1 = this.worldObj.getEntitiesWithinAABB(EntityMob.class, axisalignedbb);
        List<Entity> list2 = this.worldObj.getEntitiesWithinAABB(EntityCreature.class, axisalignedbb);
        if (!this.worldObj.isRemote && movingobjectposition.entityHit != null) {
            for (Entity entity : list) {
                ((EntityAnimal)entity).motionY = 1.5;
            }
            for (Entity entity1 : list1) {
                ((EntityMob)entity1).motionY = 1.5;
            }
            for (Entity entity2 : list2) {
                ((EntityCreature)entity2).motionY = 1.5;
            }
            if (movingobjectposition.entityHit.attackEntityFrom(DamageSource.causeFireballDamage((EntityFireball)this, (Entity)this.shootingEntity), 1.0f)) {
                // empty if block
            }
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

