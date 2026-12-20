package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityIceWave;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityIceRain
extends EntityThrowable {
    int tod;

    public EntityIceRain(World var1) {
        super(var1);
        this.tod = 0;
        this.motionY = 0.0;
    }

    public EntityIceRain(World var1, EntityLiving var2) {
        super(var1, (EntityLivingBase)var2);
    }

    public EntityIceRain(World var1, double var2, double var4, double var6) {
        super(var1, var2, var4, var6);
    }

    public void onUpdate() {
        super.onUpdate();
        this.motionY = 0.0;
        this.motionX = 0.0;
        this.motionZ = 0.0;
        ++this.tod;
        EntityIceWave var1 = new EntityIceWave(this.worldObj);
        var1.setLocationAndAngles(this.posX + (double)this.rand.nextInt(50) - 25.0 + (double)this.rand.nextInt(5) - 2.0, this.posY + 40.0 + (double)this.rand.nextInt(5) - 2.0, this.posZ + (double)this.rand.nextInt(50) - 25.0 + (double)this.rand.nextInt(5) - 2.0, this.rotationYaw, 0.0f);
        this.worldObj.spawnEntityInWorld((Entity)var1);
        if (this.tod >= 200) {
            this.setDead();
        }
    }

    protected void onImpact(MovingObjectPosition var1) {
        if (var1.entityHit != null) {
            if (!var1.entityHit.attackEntityFrom(DamageSource.causeThrownDamage((Entity)this, (Entity)this.getThrower()), 4.0f)) {
                // empty if block
            }
            var1.entityHit.setFire(4);
        }
        if (!this.worldObj.isRemote) {
            this.setDead();
        }
    }
}

