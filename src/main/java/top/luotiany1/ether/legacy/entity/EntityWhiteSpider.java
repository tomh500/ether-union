package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import top.luotiany1.ether.compat.SpiderData;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityWhiteSpider
extends EntityMob {
    public EntityWhiteSpider(World par1World) {
        super(par1World);
        this.setSize(1.4f, 0.9f);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (Object)Byte.valueOf((byte)0));
    }

    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            this.setBesideClimbableBlock(this.isCollidedHorizontally);
        }
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(16.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.8f);
    }

    protected Entity findPlayerToAttack() {
        float f = this.getBrightness(1.0f);
        if (f < 0.5f) {
            double d0 = 16.0;
            return this.worldObj.getClosestVulnerablePlayerToEntity((Entity)this, d0);
        }
        return null;
    }

    protected String getLivingSound() {
        return "mob.spider.say";
    }

    protected String getHurtSound() {
        return "mob.spider.say";
    }

    protected String getDeathSound() {
        return "mob.spider.death";
    }

    protected void playStepSound(int par1, int par2, int par3, int par4) {
        this.playSound("mob.spider.step", 0.15f, 1.0f);
    }

    protected void attackEntity(Entity par1Entity, float par2) {
        float f1 = this.getBrightness(1.0f);
        if (f1 > 0.5f && this.rand.nextInt(100) == 0) {
            this.entityToAttack = null;
        } else if (par2 > 2.0f && par2 < 6.0f && this.rand.nextInt(10) == 0) {
            if (this.onGround) {
                double d0 = par1Entity.posX - this.posX;
                double d1 = par1Entity.posZ - this.posZ;
                float f2 = MathHelper.sqrt_double((double)(d0 * d0 + d1 * d1));
                this.motionX = d0 / (double)f2 * 0.5 * (double)0.8f + this.motionX * (double)0.2f;
                this.motionZ = d1 / (double)f2 * 0.5 * (double)0.8f + this.motionZ * (double)0.2f;
                this.motionY = 0.4f;
            }
        } else {
            super.attackEntity(par1Entity, par2);
        }
    }

    protected int legacyDropItemId() {
        return Legacy.itemId(Items.string);
    }

    protected void dropFewItems(boolean par1, int par2) {
        super.dropFewItems(par1, par2);
        if (par1 && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + par2) > 0)) {
            Legacy.dropItem(this, Legacy.itemId(Items.spider_eye), 1);
        }
    }

    public boolean isOnLadder() {
        return this.isBesideClimbableBlock();
    }

    public void setInWeb() {
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.ARTHROPOD;
    }

    public boolean isPotionApplicable(PotionEffect par1PotionEffect) {
        return par1PotionEffect.getPotionID() == Potion.poison.id ? false : super.isPotionApplicable(par1PotionEffect);
    }

    public boolean isBesideClimbableBlock() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setBesideClimbableBlock(boolean par1) {
        byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        b0 = par1 ? (byte)(b0 | 1) : (byte)(b0 & 0xFFFFFFFE);
        this.dataWatcher.updateObject(16, (Object)b0);
    }

    public IEntityLivingData onSpawnWithEgg(IEntityLivingData par1EntityLivingData) {
        int i;
        IEntityLivingData par1EntityLivingData1 = super.onSpawnWithEgg(par1EntityLivingData);
        if (this.worldObj.rand.nextInt(100) == 0) {
            EntitySkeleton entityskeleton = new EntitySkeleton(this.worldObj);
            entityskeleton.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            entityskeleton.onSpawnWithEgg((IEntityLivingData)null);
            this.worldObj.spawnEntityInWorld((Entity)entityskeleton);
            entityskeleton.mountEntity((Entity)this);
        }
        if (par1EntityLivingData1 == null) {
            par1EntityLivingData1 = new SpiderData();
            if (this.worldObj.difficultySetting.getDifficultyId() > 2 && this.worldObj.rand.nextFloat() < 0.1f * this.worldObj.func_147473_B((int)this.posX, (int)this.posY, (int)this.posZ)) {
                ((SpiderData)par1EntityLivingData1).func_111104_a(this.worldObj.rand);
            }
        }
        if (par1EntityLivingData1 instanceof SpiderData && (i = ((SpiderData)par1EntityLivingData1).field_111105_a) > 0 && Potion.potionTypes[i] != null) {
            this.addPotionEffect(new PotionEffect(i, Integer.MAX_VALUE));
        }
        return par1EntityLivingData1;
    }

    public void knockBack(Entity entity, float i, double d, double d1) {
        this.isAirBorne = true;
        float f = MathHelper.sqrt_double((double)(d * d + d1 * d1));
        float f1 = 0.1f;
        this.motionX /= 6.0;
        this.motionZ /= 6.0;
        this.motionX -= d / (double)f * (double)f1;
        this.motionZ -= d1 / (double)f * (double)f1;
    }
    @Override protected net.minecraft.item.Item getDropItem() {
        return net.minecraft.item.Item.getItemById(legacyDropItemId());
    }
}
