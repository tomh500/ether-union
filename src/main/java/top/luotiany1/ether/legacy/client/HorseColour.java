package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HorseColour {
    public int ID;
    public int colour;
    public int jumps;
    public int chance;
    public String name;
    private static int totalChance;
    public static List colours;
    private static Random random;

    public HorseColour(int i, int j, int k, int l, String s) {
        this.ID = i;
        this.colour = j;
        this.jumps = k;
        this.chance = l;
        totalChance += l;
        this.name = s;
        colours.add(this);
    }

    public String getTexture(boolean flag) {
        return "/aether/mobs/" + this.name + (flag ? "MoaSaddle.png" : "Moa.png");
    }

    public static HorseColour pickRandomMoa() {
        int i = random.nextInt(totalChance);
        for (int j = 0; j < colours.size(); ++j) {
            if (i < ((HorseColour)HorseColour.colours.get((int)j)).chance) {
                return (HorseColour)colours.get(j);
            }
            i -= ((HorseColour)HorseColour.colours.get((int)j)).chance;
        }
        return (HorseColour)colours.get(0);
    }

    public static HorseColour getColour(int i) {
        for (int j = 0; j < colours.size(); ++j) {
            if (((HorseColour)HorseColour.colours.get((int)j)).ID != i) continue;
            return (HorseColour)colours.get(j);
        }
        return (HorseColour)colours.get(0);
    }

    static {
        colours = new ArrayList();
        random = new Random();
        new HorseColour(0, 0x7777FF, 3, 100, "Blue");
        new HorseColour(1, 0x222222, 8, 5, "Black");
        new HorseColour(2, 0xFFFFFF, 4, 20, "White");
    }
}

