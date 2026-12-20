package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.IEtherBoss;
import top.luotiany1.ether.legacy.entity.EntityDungeonMob;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityValkyrieCopy
extends EntityDungeonMob
implements IEtherBoss {
    public boolean isSwinging;
    public boolean boss;
    public boolean duel;
    public boolean hasDungeon;
    public int teleTimer;
    public int angerLevel;
    public int timeLeft;
    public int chatTime;
    public int dungeonX;
    public int dungeonY;
    public int dungeonZ;
    public int dungeonEntranceZ;
    public double safeX;
    public double safeY;
    public double safeZ;
    public float sinage;
    public double lastMotionY;
    public String bossName;

    public EntityValkyrieCopy(World world) {
        super(world);
        this.setSize(0.8f, 1.6f);
        this.teleTimer = this.rand.nextInt(250);
        this.timeLeft = 1200;
        this.attackStrength = 1;
        this.safeX = this.posX;
        this.safeY = this.posY;
        this.safeZ = this.posZ;
        this.tasks.addTask(11, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.tasks.addTask(14, (EntityAIBase)new EntityAIAttackOnCollide((EntityCreature)this, (double)0.36f, false));
        this.tasks.addTask(12, (EntityAIBase)new EntityAIWander((EntityCreature)this, (double)0.2f));
        this.tasks.addTask(13, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(15, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.targetTasks.addTask(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false));
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
    }

    @Override
    protected Entity findPlayerToAttack() {
        EntityPlayer entityplayer1 = this.worldObj.getClosestVulnerablePlayerToEntity((Entity)this, 100.0);
        return entityplayer1;
    }

    public EntityValkyrieCopy(World world, double d, double d1, double d2, boolean flag) {
        super(world);
        this.setSize(0.8f, 1.6f);
        if (flag) {
            this.boss = true;
        }
        this.teleTimer = this.rand.nextInt(250);
        this.timeLeft = 1200;
        this.attackStrength = 7;
        this.safeX = this.posX = d;
        this.safeY = this.posY = d1;
        this.safeZ = this.posZ = d2;
        this.hasDungeon = false;
    }

    public void fall(float f) {
    }

    @Override
    public Entity GetEntity() {
        return this;
    }

    public void onUpdate() {
        this.lastMotionY = this.motionY;
        super.onUpdate();
        if (!this.onGround && this.entityToAttack != null && this.lastMotionY >= 0.0 && this.motionY < 0.0 && this.getDistanceToEntity(this.entityToAttack) <= 16.0f && this.canEntityBeSeen(this.entityToAttack)) {
            double d = this.entityToAttack.posX - this.posX;
            double d1 = this.entityToAttack.posZ - this.posZ;
            double d2 = Math.atan2(d, d1);
            this.motionX = Math.sin(d2) * 0.25;
            this.motionZ = Math.cos(d2) * 0.25;
        }
        if (!this.onGround && !this.isOnLadder() && Math.abs(this.motionY - this.lastMotionY) > 0.07 && Math.abs(this.motionY - this.lastMotionY) < 0.09) {
            this.motionY += (double)0.055f;
            if (this.motionY < (double)-0.275f) {
                this.motionY = -0.275f;
            }
        }
        if (this.worldObj.difficultySetting.getDifficultyId() <= 0 && (this.entityToAttack != null || this.angerLevel > 0)) {
            this.angerLevel = 0;
            this.entityToAttack = null;
        }
        if (this.isSwinging) {
            this.prevSwingProgress += 0.15f;
            this.swingProgress += 0.15f;
            if (this.prevSwingProgress > 1.0f || this.swingProgress > 1.0f) {
                this.isSwinging = false;
                this.prevSwingProgress = 0.0f;
                this.swingProgress = 0.0f;
            }
        }
        this.sinage = !this.onGround ? (this.sinage += 0.75f) : (this.sinage += 0.15f);
        if (this.sinage > 6.283186f) {
            this.sinage -= 6.283186f;
        }
        if (!this.otherDimension()) {
            --this.timeLeft;
            if (this.timeLeft <= 0) {
                this.isDead = true;
                this.spawnExplosionParticle();
            }
        }
    }

    public boolean otherDimension() {
        return true;
    }

    public void teleport(double d, double d1, double d2, int i) {
        int j = this.rand.nextInt(i + 1);
        int k = this.rand.nextInt(i / 2);
        int l = i - j;
        int i1 = (int)Math.floor((d += (double)(j *= this.rand.nextInt(2) * 2 - 1)) - 0.5);
        int j1 = (int)Math.floor((d1 += (double)(k *= this.rand.nextInt(2) * 2 - 1)) - 0.5);
        int k1 = (int)Math.floor((d2 += (double)(l *= this.rand.nextInt(2) * 2 - 1)) - 0.5);
        boolean flag = false;
        for (int l1 = 0; l1 < 32 && !flag; ++l1) {
            int i2 = i1 + (this.rand.nextInt(i / 2) - this.rand.nextInt(i / 2));
            int j2 = j1 + (this.rand.nextInt(i / 2) - this.rand.nextInt(i / 2));
            int k2 = k1 + (this.rand.nextInt(i / 2) - this.rand.nextInt(i / 2));
            if (j2 > 124 || j2 < 5 || !this.isAirySpace(i2, j2, k2) || !this.isAirySpace(i2, j2 + 1, k2) || this.isAirySpace(i2, j2 - 1, k2) || this.hasDungeon && (i2 <= this.dungeonX || i2 >= this.dungeonX + 20 || j2 <= this.dungeonY || j2 >= this.dungeonY + 12 || k2 <= this.dungeonZ || k2 >= this.dungeonZ + 20)) continue;
            i1 = i2;
            j1 = j2;
            k1 = k2;
            flag = true;
        }
        if (!flag) {
            this.teleFail();
        } else {
            this.spawnExplosionParticle();
            this.setPosition((double)i1 + 0.5, (double)j1 + 0.5, (double)k1 + 0.5);
            this.motionX = 0.0;
            this.motionY = 0.0;
            this.motionZ = 0.0;
            this.moveForward = 0.0f;
            this.moveStrafing = 0.0f;
            this.isJumping = false;
            this.rotationPitch = 0.0f;
            this.rotationYaw = 0.0f;
            this.setPathToEntity(null);
            this.renderYawOffset = this.rand.nextFloat() * 360.0f;
            this.spawnExplosionParticle();
            this.teleTimer = this.rand.nextInt(40);
        }
    }

    public boolean isAirySpace(int i, int j, int k) {
        int l = Legacy.getBlockId(this.worldObj, i, j, k);
        return l == 0 || Legacy.block(l).getCollisionBoundingBoxFromPool(this.worldObj, i, j, k) == null;
    }

    public boolean canDespawn() {
        return false;
    }

    protected void dropFewItems(boolean flag, int i) {
        if (this.boss) {
            this.entityDropItem(Legacy.stack(mod_olympian.Sapphire, 1, 1), 0.0f);
            Legacy.dropItem(this, Legacy.itemId(Items.golden_sword), 1);
        } else {
            Legacy.dropItem(this, Legacy.itemId(Items.diamond), 1);
        }
    }

    public void updateEntityActionState() {
        super.updateEntityActionState();
        ++this.teleTimer;
        if (this.teleTimer >= 450) {
            if (this.entityToAttack != null) {
                if (this.boss && this.onGround && this.rand.nextInt(2) == 0 && this.entityToAttack != null && this.entityToAttack instanceof EntityLiving) {
                    this.makeHomeShot(1, (EntityLiving)this.entityToAttack);
                    this.teleTimer = -100;
                } else {
                    this.teleport(this.entityToAttack.posX, this.entityToAttack.posY, this.entityToAttack.posZ, 7);
                }
            } else if (!this.onGround || this.boss) {
                this.teleport(this.safeX, this.safeY, this.safeZ, 6);
            } else {
                this.teleport(this.posX, this.posY, this.posZ, 12 + this.rand.nextInt(12));
            }
        } else if (this.teleTimer < 446 && (this.posY <= 0.0 || this.posY <= this.safeY - 16.0)) {
            this.teleTimer = 446;
        } else if (this.teleTimer % 5 == 0 && this.entityToAttack != null && !this.canEntityBeSeen(this.entityToAttack)) {
            this.teleTimer += 100;
        }
        if (this.onGround && this.teleTimer % 10 == 0 && !this.boss) {
            this.safeX = this.posX;
            this.safeY = this.posY;
            this.safeZ = this.posZ;
        }
        if (this.entityToAttack != null && this.entityToAttack.isDead) {
            this.angerLevel = 0;
        }
        if (this.chatTime > 0) {
            --this.chatTime;
        }
    }

    private void makeHomeShot(int i, EntityLiving entityToAttack) {
    }

    public void swingArm() {
        if (!this.isSwinging) {
            this.isSwinging = true;
            this.prevSwingProgress = 0.0f;
            this.swingProgress = 0.0f;
        }
    }

    public void teleFail() {
        this.teleTimer -= this.rand.nextInt(40) + 40;
        if (this.posY <= 0.0) {
            this.teleTimer = 446;
        }
    }

    @Override
    public boolean getCanSpawnHere() {
        int k;
        int j;
        int i = MathHelper.floor_double((double)this.posX);
        return this.worldObj.getFullBlockLightValue(i, j = MathHelper.floor_double((double)this.boundingBox.minY), k = MathHelper.floor_double((double)this.posZ)) > 8 && this.worldObj.checkBlockCollision(this.boundingBox) && this.worldObj.getCollidingBoundingBoxes((Entity)this, this.boundingBox).size() == 0 && !this.worldObj.isAnyLiquid(this.boundingBox);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
        super.writeEntityToNBT(nbttagcompound);
        nbttagcompound.setShort("Anger", (short)this.angerLevel);
        nbttagcompound.setShort("TeleTimer", (short)this.teleTimer);
        nbttagcompound.setShort("TimeLeft", (short)this.timeLeft);
        nbttagcompound.setBoolean("Boss", this.boss);
        nbttagcompound.setBoolean("Duel", this.duel);
        nbttagcompound.setInteger("DungeonX", this.dungeonX);
        nbttagcompound.setInteger("DungeonY", this.dungeonY);
        nbttagcompound.setInteger("DungeonZ", this.dungeonZ);
        nbttagcompound.setInteger("DungeonEntranceZ", this.dungeonEntranceZ);
        nbttagcompound.setTag("SafePos", (NBTBase)this.newDoubleNBTList(new double[]{this.safeX, this.safeY, this.safeZ}));
        nbttagcompound.setBoolean("IsCurrentBoss", this.isCurrentBoss());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
        super.readEntityFromNBT(nbttagcompound);
        this.angerLevel = nbttagcompound.getShort("Anger");
        this.teleTimer = nbttagcompound.getShort("TeleTimer");
        this.timeLeft = nbttagcompound.getShort("TimeLeft");
        this.duel = nbttagcompound.getBoolean("Duel");
        this.boss = nbttagcompound.getBoolean("Boss");
        this.dungeonX = nbttagcompound.getInteger("DungeonX");
        this.dungeonY = nbttagcompound.getInteger("DungeonY");
        this.dungeonZ = nbttagcompound.getInteger("DungeonZ");
        this.dungeonEntranceZ = nbttagcompound.getInteger("DungeonEntranceZ");
        if (this.boss) {
            // empty if block
        }
        NBTTagList nbttaglist = nbttagcompound.getTagList("SafePos", 6);
        this.safeX = nbttaglist.getDoubleAt(0);
        this.safeY = nbttaglist.getDoubleAt(1);
        this.safeZ = nbttaglist.getDoubleAt(2);
        if (nbttagcompound.getBoolean("IsCurrentBoss")) {
            // empty if block
        }
        this.bossName = nbttagcompound.getString("BossName");
    }

    @Override
    protected void attackEntity(Entity entity, float f) {
        if (this.attackTime <= 0 && f < 2.75f && entity.boundingBox.maxY > this.boundingBox.minY && entity.boundingBox.minY < this.boundingBox.maxY) {
            this.attackTime = 20;
            this.swingArm();
            entity.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase)this), (float)this.attackStrength);
            if (entity == null || this.entityToAttack == null || entity != this.entityToAttack || entity instanceof EntityLiving) {
                // empty if block
            }
        }
    }

    public void setDungeon(int i, int j, int k) {
        this.hasDungeon = true;
        this.dungeonX = i;
        this.dungeonY = j;
        this.dungeonZ = k;
    }

    @Override
    public int getBossMaxHP() {
        return 500;
    }

    @Override
    public int getBossEntityID() {
        return this.getEntityId();
    }

    public void setPlayerCreated(boolean b) {
    }

    public double spiderScaleAmount() {
        return 0.2;
    }

    @Override
    public boolean isCurrentBoss() {
        return false;
    }

    @Override
    public int getBossHP() {
        return 0;
    }

    @Override
    public String getBossTitle() {
        return null;
    }
}

