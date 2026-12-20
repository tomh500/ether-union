package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.gen.structure.StructureStrongholdPieces.Stronghold.Door;

class EnumDoorHelper {
    static final int[] doorEnum = new int[Door.values().length];

    EnumDoorHelper() {
    }

    static {
        try {
            EnumDoorHelper.doorEnum[Door.OPENING.ordinal()] = 1;
        }
        catch (NoSuchFieldError nosuchfielderror) {
            // empty catch block
        }
        try {
            EnumDoorHelper.doorEnum[Door.WOOD_DOOR.ordinal()] = 2;
        }
        catch (NoSuchFieldError nosuchfielderror1) {
            // empty catch block
        }
        try {
            EnumDoorHelper.doorEnum[Door.GRATES.ordinal()] = 3;
        }
        catch (NoSuchFieldError nosuchfielderror2) {
            // empty catch block
        }
        try {
            EnumDoorHelper.doorEnum[Door.IRON_DOOR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

