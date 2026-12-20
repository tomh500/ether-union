package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandom.Item;

public class EtherDungeonHooks {
    private static ArrayList<DungeonMob> dungeonMobs = new ArrayList();

    public static float addDungeonMob(String name, int rarity) {
        if (rarity <= 0) {
            throw new IllegalArgumentException("Rarity must be greater then zero");
        }
        for (DungeonMob mob : dungeonMobs) {
            if (!name.equals(mob.type)) continue;
            return mob.itemWeight += rarity;
        }
        dungeonMobs.add(new DungeonMob(rarity, name));
        return rarity;
    }

    public static int removeDungeonMob(String name) {
        for (DungeonMob mob : dungeonMobs) {
            if (!name.equals(mob.type)) continue;
            dungeonMobs.remove((Object)mob);
            return mob.itemWeight;
        }
        return 0;
    }

    public static String getRandomDungeonMob(Random rand) {
        DungeonMob mob = (DungeonMob)WeightedRandom.getRandomItem((Random)rand, dungeonMobs);
        if (mob == null) {
            return "";
        }
        return mob.type;
    }

    static {
        EtherDungeonHooks.addDungeonMob("DarkAvenger", 200);
        EtherDungeonHooks.addDungeonMob("NewAngel", 100);
        EtherDungeonHooks.addDungeonMob("Destroyer", 100);
    }

    public static class DungeonMob
    extends Item {
        public String type;

        public DungeonMob(int weight, String type) {
            super(weight);
            this.type = type;
        }

        public boolean equals(Object target) {
            return target instanceof DungeonMob && this.type.equals(((DungeonMob)((Object)target)).type);
        }
    }
}

