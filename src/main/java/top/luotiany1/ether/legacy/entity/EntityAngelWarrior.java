package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityAngelWarrior
extends EntityMob {
    public EntityAngelWarrior(World world) {
        super(world);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.2f);
    }

    public void onDeath(DamageSource damagesource) {
        super.onDeath(damagesource);
        this.motionY += 0.25;
    }

    protected int legacyDropItemId() {
        return Legacy.itemId(Items.feather);
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEFINED;
    }

    public boolean attackEntityAsMob(Entity entity) {
        if (super.attackEntityAsMob(entity)) {
            if (entity instanceof EntityLiving) {
                int byte0 = 0;
                int byte1 = 0;
                int byte2 = 0;
                if (this.worldObj.difficultySetting.getDifficultyId() > 1) {
                    if (this.worldObj.difficultySetting.getDifficultyId() == 2) {
                        byte0 = 7;
                        byte1 = 0;
                        byte2 = 10;
                    } else if (this.worldObj.difficultySetting.getDifficultyId() == 3) {
                        byte0 = 15;
                        byte1 = 4;
                        byte2 = 4;
                    }
                }
                if (byte0 > 0) {
                    ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.damageBoost.id, byte2 * 20, 2));
                    ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.poison.id, byte0 * 20, 2));
                    ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.hunger.id, byte1 * 20, 2));
                    if (byte1 > 0) {
                        ((EntityLiving)entity).addPotionEffect(new PotionEffect(Potion.hunger.id, byte1 * 20, 0));
                    }
                }
            }
            return true;
        }
        return false;
    }
    @Override protected net.minecraft.item.Item getDropItem() {
        return net.minecraft.item.Item.getItemById(legacyDropItemId());
    }
}
