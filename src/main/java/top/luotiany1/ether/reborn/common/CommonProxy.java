package top.luotiany1.ether.reborn.common;

import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.client.ContainerPlayer;
import top.luotiany1.ether.reborn.client.ExtendedPlayer;
import top.luotiany1.ether.reborn.client.entity.EntityAngelCreeper;
import top.luotiany1.ether.reborn.client.entity.EntityAtlas;
import top.luotiany1.ether.reborn.client.entity.EntityDecomposition;
import top.luotiany1.ether.reborn.client.entity.EntityDestroyer;
import top.luotiany1.ether.reborn.client.entity.EntityElf;
import top.luotiany1.ether.reborn.client.entity.EntityElfBlue;
import top.luotiany1.ether.reborn.client.entity.EntityElfPurple;
import top.luotiany1.ether.reborn.client.entity.EntityElfRed;
import top.luotiany1.ether.reborn.client.entity.EntityElfYellow;
import top.luotiany1.ether.reborn.client.entity.EntityFire;
import top.luotiany1.ether.reborn.client.entity.EntityFlyingPig;
import top.luotiany1.ether.reborn.client.entity.EntityGhasquid;
import top.luotiany1.ether.reborn.client.entity.EntityPoison;
import top.luotiany1.ether.reborn.client.entity.EntitySlowness;
import top.luotiany1.ether.reborn.common.biomes.BiomeGenEther;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.common.network.IGuiHandler;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class CommonProxy
implements IGuiHandler {
    public void receiveCognition(top.luotiany1.ether.cognition.CognitionNetwork.Status message) {}
    protected static final BiomeGenBase.Height height_etherLands = new BiomeGenBase.Height(20.0f, 20.0f);
    public static BiomeGenBase Ether;
    public static BiomeGenBase Nether;

    public void registerRecipes() {
        GameRegistry.addShapelessRecipe((ItemStack)new ItemStack(ItemManager.lighter), (Object[])new Object[]{"x", "y", Character.valueOf('x'), Items.iron_ingot, Character.valueOf('y'), Items.flint});
    }

    public void registerBiomes() {
        Nether = new top.luotiany1.ether.reborn.common.biomes.BiomeGenNether(top.luotiany1.ether.EtherConfig.netherBiome);
        Ether = new BiomeGenEther(top.luotiany1.ether.EtherConfig.rebornBiome).setColor(9286496).setDisableRain().setHeight(height_etherLands).setEnableSnow();
        EntityRegistry.addSpawn(EntityElf.class, (int)1, (int)1, (int)2, (EnumCreatureType)EnumCreatureType.monster, (BiomeGenBase[])new BiomeGenBase[]{Ether});
        EntityRegistry.addSpawn(EntityElfBlue.class, (int)1, (int)1, (int)2, (EnumCreatureType)EnumCreatureType.monster, (BiomeGenBase[])new BiomeGenBase[]{Ether});
        EntityRegistry.addSpawn(EntityElfPurple.class, (int)1, (int)1, (int)2, (EnumCreatureType)EnumCreatureType.monster, (BiomeGenBase[])new BiomeGenBase[]{Ether});
        EntityRegistry.addSpawn(EntityAngelCreeper.class, (int)1, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.monster, (BiomeGenBase[])new BiomeGenBase[]{Ether});
    }

    public void registerRenders() {
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityElf.class, "RebornElf", 3687303, 2688645, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityElfRed.class, "RebornElfRed", 6444118, 607622, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityElfBlue.class, "RebornElfBlue", 5671303, 4785797, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityElfYellow.class, "RebornElfYellow", 9913223, 88671877, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityElfPurple.class, "RebornElfPurple", 140002183, 9766533, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityGhasquid.class, "RebornGhasquid", 74806903, 2360965, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityDestroyer.class, "RebornDestroyer", 0x339966, 2324583, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityAngelCreeper.class, "RebornAngelCreeper", 0x3366FF, 0, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityAtlas.class, "RebornAtlas", 15846659, 0xFFFFFF, AOM.instance);
        top.luotiany1.ether.compat.Legacy.registerEntity(EntityFlyingPig.class, "RebornFlying Pig", 52774439, 9582665, AOM.instance);
    }

    public Object getClientGuiElement(int guiId, EntityPlayer player, World world, int x, int y, int z) {
        if (guiId == AOM.GUI_CUSTOM_INV) {
            return new ContainerPlayer(player, player.inventory, ExtendedPlayer.get((EntityPlayer)player).inventory);
        }
        return null;
    }

    public Object getServerGuiElement(int guiId, EntityPlayer player, World world, int x, int y, int z) {
        if (guiId == AOM.GUI_CUSTOM_INV) {
            return new ContainerPlayer(player, player.inventory, ExtendedPlayer.get((EntityPlayer)player).inventory);
        }
        return null;
    }
}

