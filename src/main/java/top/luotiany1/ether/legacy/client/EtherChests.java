package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraftforge.common.ChestGenHooks;

public class EtherChests
extends ChestGenHooks {
    public static final String TEMPLE_CHEST = "dungeonChest";
    private static final HashMap<String, EtherChests> chestInfo = new HashMap();
    private static boolean hasInit = false;
    private String category;
    private int countMin = 0;
    private int countMax = 0;
    ArrayList<WeightedRandomChestContent> contents = new ArrayList();

    public EtherChests(String category) {
        super(category);
    }

    private static void init() {
        if (hasInit) {
            return;
        }
        hasInit = true;
        EtherChests d = new EtherChests(TEMPLE_CHEST);
        d.countMin = 8;
        d.countMax = 8;
        chestInfo.put(TEMPLE_CHEST, d);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.Agatha), 50, 1, 2);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.Amethyst), 50, 1, 2);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.OblivionCutie), 200, 1, 4);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.ItemStickWhite), 200, 1, 4);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.DivineBlood), 50, 1, 1);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.DeathSword), 50, 1, 2);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.EnderSword), 10, 1, 2);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.Eglantine), 50, 1, 2);
        EtherChests.addDungeonLoot(d, Legacy.stack(mod_olympian.GreenGem), 50, 1, 1);
    }

    static void addDungeonLoot(EtherChests dungeon, ItemStack item, int weight, int min, int max) {
        dungeon.addItem(new WeightedRandomChestContent(item, min, max, weight));
    }

    private static void addInfo(String category, WeightedRandomChestContent[] items, int min, int max) {
        chestInfo.put(category, new EtherChests(category));
    }

    public static EtherChests getInfo(String category) {
        if (!chestInfo.containsKey(category)) {
            chestInfo.put(category, new EtherChests(category));
        }
        return chestInfo.get(category);
    }

    public static ItemStack[] generateStacks(Random rand, ItemStack source, int min, int max) {
        ItemStack[] ret;
        int count = min + rand.nextInt(max - min + 1);
        if (source.getItem() == null) {
            ret = new ItemStack[]{};
        } else if (count > source.getItem().getItemStackLimit()) {
            ret = new ItemStack[count];
            for (int x = 0; x < count; ++x) {
                ret[x] = source.copy();
                ret[x].stackSize = 1;
            }
        } else {
            ret = new ItemStack[]{source.copy()};
            ret[0].stackSize = count;
        }
        return ret;
    }

    public static WeightedRandomChestContent[] getItems(String category, Random rnd) {
        return EtherChests.getInfo(category).getItems(rnd);
    }

    public static int getCount(String category, Random rand) {
        return EtherChests.getInfo(category).getCount(rand);
    }

    public static void addItem(String category, WeightedRandomChestContent item) {
        EtherChests.getInfo(category).addItem(item);
    }

    public static void removeItem(String category, ItemStack item) {
        EtherChests.getInfo(category).removeItem(item);
    }

    public static ItemStack getOneItem(String category, Random rand) {
        return EtherChests.getInfo(category).getOneItem(rand);
    }

    public void addItem(WeightedRandomChestContent item) {
        this.contents.add(item);
    }

    public void removeItem(ItemStack item) {
        Iterator<WeightedRandomChestContent> itr = this.contents.iterator();
        while (itr.hasNext()) {
            WeightedRandomChestContent cont = itr.next();
            if (!item.isItemEqual(cont.theItemId) && (item.getMetadata() != Short.MAX_VALUE || Legacy.itemId(item) != Legacy.itemId(cont.theItemId))) continue;
            itr.remove();
        }
    }

    public WeightedRandomChestContent[] getItems(Random rnd) {
        ArrayList<WeightedRandomChestContent> ret = new ArrayList<WeightedRandomChestContent>();
        for (WeightedRandomChestContent orig : this.contents) {
            WeightedRandomChestContent n;
            Item item = orig.theItemId.getItem();
            if (item == null || (n = item.getChestGenBase((ChestGenHooks)this, rnd, orig)) == null) continue;
            ret.add(n);
        }
        return ret.toArray(new WeightedRandomChestContent[ret.size()]);
    }

    public int getCount(Random rand) {
        return this.countMin < this.countMax ? this.countMin + rand.nextInt(this.countMax - this.countMin) : this.countMin;
    }

    public ItemStack getOneItem(Random rand) {
        WeightedRandomChestContent[] items = this.getItems(rand);
        WeightedRandomChestContent item = (WeightedRandomChestContent)WeightedRandom.getRandomItem((Random)rand, (net.minecraft.util.WeightedRandom.Item[])items);
        ItemStack[] stacks = EtherChests.generateStacks(rand, item.theItemId, item.theMinimumChanceToGenerateItem, item.theMaximumChanceToGenerateItem);
        return stacks.length > 0 ? stacks[0] : null;
    }

    public int getMin() {
        return this.countMin;
    }

    public int getMax() {
        return this.countMax;
    }

    public void setMin(int value) {
        this.countMin = value;
    }

    public void setMax(int value) {
        this.countMax = value;
    }

    static {
        EtherChests.init();
    }
}

