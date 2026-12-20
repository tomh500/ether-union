package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.common.IFuelHandler;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class FuelRegistry
implements IFuelHandler {
    public int getBurnTime(ItemStack fuel) {
        int var1 = Legacy.itemId(fuel);
        if (var1 == Legacy.itemId(Items.book)) {
            return 300;
        }
        if (var1 == Legacy.itemId(mod_olympian.FireEssence)) {
            return 1000;
        }
        return 0;
    }
}

