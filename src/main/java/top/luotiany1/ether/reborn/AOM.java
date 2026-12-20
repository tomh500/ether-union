package top.luotiany1.ether.reborn;

import top.luotiany1.ether.reborn.RecipeManager;
import top.luotiany1.ether.reborn.client.CustomWorldGenerator;
import top.luotiany1.ether.reborn.client.KeyHandlerCustom;
import top.luotiany1.ether.reborn.client.NoFallEvent;
import top.luotiany1.ether.reborn.client.TabEtherBlocks;
import top.luotiany1.ether.reborn.client.TabEtherItems;
import top.luotiany1.ether.reborn.client.entity.EntityDecomposition;
import top.luotiany1.ether.reborn.client.entity.EntityFire;
import top.luotiany1.ether.reborn.client.entity.EntityPoison;
import top.luotiany1.ether.reborn.client.entity.EntitySlowness;
import top.luotiany1.ether.reborn.common.CommonProxy;
import top.luotiany1.ether.reborn.common.blocks.BlockEther;
import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.dimension.WorldProviderAlphea;
import top.luotiany1.ether.reborn.common.dimension.WorldProviderNether;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.IWorldGenerator;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.IGuiHandler;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid="etherreborn", version="0.2.0", name="The Ether Reborn Content", dependencies="required-after:ether")
public class AOM {
    public static final String MODID = "etherreborn";
    public static final String VERSION = "0.2.0";
    public static int etherID = 165;
    public static int netherID = 166;
    private static int modGuiIndex = 0;
    public static final int GUI_CUSTOM_INV = modGuiIndex++;
    public static CreativeTabs tabBlock = new TabEtherBlocks(CreativeTabs.getNextID(), "etherBlocks");
    public static CreativeTabs tabItems = new TabEtherItems(CreativeTabs.getNextID(), "etherItems");
    @SidedProxy(clientSide="top.luotiany1.ether.reborn.client.ClientProxy", serverSide="top.luotiany1.ether.reborn.common.CommonProxy")
    public static CommonProxy proxy = new CommonProxy();
    public static BlockEther etherPortal;
    @Mod.Instance(value="etherreborn")
    public static AOM instance;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        top.luotiany1.ether.WingsNetwork.init();
        top.luotiany1.ether.cognition.CognitionNetwork.init();
        etherID = top.luotiany1.ether.EtherConfig.rebornDimension;
        netherID = top.luotiany1.ether.EtherConfig.netherDimension;
        etherPortal = (BlockEther)new BlockEther().setUnlocalizedName("etherPortal").setTextureName("ether:portal");
        BlockManager.handleBlocks();
        ItemManager.handleItems();
        RecipeManager.recipes();
        DimensionManager.registerProviderType((int)etherID, WorldProviderAlphea.class, (boolean)false);
        DimensionManager.registerDimension((int)etherID, (int)etherID);

        DimensionManager.registerProviderType((int)netherID, WorldProviderNether.class, (boolean)false);
        DimensionManager.registerDimension((int)netherID, (int)netherID);
        GameRegistry.registerWorldGenerator((IWorldGenerator)new CustomWorldGenerator(), (int)0);
        GameRegistry.registerBlock((Block)etherPortal, (String)"etherPortal");
        EntityRegistry.registerModEntity(EntityFire.class, (String)"staffFire", (int)90, (Object)this, (int)64, (int)10, (boolean)true);
        EntityRegistry.registerModEntity(EntitySlowness.class, (String)"staffSlowness", (int)91, (Object)this, (int)64, (int)10, (boolean)true);
        EntityRegistry.registerModEntity(EntityPoison.class, (String)"staffPoison", (int)92, (Object)this, (int)64, (int)10, (boolean)true);
        EntityRegistry.registerModEntity(EntityDecomposition.class, (String)"staffWither", (int)93, (Object)this, (int)64, (int)10, (boolean)true);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)new NoFallEvent());
        top.luotiany1.ether.cognition.CognitionSystem.init();
        FMLCommonHandler.instance().bus().register(new top.luotiany1.ether.cognition.SafeHeavenTravel());


        proxy.registerRenders();
        proxy.registerBiomes();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)proxy);
    }

    public void postInit(FMLPostInitializationEvent evt) {
    }
}

