package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;

public interface IEtherBoss {
    public int getBossHP();

    public int getBossMaxHP();

    public boolean isCurrentBoss();

    public int getBossEntityID();

    public String getBossTitle();

    public Entity GetEntity();
}

