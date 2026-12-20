package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntitySlayer
extends EntityMob {
    private static ItemStack heldItem = Legacy.stack(mod_olympian.DeathSword);

    public EntitySlayer(World par1World) {
        super(par1World);
        this.tasks.addTask(11, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.tasks.addTask(14, (EntityAIBase)new EntityAIAttackOnCollide((EntityCreature)this, (double)0.36f, false));
        this.tasks.addTask(12, (EntityAIBase)new EntityAIWander((EntityCreature)this, (double)0.2f));
        this.tasks.addTask(13, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(15, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.targetTasks.addTask(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false));
    }

    public int getTotalArmorValue() {
        return 5;
    }

    protected boolean isAIEnabled() {
        return true;
    }

    public void onLivingUpdate() {
        super.onLivingUpdate();
    }

    protected String getLivingSound() {
        return "got.slayer.death";
    }

    protected String getHurtSound() {
        return "got.slayer.hurt";
    }

    protected String getDeathSound() {
        return "got.slayer";
    }

    protected int legacyDropItemId() {
        return 0;
    }

    public ItemStack getHeldItem() {
        return heldItem;
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    protected void dropRareDrop(int par1) {
        switch (this.rand.nextInt(4)) {
            case 0: {
                Legacy.dropItem(this, Legacy.itemId(Items.golden_sword), 1);
                break;
            }
            case 1: {
                Legacy.dropItem(this, Legacy.itemId(Items.golden_helmet), 1);
                break;
            }
            case 2: {
                Legacy.dropItem(this, Legacy.itemId(Items.gold_ingot), 1);
                break;
            }
            case 3: {
                Legacy.dropItem(this, Legacy.itemId(Items.golden_shovel), 1);
            }
        }
    }
    @Override protected net.minecraft.item.Item getDropItem() {
        return net.minecraft.item.Item.getItemById(legacyDropItemId());
    }
}
