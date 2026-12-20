package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.entity.EntityEtherAnimal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityCowOfHeaven
extends EntityEtherAnimal {
    public boolean getSaddled = false;
    public float wingFold;
    public float wingAngle;
    private float aimingForFold;
    public int jumps;
    public int jrem;
    private boolean jpress;
    private int ticks;
    private boolean leap;

    public EntityCowOfHeaven(World world) {
        super(world);
        this.setSize(0.9f, 1.3f);
        this.jrem = 0;
        this.ticks = 0;
        this.stepHeight = 1.0f;
        this.ignoreFrustumCheck = true;
    }

    public void writeEntityToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeEntityToNBT(par1NBTTagCompound);
        par1NBTTagCompound.setBoolean("Saddle", this.getSaddled());
    }

    public void readEntityFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readEntityFromNBT(par1NBTTagCompound);
        this.setSaddled(par1NBTTagCompound.getBoolean("Saddle"));
    }

    public void onLivingUpdate() {
        super.onLivingUpdate();
    }

    @Override
    protected void entityInit() {
        this.dataWatcher.addObject(16, Byte.valueOf((byte)0));
        super.entityInit();
    }

    public void updateRidden() {
        if (this.ridingEntity.isDead) {
            this.ridingEntity = null;
            return;
        }
        this.motionX = 0.0;
        this.motionZ = 0.0;
        this.motionY = 0.0;
        this.onUpdate();
        if (this.ridingEntity == null) {
            return;
        }
        this.ridingEntity.updateRiderPosition();
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
    }

    public double getMountedYOffset() {
        return (double)this.height * 0.0 + 1.5;
    }

    public boolean interact(EntityPlayer entityplayer) {
        if (this.getSaddled() && !this.worldObj.isRemote && this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer && this.riddenByEntity != entityplayer) {
            entityplayer.mountEntity((Entity)this);
            return true;
        }
        if (!this.worldObj.isRemote) {
            entityplayer.mountEntity((Entity)this);
        }
        return true;
    }

    public void moveEntity(double d, double d1, double d2) {
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer) {
            this.prevRotationYaw = this.rotationYaw = this.riddenByEntity.rotationYaw;
            this.rotationPitch = 0.0f;
            this.prevRotationPitch = 0.0f;
            if (this.leap) {
                this.motionX += this.riddenByEntity.motionX * 0.0;
                this.motionZ += this.riddenByEntity.motionZ * 0.0;
                this.motionY += 0.0;
                this.leap = false;
            } else {
                this.motionX += this.riddenByEntity.motionX * 3.0;
                this.motionZ += this.riddenByEntity.motionZ * 3.0;
                EntityPlayer entityplayer = (EntityPlayer)this.riddenByEntity;
            }
            super.moveEntity(this.motionX, this.motionY, this.motionZ);
        } else {
            super.moveEntity(d, d1, d2);
        }
    }

    public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer) {
        if (par3EntityPlayer.capabilities.isCreativeMode) {
            return par1ItemStack;
        }
        if (par3EntityPlayer.ridingEntity != null) {
            return par1ItemStack;
        }
        --par1ItemStack.stackSize;
        par2World.playSoundAtEntity((Entity)par3EntityPlayer, "random.bow", 0.5f, 0.4f / (this.rand.nextFloat() * 0.4f + 0.8f));
        if (!par2World.isRemote) {
            par2World.spawnEntityInWorld((Entity)new EntityEnderPearl(par2World, (EntityLivingBase)par3EntityPlayer));
        }
        return par1ItemStack;
    }

    protected void updateAITasks() {
        super.updateAITasks();
    }

    protected String getLivingSound() {
        return "mob.cow.say";
    }

    protected String getHurtSound() {
        return "mob.cow.hurt";
    }

    protected String getDeathSound() {
        return "mob.cow.hurt";
    }

    protected int legacyDropItemId() {
        return Legacy.itemId(Items.beef);
    }

    protected float getSoundVolume() {
        return 0.8f;
    }

    public boolean getSaddled() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setSaddled(boolean par1) {
        if (par1) {
            this.dataWatcher.updateObject(16, Byte.valueOf((byte)1));
        } else {
            this.dataWatcher.updateObject(16, Byte.valueOf((byte)0));
        }
    }

    public EntityAgeable createChild(EntityAgeable var1) {
        return null;
    }
    @Override protected net.minecraft.item.Item getDropItem() {
        return net.minecraft.item.Item.getItemById(legacyDropItemId());
    }
}
