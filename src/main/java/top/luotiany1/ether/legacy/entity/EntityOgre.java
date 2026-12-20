package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityOgre
extends EntityMob {
    private int timer;
    private boolean charge;
    private EntityPlayer entityplayer;
    private World world;

    public EntityOgre(World world1) {
        super(world1);
        this.experienceValue = 15;
        this.yOffset *= 2.0f;
        this.setSize(this.width * 1.6f, this.height * 2.0f);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(5.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.8f);
    }

    public int getMaxSpawnedInChunk() {
        return 1;
    }

    protected boolean isAIEnabled() {
        return false;
    }

    public void knockBack(Entity entity, float i, double d, double d1) {
    }

    public void onDeath(DamageSource damagesource) {
        Random random = new Random();
        super.onDeath(damagesource);
    }

    protected void attackEntity(Entity entity, float f) {
        boolean charge;
        double d = entity.posX - this.posX;
        double d1 = entity.posZ - this.posZ;
        double d2 = entity.boundingBox.minY + (double)(entity.height / 2.0f) - (this.posY + (double)(this.height / 2.0f));
        super.attackEntity(entity, f);
        if (this.onGround && this.rand.nextInt(17) == 0) {
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.dead);
            this.worldObj.createExplosion((Entity)this, this.posX + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), this.posY, this.posZ + (double)this.rand.nextInt(10) - (double)this.rand.nextInt(10), 1.0f, this.dead);
        }
        if (this.onGround && this.rand.nextInt(17) == 0) {
            if (entity.onGround) {
                entity.motionY += (3.333333 - (double)(f / 3.0f)) / 1.5;
            }
            charge = false;
            for (int i = 0; i < 35; ++i) {
                this.worldObj.spawnParticle("explode", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, 0.0, 0.0, 0.0);
            }
        }
        if (this.onGround && this.rand.nextInt(17) == 0) {
            if (entity.onGround) {
                entity.motionY += (3.333333 - (double)(f / 3.0f)) / 1.5;
            }
            charge = false;
            for (int j = 0; j < 35; ++j) {
                this.worldObj.spawnParticle("explode", this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width, 0.0, 0.0, 0.0);
            }
        }
    }

    public boolean attackEntityAsMob(Entity entity) {
        Random random = new Random();
        if (super.attackEntityAsMob(entity)) {
            if (entity instanceof EntityLiving) {
                ((EntityLiving)entity).motionY += 0.35;
                ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.blindness.id, 20, 0));
            }
            return true;
        }
        return false;
    }

    protected String getLivingSound() {
        return "mob.skeleton";
    }

    protected String getHurtSound() {
        return "mob.skeletonhurt";
    }

    protected String getDeathSound() {
        return "mob.skeletondeath";
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    protected void dropRareDrop(int i) {
        switch (this.rand.nextInt(4)) {
            case 0: {
                Legacy.dropItem(this, Legacy.itemId(Items.iron_sword), 1);
                break;
            }
            case 1: {
                Legacy.dropItem(this, Legacy.itemId(Items.iron_helmet), 1);
                break;
            }
            case 2: {
                Legacy.dropItem(this, Legacy.itemId(Items.iron_ingot), 1);
                break;
            }
            case 3: {
                Legacy.dropItem(this, Legacy.itemId(Items.iron_shovel), 1);
            }
        }
    }
}

