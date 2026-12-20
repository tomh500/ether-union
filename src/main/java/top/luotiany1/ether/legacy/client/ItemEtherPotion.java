package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemEtherPotion
extends Item {
    public static int WBTime = 0;
    public static int LGTime = 0;
    public static int FreezeTime = 0;
    public static int FlameTime = 0;
    public static int PoisonTime = 0;
    public static int LRTime = 0;
    public static int SaveTimer = 200;
    public static int RJTime = 0;
    public static int FlightTime = 0;
    public static int InvTime = 0;
    public static int NVTime = 0;
    public static int RJTick = 0;
    public static int PoisonTick = 0;
    public static int AntidoteTime = 0;

    public ItemEtherPotion(int i) {
        super();
        this.setMaxDurability(0);
        this.setHasSubtypes(true);
        this.maxStackSize = 1;
    }

    public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer entityplayer) {
        int i = itemstack.getMetadata();
        boolean flag = false;
        switch (i) {
            case 0: {
                --itemstack.stackSize;
                LRTime = 6000;
                flag = true;
                break;
            }
            case 1: {
                --itemstack.stackSize;
                WBTime = 3000;
                flag = true;
                break;
            }
            case 2: {
                --itemstack.stackSize;
                RJTime = 1000;
                flag = true;
                break;
            }
            case 3: {
                --itemstack.stackSize;
                entityplayer.heal(15.0f);
                flag = true;
                break;
            }
            case 4: {
                --itemstack.stackSize;
                InvTime = 2000;
                flag = true;
                break;
            }
            case 5: {
                --itemstack.stackSize;
                NVTime = 10000;
                flag = true;
                break;
            }
            case 6: {
                --itemstack.stackSize;
                FreezeTime = 3000;
                FlameTime = 0;
                flag = true;
                break;
            }
            case 7: {
                --itemstack.stackSize;
                FlameTime = 3000;
                FreezeTime = 0;
                flag = true;
                break;
            }
            case 8: {
                --itemstack.stackSize;
                PoisonTime = 1000000;
                flag = true;
                break;
            }
            case 9: {
                --itemstack.stackSize;
                AntidoteTime = 1;
                flag = true;
                break;
            }
            case 10: {
                --itemstack.stackSize;
                FlightTime = 3000;
                flag = true;
                break;
            }
            case 11: {
                --itemstack.stackSize;
                entityplayer.addPotionEffect(new PotionEffect(Potion.confusion.id, 2000, 7));
                flag = true;
                break;
            }
            case 12: {
                --itemstack.stackSize;
                LGTime = 3000;
                flag = true;
            }
        }
        return itemstack;
    }
}

