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
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityCustomEnderPearl
extends EntityThrowable {
    public EntityCustomEnderPearl(World par1World) {
        super(par1World);
    }

    public EntityCustomEnderPearl(World par1World, EntityLivingBase par2EntityLiving) {
        super(par1World, (EntityLivingBase)par2EntityLiving);
    }

    @SideOnly(value=Side.CLIENT)
    public EntityCustomEnderPearl(World par1World, double par2, double par4, double par6) {
        super(par1World, par2, par4, par6);
    }

    protected void onImpact(MovingObjectPosition par1MovingObjectPosition) {
        if (par1MovingObjectPosition.entityHit != null) {
            par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage((Entity)this, (Entity)this.getThrower()), 0.0f);
        }
        for (int var2 = 0; var2 < 32; ++var2) {
            this.worldObj.spawnParticle("smoke", this.posX, this.posY + this.rand.nextDouble() * 2.0, this.posZ, this.rand.nextGaussian(), 0.0, this.rand.nextGaussian());
        }
        if (!this.worldObj.isRemote) {
            if (this.getThrower() != null && this.getThrower() instanceof EntityPlayerMP) {
                EntityPlayerMP var3 = (EntityPlayerMP)this.getThrower();
                if (var3.playerNetServerHandler.netManager.isChannelOpen() && var3.worldObj == this.worldObj) {
                    this.getThrower().setPositionAndUpdate(this.posX, this.posY, this.posZ);
                    this.getThrower().fallDistance = 0.0f;
                    this.getThrower().attackEntityFrom(DamageSource.fall, 0.0f);
                }
            }
            this.setDead();
        }
    }
}

