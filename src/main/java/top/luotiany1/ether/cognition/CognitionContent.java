package top.luotiany1.ether.cognition;

import cpw.mods.fml.common.registry.GameRegistry;
import java.util.*;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.*;
import net.minecraft.init.Items;
import net.minecraft.item.*;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.potion.*;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;
import top.luotiany1.ether.EtherConfig;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.items.ItemManager;

public final class CognitionContent {
    public static Item primordial, essence;
    public static int materialRecipes;

    public static void init() {
        primordial = new Item().setUnlocalizedName("etherPrimordial").setTextureName("ether:primordial_material")
            .setCreativeTab(CreativeTabs.tabMaterials);
        essence = new EssenceBottle().setUnlocalizedName("etherEssence").setTextureName("ether:primordial_essence")
            .setCreativeTab(CreativeTabs.tabBrewing).setMaxStackSize(1);
        GameRegistry.registerItem(primordial, "primordial_material");
        GameRegistry.registerItem(essence, "primordial_essence");
    }

    public static boolean isMaterial(Item item) {
        if (item == primordial || item == essence || item == ItemManager.lighter) return false;
        Block block = Block.getBlockFromItem(item);
        if (block == mod_olympian.OlympianPortal || block == mod_olympian.CustomFire
            || block == AOM.etherPortal || block == BlockManager.netherPortal || block == BlockManager.DimensionalFire) return false;
        String name = Item.itemRegistry.getNameForObject(item);
        if (name == null || CognitionConfig.excludedMaterials.contains(name)) return false;
        int separator = name.indexOf(':');
        return CognitionConfig.extraMaterials.contains(name)
            || separator > 0 && CognitionConfig.materialDomains.contains(name.substring(0, separator));
    }

    public static void recipes() {
        if (!CognitionConfig.enabled) return;
        for (Object object : Item.itemRegistry) {
            Item item = (Item)object;
            if (!isMaterial(item)) continue;
            Map recipes = FurnaceRecipes.instance().getSmeltingList();
            Iterator iterator = recipes.keySet().iterator();
            while (iterator.hasNext())
                if (((ItemStack)iterator.next()).getItem() == item) iterator.remove();
            GameRegistry.addSmelting(new ItemStack(item, 1, 32767), new ItemStack(primordial), .1f);
            materialRecipes++;
        }
        GameRegistry.addRecipe(new ItemStack(essence), "PPP", "PBP", "PPP", 'P', primordial, 'B', Items.glass_bottle);
        System.out.println("ETHER_COGNITION_MATERIAL_RECIPES " + materialRecipes);
    }

    public static void drink(EntityPlayerMP player) {
        if (!CognitionConfig.enabled) return;
        CognitionState state = CognitionSystem.get(player);
        int flash = 0;
        long oldMask = state.mask();
        if (player.dimension == EtherConfig.netherDimension) {
            state.reduce(4);
        } else if (player.dimension == 0) {
            if (state.corruption > 0) state.reduce(2); else state.addResistance(1);
        } else if (player.dimension == -1) {
            if (player.getRNG().nextDouble() < CognitionConfig.teleportChance) SafeHeavenTravel.request(player);
            else if (player.getRNG().nextDouble() < CognitionConfig.buffChance) positiveBuff(player);
        } else if (CognitionConfig.isHeaven(player.dimension)) {
            int before = state.resistance;
            int result = state.drinkInHeaven(player.getRNG());
            if (result == 1) flash = before;
            if (result == 2) player.addChatMessage(new ChatComponentTranslation("ether.cognition.cap", state.resistanceCap));
        } else {
            if (state.corruption > 0) state.reduce(1); else state.addResistance(1);
        }
        if (state.witherLocked || state.corruption == 0) {
            // Restore the mask long enough to remove potions when reduce() cleared the timers.
            for (CognitionEffect effect : CognitionEffect.values())
                if ((oldMask & effect.bit()) != 0 && !state.active(effect)) state.effects[effect.ordinal()] = 1;
            CognitionSystem.clearEpisodes(player, state);
        }
        CognitionSystem.enforceWither(player, state);
        CognitionSystem.sync(player, flash);
    }

    public static void positiveBuff(EntityPlayer player) {
        Potion[] choices = {Potion.regeneration, Potion.resistance, Potion.moveSpeed, Potion.damageBoost,
            Potion.digSpeed, Potion.fireResistance, Potion.nightVision, Potion.waterBreathing, Potion.jump};
        Potion chosen = choices[player.getRNG().nextInt(choices.length)];
        player.addPotionEffect(new PotionEffect(chosen.id, (5 + player.getRNG().nextInt(16)) * 20, 0));
    }

    private static final class EssenceBottle extends Item {
        @Override public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
            if (CognitionConfig.enabled) player.setItemInUse(stack, getMaxItemUseDuration(stack));
            return stack;
        }
        @Override public int getMaxItemUseDuration(ItemStack stack) { return 32; }
        @Override public EnumAction getItemUseAction(ItemStack stack) { return EnumAction.drink; }
        @Override public ItemStack onItemUseFinish(ItemStack stack, World world, EntityPlayer player) {
            if (!world.isRemote && player instanceof EntityPlayerMP) {
                drink((EntityPlayerMP)player);
                if (!player.capabilities.isCreativeMode) {
                    stack.stackSize--;
                    if (stack.stackSize <= 0) return new ItemStack(Items.glass_bottle);
                    if (!player.inventory.addItemStackToInventory(new ItemStack(Items.glass_bottle)))
                        player.dropPlayerItemWithRandomChoice(new ItemStack(Items.glass_bottle), false);
                }
            }
            return stack;
        }
    }
}
