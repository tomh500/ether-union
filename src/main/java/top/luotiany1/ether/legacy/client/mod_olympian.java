package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.common.IFuelHandler;
import top.luotiany1.ether.compat.ITickHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.LanguageRegistry;
import top.luotiany1.ether.compat.TickRegistry;
import cpw.mods.fml.relauncher.Side;
import top.luotiany1.ether.legacy.client.AgathaOre;
import top.luotiany1.ether.legacy.client.AmethystOre;
import top.luotiany1.ether.legacy.client.BlockAplleBush;
import top.luotiany1.ether.legacy.client.BlockBerryBush;
import top.luotiany1.ether.legacy.client.BlockCloud;
import top.luotiany1.ether.legacy.client.BlockEtherBricksStairs;
import top.luotiany1.ether.legacy.client.BlockEtherFence;
import top.luotiany1.ether.legacy.client.BlockEtherFlowers;
import top.luotiany1.ether.legacy.client.BlockFireFlower;
import top.luotiany1.ether.legacy.client.BlockGoldenWood;
import top.luotiany1.ether.legacy.client.BlockHolyStoneStairs;
import top.luotiany1.ether.legacy.client.BlockLeaf;
import top.luotiany1.ether.legacy.client.BlockOlympianDirt;
import top.luotiany1.ether.legacy.client.BlockOlympianWood;
import top.luotiany1.ether.legacy.client.BlockOlympianWood2;
import top.luotiany1.ether.legacy.client.BlockOrangeBush;
import top.luotiany1.ether.legacy.client.BlockPortalOlimpyam;
import top.luotiany1.ether.legacy.client.BlockSmoothIceStoneStairs;
import top.luotiany1.ether.legacy.client.BlockWhiteWoodStairs;
import top.luotiany1.ether.legacy.client.BlueTorch;
import top.luotiany1.ether.legacy.client.ClientProxyOlympian;
import top.luotiany1.ether.legacy.client.CommonProxyOlympian;
import top.luotiany1.ether.legacy.client.CustomBlockFire;
import top.luotiany1.ether.legacy.client.Flying;
import top.luotiany1.ether.legacy.client.FlyingStaff;
import top.luotiany1.ether.legacy.client.FuelRegistry;
import top.luotiany1.ether.legacy.client.HolyStone;
import top.luotiany1.ether.legacy.client.ItemAgathaArmor;
import top.luotiany1.ether.legacy.client.ItemCelestialArmor;
import top.luotiany1.ether.legacy.client.ItemDarkStaff;
import top.luotiany1.ether.legacy.client.ItemDrinkOlympian;
import top.luotiany1.ether.legacy.client.ItemEglantinermor;
import top.luotiany1.ether.legacy.client.ItemEnder;
import top.luotiany1.ether.legacy.client.ItemEssenceOlympian;
import top.luotiany1.ether.legacy.client.ItemFirePowder;
import top.luotiany1.ether.legacy.client.ItemFireStaff;
import top.luotiany1.ether.legacy.client.ItemIce;
import top.luotiany1.ether.legacy.client.ItemOlympian;
import top.luotiany1.ether.legacy.client.ItemOlympianSword;
import top.luotiany1.ether.legacy.client.ItemPickShappireAxe;
import top.luotiany1.ether.legacy.client.ItemPlatinumArmor;
import top.luotiany1.ether.legacy.client.ItemPoisonStaff;
import top.luotiany1.ether.legacy.client.ItemRings;
import top.luotiany1.ether.legacy.client.ItemRubyArmor;
import top.luotiany1.ether.legacy.client.ItemSapphireAxe;
import top.luotiany1.ether.legacy.client.ItemSapphirePlate;
import top.luotiany1.ether.legacy.client.ItemSapphireShovel;
import top.luotiany1.ether.legacy.client.ItemSlowStaf;
import top.luotiany1.ether.legacy.client.ItemThunder;
import top.luotiany1.ether.legacy.client.ItemVulcanus;
import top.luotiany1.ether.legacy.client.MultiTextureBlock;
import top.luotiany1.ether.legacy.client.OlimpyamGrass;
import top.luotiany1.ether.legacy.client.OlimpyanSapling;
import top.luotiany1.ether.legacy.client.OlympianBlocks;
import top.luotiany1.ether.legacy.client.OlympianCustomBlocks;
import top.luotiany1.ether.legacy.client.RubyOre;
import top.luotiany1.ether.legacy.client.TopazOre;
import top.luotiany1.ether.legacy.dimension.BiomeGenOlympian;
import top.luotiany1.ether.legacy.dimension.WorldProviderOlympian;
import top.luotiany1.ether.legacy.entity.EntityAlchemy1;
import top.luotiany1.ether.legacy.entity.EntityAlchemy3;
import top.luotiany1.ether.legacy.entity.EntityAlchemy6;
import top.luotiany1.ether.legacy.entity.EntityAlchemy7;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import top.luotiany1.ether.legacy.entity.EntityAngelWarrior;
import top.luotiany1.ether.legacy.entity.EntityAngelWave;
import top.luotiany1.ether.legacy.entity.EntityAtlas;
import top.luotiany1.ether.legacy.entity.EntityCowOfHeaven;
import top.luotiany1.ether.legacy.entity.EntityCustomEnderPearl;
import top.luotiany1.ether.legacy.entity.EntityDamon;
import top.luotiany1.ether.legacy.entity.EntityDarkAvenger;
import top.luotiany1.ether.legacy.entity.EntityDestroyer;
import top.luotiany1.ether.legacy.entity.EntityFlyPig;
import top.luotiany1.ether.legacy.entity.EntityGuardianAngel;
import top.luotiany1.ether.legacy.entity.EntityGuardianGirl;
import top.luotiany1.ether.legacy.entity.EntityIceWave;
import top.luotiany1.ether.legacy.entity.EntityOgre;
import top.luotiany1.ether.legacy.entity.EntityPumpkin;
import top.luotiany1.ether.legacy.entity.EntityValkyrieCopy;
import top.luotiany1.ether.legacy.entity.EntityWhiteSpider;
import top.luotiany1.ether.legacy.entity.PortalEnergy;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.util.EnumHelper;

@Mod(modid="ether", name="The Ether Union", version="0.2.2",
    dependencies="after:GalacticraftCore;after:GalacticraftMars;after:GalaxySpace;after:ExtraPlanets;after:MorePlanet")
public class mod_olympian {
    @Mod.EventHandler
    public void clientSmokeCommand(cpw.mods.fml.common.event.FMLServerStartingEvent event) {
        event.registerServerCommand(new top.luotiany1.ether.cognition.CognitionCommand());
        if (Boolean.getBoolean("ether.clientSmoke"))
            event.registerServerCommand(new top.luotiany1.ether.compat.ClientSmokeCommand());
    }
    @Mod.EventHandler
    public void smoke(cpw.mods.fml.common.event.FMLServerStartedEvent event) throws Exception {
        top.luotiany1.ether.compat.SmokeChecks.run();
    }
    static ToolMaterial EnumToolMaterialTutorial = EnumHelper.addToolMaterial((String)"Agatha", (int)10, (int)900, (float)10.0f, (float)5.0f, (int)10);
    static ArmorMaterial EnumArmorMaterialTutorial = EnumHelper.addArmorMaterial((String)"Sapphire", (int)35, (int[])new int[]{4, 6, 4, 3}, (int)15);
    static ArmorMaterial EnumArmorMaterialOres = EnumHelper.addArmorMaterial((String)"Ores", (int)35, (int[])new int[]{3, 6, 4, 3}, (int)15);
    static ArmorMaterial EnumArmorMaterialCelestial = EnumHelper.addArmorMaterial((String)"Celestial", (int)35, (int[])new int[]{7, 7, 7, 7}, (int)15);
    static ToolMaterial EnumToolMaterialWooden = EnumHelper.addToolMaterial((String)"Wooden", (int)2, (int)64, (float)4.0f, (float)1.0f, (int)3);
    static ToolMaterial EnumToolMaterialStone = EnumHelper.addToolMaterial((String)"Stone", (int)5, (int)100, (float)6.0f, (float)3.0f, (int)5);
    static ToolMaterial EnumToolMaterialForce = EnumHelper.addToolMaterial((String)"Force", (int)10, (int)900, (float)12.0f, (float)25.0f, (int)10);
    static ToolMaterial EnumToolMaterialNeutro = EnumHelper.addToolMaterial((String)"Neutro", (int)1, (int)900, (float)1.0f, (float)1.0f, (int)1);
    public static Block AgathaOre;
    public static Item CottonCandy;
    public static Block RubyOre;
    public static int rarity;
    public static Block AmethystOre;
    public static Item AgathaSword;
    public static Item SapphireSword;
    public static Block SapphireOre;
    public static Item CelestialWings;
    public static Block Ghost;
    public static Block RedGlow;
    public static Item Agatha;
    public static Item Sapphire;
    public static Item PaMarina;
    public static Item AxeMarina;
    public static Item PickAxeMarina;
    public static Item DeathSword;
    public static Block RedLaves;
    public static Block DarkLeaf;
    public static Item BlackBerryFruit;
    public static Item OrangeFruit;
    public static Item GreenGem;
    public static Item BlueGem;
    public static Item PurpleGem;
    public static Item RedGem;
    public static Item SapphireHelmet;
    public static Item SapphirePlate;
    public static Item SapphireLegs;
    public static Item SapphireBoots;
    public static Item AgathaHelmet;
    public static Item AgathaPlate;
    public static Item AgathaLegs;
    public static Item AgathaBoots;
    public static Block DarkDirt;
    public static Block HolyStone;
    public static Block grassTop;
    public static Block grassSide;
    public static Item PortalEnergy;
    public static Item BlueStone;
    public static Block BlueGlow;
    public static Block WhitePlank;
    public static Item PurpleSword;
    public static Block Freezer;
    public static Item RubyHelmet;
    public static Item RubyPlate;
    public static Item RubyLegs;
    public static Item RubyBoots;
    public static Item TopazHelmet;
    public static Item TopazPlate;
    public static Item TopazLegs;
    public static Item TopazBoots;
    public static Item CelestialHelmet;
    public static Item CelestialPlate;
    public static Item CelestialLegs;
    public static Item CelestialBoots;
    public static Item WoodenPickaxe;
    public static Item WoodenShovel;
    public static Item WoodenAxe;
    public static Item StoneAxe;
    public static Item StoneShovel;
    public static Item StonePickaxe;
    public static Item RubyPickAxe;
    public static Item RubyAxe;
    public static Item TopazAxe;
    public static Item TopazShovel;
    public static Item TopazPickaxe;
    public static Item AgathaAxe;
    public static Item AgathaShovel;
    public static Item AgathaPickaxe;
    public static Item KeyOfGuardian;
    public static Item WoodenSword;
    public static Item StoneSword;
    public static Item EglantineSword;
    public static Item AmethistSword;
    public static Item TopazSword;
    public static Item ThunderSword;
    public static Item VulcanusSword;
    public static Item IceSword;
    public static Item EnderSword;
    public static Item Hammer;
    public static Item DivineEssence;
    public static Item EtherLifeBerry;
    public static Item EtherBlessFruit;
    public static Item Ruby;
    public static Item Amethyst;
    public static Block TopazOre;
    public static Item Topaz;
    public static Item EglatineSword;
    public static Item Eglantine;
    public static Block EglantineOre;
    public static Item EglatinePlate;
    public static Item EglatineHelmet;
    public static Item EglatineLegs;
    public static Item EglatineBoots;
    public static Item DivineBlood;
    public static Item PoisonStaff;
    public static Item DarkStaff;
    public static Item SlowStaff;
    public static Item FireStaff;
    public static Item RingOfRuin;
    public static Item RingOfFire;
    public static Item ShieldOfAngel;
    public static Item HeavenBeacon;
    public static Item EglatineAxe;
    public static Item EglatineShovel;
    public static Item EglatinePickAxe;
    public static BiomeGenBase Ether;
    public static Item FlyingStaff;
    public static final BlockPortalOlimpyam OlympianPortal;
    public static final Block OlympianGrass;
    public static final CustomBlockFire CustomFire;
    public static final Block OlympianLog;
    protected static final Block woodstairs;
    protected static final Block holystairs;
    protected static final Block icestairs;
    protected static final Block etherstairs;
    public static final Block smooth_icestone;
    public static final Block FireTrap;
    public static final Block EtherBricks;
    public static final Block GoldenWood;
    public static final Block WoodTop;
    public static final Block GreenApple;
    public static final Block BlackBerry;
    public static final Block Orange;
    public static Item GreenAplle;
    public static final Block BlackFlower;
    public static final Block FireFlower;
    public static final Item FireEssence;
    public static final Block Violet;
    public static final Item OblivionCutie;
    public static final Block OlimpyanSapling;
    public static final Block BlueTorch;
    public static final Item ItemStickWhite;
    public static final Block Cloud;
    public static final Block DungeonStone;
    public static final Block TopazBlock;
    public static final Block EglantineBlock;
    public static final Block AmethystBlock;
    public static final Block DungeonStone2;
    public static final Block WithePlankFence;
    public static final Block IceStoneFence;
    public static final Item ItemAppleSeeds;
    @SidedProxy(clientSide="top.luotiany1.ether.legacy.client.ClientProxyOlympian", serverSide="top.luotiany1.ether.legacy.client.CommonProxyOlympian")
    public static CommonProxyOlympian proxy;
    public static int dimension;

    @Mod.EventHandler
    public void load(FMLPreInitializationEvent event) {
        top.luotiany1.ether.EtherConfig.load(event.getModConfigurationDirectory());
        top.luotiany1.ether.cognition.CognitionConfig.load(event.getModConfigurationDirectory());
        top.luotiany1.ether.cognition.CognitionContent.init();
        top.luotiany1.ether.cognition.CognitionAchievements.init();
        dimension = top.luotiany1.ether.EtherConfig.legacyDimension;
        LanguageRegistry.instance().addStringLocalization("entity.LightGuardian.name", "en_US", "Nix");
        LanguageRegistry.instance().addStringLocalization("entity.EtherCow.name", "en_US", "Ether Cow");
        LanguageRegistry.instance().addStringLocalization("entity.AngelCreeper.name", "en_US", "Angel Creeper");
        LanguageRegistry.instance().addStringLocalization("entity.Araque.name", "en_US", "Spider of Ether");
        LanguageRegistry.instance().addStringLocalization("entity.PigFly.name", "en_US", "Fly pig");
        LanguageRegistry.instance().addStringLocalization("entity.DarkAvenger.name", "en_US", "The Avenger");
        LanguageRegistry.instance().addStringLocalization("entity.AngelGuardian.name", "en_US", "Dante");
        LanguageRegistry.instance().addStringLocalization("entity.AngelWarrior.name", "en_US", "Angel Warrior");
        LanguageRegistry.instance().addStringLocalization("entity.NewAngel.name", "en_US", "Ghost Duplicate");
        LanguageRegistry.instance().addStringLocalization("entity.Destroyer.name", "en_US", "Ghost Warrior");
        LanguageRegistry.instance().addStringLocalization("entity.Duplicate.name", "en_US", "Nix Soul");
        LanguageRegistry.instance().addStringLocalization("entity.Atlas.name", "en_US", "Atlas");
        LanguageRegistry.instance().addStringLocalization("entity.Ogre.name", "en_US", "Guardian of earth");
        LanguageRegistry.instance().addStringLocalization("entity.LightGuardian.name", "pt_BR", "Nix");
        LanguageRegistry.instance().addStringLocalization("entity.EtherCow.name", "pt_BR", "Vaca Domada");
        LanguageRegistry.instance().addStringLocalization("entity.AngelCreeper.name", "pt_BR", "Creeper Anjo");
        LanguageRegistry.instance().addStringLocalization("entity.Araque.name", "pt_BR", "Aranha do Ether");
        LanguageRegistry.instance().addStringLocalization("entity.PigFly.name", "pt_BR", "Porco Alado");
        LanguageRegistry.instance().addStringLocalization("entity.DarkAvenger.name", "pt_BR", "O Vingador");
        LanguageRegistry.instance().addStringLocalization("entity.AngelGuardian.name", "pt_BR", "Dante");
        LanguageRegistry.instance().addStringLocalization("entity.AngelWarrior.name", "pt_BR", "Anjo Caido");
        LanguageRegistry.instance().addStringLocalization("entity.NewAngel.name", "pt_BR", "Duplicata Fantasma");
        LanguageRegistry.instance().addStringLocalization("entity.Destroyer.name", "pt_BR", "Destruidor");
        LanguageRegistry.instance().addStringLocalization("entity.Duplicate.name", "pt_BR", "Alma da Nix");
        LanguageRegistry.instance().addStringLocalization("entity.Atlas.name", "pt_BR", "Atlas O Corrompido");
        Legacy.registerEntity(EntityCowOfHeaven.class, "EtherCow", 929903, 248785, this);
        Legacy.registerEntity(EntityFlyPig.class, "PigFly", 39458906, 75567705, this);
        Legacy.registerEntity(EntityWhiteSpider.class, "Araque", 23, 46767705, this);
        Legacy.registerEntity(EntityAngelCreeper.class, "AngelCreeper", 22, 955654705, this);
        Legacy.registerEntity(EntityDarkAvenger.class, "DarkAvenger", 134, 432968, this);
        Legacy.registerEntity(EntityGuardianGirl.class, "LightGuardian", 19, 9339903, this);
        Legacy.registerEntity(EntityGuardianAngel.class, "AngelGuardian", 4379903, 9339903, this);
        Legacy.registerEntity(EntityDamon.class, "AngelWarrior", 68379903, 9339903, this);
        Legacy.registerEntity(EntityPumpkin.class, "Halloween", 4134778, 248785, this);
        Legacy.registerEntity(EntityOgre.class, "Ogre", 32748368, 83878785, this);
        Legacy.registerEntity(EntityAngelWarrior.class, "NewAngel", 8999903, 9339903, this);
        Legacy.registerEntity(EntityDestroyer.class, "Destroyer", 4699903, 9339903, this);
        Legacy.registerEntity(EntityValkyrieCopy.class, "Duplicate", 642395903, 9339903, this);
        Legacy.registerEntity(EntityAtlas.class, "Atlas", 642395903, 9339903, this);
        EntityRegistry.registerModEntity(EntityAngelWave.class, (String)"AngelWave", (int)EntityRegistry.findGlobalUniqueEntityId(), (Object)this, (int)63, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityIceWave.class, (String)"IceWave", (int)20, (Object)this, (int)64, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityCustomEnderPearl.class, (String)"Pearl", (int)21, (Object)this, (int)64, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityAlchemy1.class, (String)"Alchemy1", (int)90, (Object)this, (int)64, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityAlchemy3.class, (String)"TheRafine", (int)80, (Object)this, (int)64, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityAlchemy6.class, (String)"RafineBoost", (int)70, (Object)this, (int)64, (int)1, (boolean)true);
        EntityRegistry.registerModEntity(EntityAlchemy7.class, (String)"Aclhemy7", (int)60, (Object)this, (int)64, (int)1, (boolean)true);
        DimensionManager.registerProviderType((int)dimension, WorldProviderOlympian.class, (boolean)false);
        DimensionManager.registerDimension((int)dimension, (int)dimension);
        WhitePlank = new BlockOlympianWood2(801).setTextureName("etherlegacy:etherplank").setHardness(0.9f).setResistance(5.0f).setStepSound(Block.soundTypeWood).setUnlocalizedName("item32");
        AgathaOre = new AgathaOre(830, 1).setTextureName("etherlegacy:agathaore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item33");
        SapphireOre = new OlympianBlocks(831, 2).setTextureName("etherlegacy:saphireore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item34");
        RubyOre = new RubyOre(804, 0).setTextureName("etherlegacy:vulcanusore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item35");
        AmethystOre = new AmethystOre(805, 3).setTextureName("etherlegacy:amethystore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item36");
        TopazOre = new TopazOre(806, 5).setTextureName("etherlegacy:topazore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item37");
        EglantineOre = new OlympianBlocks(807, 4).setTextureName("etherlegacy:eglantineore").setHardness(4.0f).setResistance(5.0f).setUnlocalizedName("item38");
        GreenGem = new ItemOlympian(1230).setTextureName("etherlegacy:greengem").setUnlocalizedName("item39");
        FlyingStaff = new FlyingStaff(1232).setTextureName("etherlegacy:flyingstaff").setCreativeTab(CreativeTabs.tabCombat).setUnlocalizedName("i");
        CottonCandy = new ItemFood(4, 2.4f, true).setPotionEffect(Potion.moveSpeed.id, 30, 2, 10.0f).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:cottoncandy").setUnlocalizedName("item40");
        BlueGem = new ItemOlympian(1231).setTextureName("etherlegacy:bluegem").setUnlocalizedName("item50");
        RedGem = new ItemOlympian(1233).setTextureName("etherlegacy:redgem").setUnlocalizedName("item51");
        PurpleGem = new ItemOlympian(1234).setTextureName("etherlegacy:purplegem").setUnlocalizedName("item52");
        Amethyst = new ItemOlympian(816).setTextureName("etherlegacy:amethyst").setUnlocalizedName("item40");
        Agatha = new ItemOlympian(504).setTextureName("etherlegacy:agatha").setUnlocalizedName("item41");
        Topaz = new ItemOlympian(560).setTextureName("etherlegacy:topaz").setUnlocalizedName("item42");
        Ruby = new ItemOlympian(821).setTextureName("etherlegacy:etherruby").setUnlocalizedName("item43");
        Sapphire = new ItemOlympian(503).setTextureName("etherlegacy:saphire").setUnlocalizedName("item44");
        Eglantine = new ItemOlympian(561).setTextureName("etherlegacy:eglantine").setUnlocalizedName("item45");
        FireStaff = new ItemFireStaff(950, EnumToolMaterialTutorial).setTextureName("etherlegacy:cetrofire").setUnlocalizedName("item46");
        PoisonStaff = new ItemPoisonStaff(951, EnumToolMaterialTutorial).setTextureName("etherlegacy:cetropoison").setUnlocalizedName("item47");
        DarkStaff = new ItemDarkStaff(952, EnumToolMaterialTutorial).setTextureName("etherlegacy:darkness").setUnlocalizedName("item48");
        SlowStaff = new ItemSlowStaf(953, EnumToolMaterialTutorial).setTextureName("etherlegacy:slowness").setUnlocalizedName("item49");
        RingOfFire = new ItemRings(837, EnumToolMaterialTutorial).setTextureName("etherlegacy:ringofruin").setUnlocalizedName("item53");
        RingOfRuin = new ItemRings(836, EnumToolMaterialTutorial).setTextureName("etherlegacy:ringoffire").setUnlocalizedName("item54");
        EnderSword = new ItemEnder(30100, EnumToolMaterialTutorial).setTextureName("etherlegacy:etherender").setUnlocalizedName("item55");
        IceSword = new ItemIce(30101, EnumToolMaterialTutorial).setTextureName("etherlegacy:ethericed").setUnlocalizedName("item56");
        VulcanusSword = new ItemVulcanus(30102, EnumToolMaterialTutorial).setTextureName("etherlegacy:ethervulcanus").setUnlocalizedName("item57");
        ThunderSword = new ItemThunder(30103, EnumToolMaterialTutorial).setTextureName("etherlegacy:etherstorm").setUnlocalizedName("item58");
        ShieldOfAngel = new ItemOlympianSword(30104, EnumToolMaterialNeutro).setTextureName("etherlegacy:shield").setUnlocalizedName("item59");
        Ghost = new OlympianBlocks(505, 25).setTextureName("etherlegacy:observer").setHardness(1.0f).setResistance(1.0f).setStepSound(Block.soundTypeGlass).setUnlocalizedName("item65");
        AgathaSword = new ItemOlympianSword(30106, EnumToolMaterialTutorial).setTextureName("etherlegacy:agathasword").setUnlocalizedName("item64");
        SapphireSword = new ItemOlympianSword(30107, EnumToolMaterialTutorial).setTextureName("etherlegacy:saphiresword").setUnlocalizedName("item63");
        TopazSword = new ItemOlympianSword(30108, EnumToolMaterialTutorial).setTextureName("etherlegacy:topazsword").setUnlocalizedName("item62");
        StoneSword = new ItemOlympianSword(30109, EnumToolMaterialTutorial).setTextureName("etherlegacy:stonesword").setUnlocalizedName("item61");
        WoodenSword = new ItemOlympianSword(30110, EnumToolMaterialTutorial).setTextureName("etherlegacy:ethersword").setUnlocalizedName("item60");
        DeathSword = new ItemOlympianSword(30111, EnumToolMaterialTutorial).setTextureName("etherlegacy:eglantinesword").setUnlocalizedName("item66");
        AxeMarina = new ItemSapphireAxe(30112, EnumToolMaterialTutorial).setTextureName("etherlegacy:saphireaxe").setUnlocalizedName("item67");
        PaMarina = new ItemSapphireShovel(30113, EnumToolMaterialTutorial).setTextureName("etherlegacy:saphireshovel").setUnlocalizedName("item68");
        PickAxeMarina = new ItemPickShappireAxe(30114, EnumToolMaterialTutorial).setTextureName("etherlegacy:saphirepickaxe").setUnlocalizedName("item69");
        BlackBerryFruit = new ItemFood(4, 4.0f, true).setPotionEffect(Potion.nightVision.id, 30, 1, 10.0f).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:berry").setUnlocalizedName("item70");
        OrangeFruit = new ItemFood(4, 4.0f, true).setPotionEffect(Potion.jump.id, 30, 1, 10.0f).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:orange").setUnlocalizedName("item71");
        DarkLeaf = new BlockLeaf(253).setTextureName("etherlegacy:etherleaf").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item72");
        SapphireHelmet = new ItemSapphirePlate(17000, EnumArmorMaterialTutorial, 0, 0).setTextureName("etherlegacy:saphirehelmet").setUnlocalizedName("item73");
        SapphirePlate = new ItemSapphirePlate(17001, EnumArmorMaterialTutorial, 0, 1).setTextureName("etherlegacy:saphireplate").setUnlocalizedName("item74");
        SapphireLegs = new ItemSapphirePlate(17002, EnumArmorMaterialTutorial, 0, 2).setTextureName("etherlegacy:saphirelegs").setUnlocalizedName("item75");
        SapphireBoots = new ItemSapphirePlate(17003, EnumArmorMaterialTutorial, 0, 3).setTextureName("etherlegacy:saphireboots").setUnlocalizedName("item76");
        HeavenBeacon = new ItemFood(2, 0.4f, true).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:heavenbacon").setUnlocalizedName("item77");
        GreenAplle = new ItemFood(4, 4.0f, true).setPotionEffect(Potion.moveSpeed.id, 30, 2, 10.0f).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:etherapple").setUnlocalizedName("item78");
        DivineBlood = new ItemDrinkOlympian(30120, 2, 0.4f, true).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:divineblood").setUnlocalizedName("item79");
        DivineEssence = new ItemEssenceOlympian(30121, 2, 0.4f, true).setPotionEffect(Potion.regeneration.id, 30, 2, 10.0f).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:divineessence").setUnlocalizedName("item80");
        AgathaHelmet = new ItemAgathaArmor(30122, EnumArmorMaterialTutorial, 0, 0).setTextureName("etherlegacy:agathahelmet").setUnlocalizedName("item81");
        AgathaPlate = new ItemAgathaArmor(30123, EnumArmorMaterialTutorial, 0, 1).setTextureName("etherlegacy:agathaplate").setUnlocalizedName("item82");
        AgathaLegs = new ItemAgathaArmor(30124, EnumArmorMaterialTutorial, 0, 2).setTextureName("etherlegacy:agathalegs").setUnlocalizedName("item83");
        AgathaBoots = new ItemAgathaArmor(30125, EnumArmorMaterialTutorial, 0, 3).setTextureName("etherlegacy:agathaboots").setUnlocalizedName("item84");
        RubyHelmet = new ItemRubyArmor(30126, EnumArmorMaterialOres, 0, 0).setTextureName("etherlegacy:rubyhelmet").setUnlocalizedName("item85");
        RubyPlate = new ItemRubyArmor(30127, EnumArmorMaterialOres, 0, 1).setTextureName("etherlegacy:rubyplate").setUnlocalizedName("item86");
        RubyLegs = new ItemRubyArmor(30128, EnumArmorMaterialOres, 0, 2).setTextureName("etherlegacy:rubylegs").setUnlocalizedName("item87");
        RubyBoots = new ItemRubyArmor(30129, EnumArmorMaterialOres, 0, 3).setTextureName("etherlegacy:rubyboots").setUnlocalizedName("item88");
        TopazHelmet = new ItemPlatinumArmor(30130, EnumArmorMaterialOres, 0, 0).setTextureName("etherlegacy:topazhelmet").setUnlocalizedName("item89");
        TopazPlate = new ItemPlatinumArmor(30131, EnumArmorMaterialOres, 0, 1).setTextureName("etherlegacy:topazplate").setUnlocalizedName("item90");
        TopazLegs = new ItemPlatinumArmor(30132, EnumArmorMaterialOres, 0, 2).setTextureName("etherlegacy:topazlegs").setUnlocalizedName("item91");
        TopazBoots = new ItemPlatinumArmor(30133, EnumArmorMaterialOres, 0, 3).setTextureName("etherlegacy:topazboots").setUnlocalizedName("item92");
        EglatineHelmet = new ItemEglantinermor(30134, EnumArmorMaterialOres, 0, 0).setTextureName("etherlegacy:eglantinehelmet").setUnlocalizedName("item93");
        EglatinePlate = new ItemEglantinermor(30135, EnumArmorMaterialOres, 0, 1).setTextureName("etherlegacy:eglatinearmor").setUnlocalizedName("item94");
        EglatineLegs = new ItemEglantinermor(30136, EnumArmorMaterialOres, 0, 2).setTextureName("etherlegacy:eglantinelegs").setUnlocalizedName("item95");
        EglatineBoots = new ItemEglantinermor(30137, EnumArmorMaterialOres, 0, 3).setTextureName("etherlegacy:eglantineboots").setUnlocalizedName("item96");
        CelestialHelmet = new ItemCelestialArmor(30138, EnumArmorMaterialCelestial, 0, 0).setTextureName("etherlegacy:celestialhelmet").setUnlocalizedName("item97");
        CelestialPlate = new ItemCelestialArmor(30139, EnumArmorMaterialCelestial, 0, 1).setTextureName("etherlegacy:celestialplate").setUnlocalizedName("item98");
        CelestialLegs = new ItemCelestialArmor(30140, EnumArmorMaterialCelestial, 0, 2).setTextureName("etherlegacy:celestialpants").setUnlocalizedName("item99");
        CelestialBoots = new ItemCelestialArmor(30141, EnumArmorMaterialCelestial, 0, 3).setTextureName("etherlegacy:celestialboots").setUnlocalizedName("item100");
        WoodenAxe = new ItemSapphireAxe(30142, EnumToolMaterialWooden).setTextureName("etherlegacy:etheraxe").setUnlocalizedName("item101");
        WoodenShovel = new ItemSapphireShovel(30143, EnumToolMaterialWooden).setTextureName("etherlegacy:ethershovel").setUnlocalizedName("item102");
        WoodenPickaxe = new ItemPickShappireAxe(30144, EnumToolMaterialWooden).setTextureName("etherlegacy:etherpickaxe").setUnlocalizedName("item103");
        StoneAxe = new ItemSapphireAxe(30145, EnumToolMaterialStone).setTextureName("etherlegacy:stoneaxe").setUnlocalizedName("item104");
        StoneShovel = new ItemSapphireShovel(30146, EnumToolMaterialStone).setTextureName("etherlegacy:stoneshovel").setUnlocalizedName("item105");
        StonePickaxe = new ItemPickShappireAxe(30147, EnumToolMaterialStone).setTextureName("etherlegacy:stonepickaxe").setUnlocalizedName("item106");
        RubyAxe = new ItemSapphireAxe(30148, EnumToolMaterialTutorial).setTextureName("etherlegacy:rubyaxe").setUnlocalizedName("item107");
        RubyPickAxe = new ItemPickShappireAxe(30149, EnumToolMaterialTutorial).setTextureName("etherlegacy:rubypickaxe").setUnlocalizedName("item108");
        TopazAxe = new ItemSapphireAxe(30150, EnumToolMaterialTutorial).setTextureName("etherlegacy:topazaxe").setUnlocalizedName("item109");
        TopazShovel = new ItemSapphireShovel(30151, EnumToolMaterialTutorial).setTextureName("etherlegacy:topazshovel").setUnlocalizedName("item110");
        TopazPickaxe = new ItemPickShappireAxe(30152, EnumToolMaterialTutorial).setTextureName("etherlegacy:topazpickaxe").setUnlocalizedName("item111");
        AgathaAxe = new ItemSapphireAxe(30153, EnumToolMaterialTutorial).setTextureName("etherlegacy:agathaaxe").setUnlocalizedName("item121");
        AgathaShovel = new ItemSapphireShovel(30154, EnumToolMaterialTutorial).setTextureName("etherlegacy:agathashovel").setUnlocalizedName("item122");
        AgathaPickaxe = new ItemPickShappireAxe(30155, EnumToolMaterialTutorial).setTextureName("etherlegacy:agathapickaxel").setUnlocalizedName("item123");
        EglatineShovel = new ItemSapphireAxe(30156, EnumToolMaterialStone).setTextureName("etherlegacy:eglantineshovel").setUnlocalizedName("item124");
        EglatinePickAxe = new ItemSapphireShovel(30157, EnumToolMaterialStone).setTextureName("etherlegacy:eglantinepickaxe").setUnlocalizedName("item125");
        EglatineAxe = new ItemPickShappireAxe(30158, EnumToolMaterialStone).setTextureName("etherlegacy:eglantineaxe").setUnlocalizedName("item126");
        HolyStone = new HolyStone(241, 6).setTextureName("etherlegacy:holystone").setHardness(0.8f).setResistance(5.0f).setUnlocalizedName("item127");
        DarkDirt = new BlockOlympianDirt(230).setTextureName("etherlegacy:etherdirt").setStepSound(net.minecraft.block.Block.soundTypeGrass).setHardness(0.2f).setResistance(5.0f).setUnlocalizedName("item128");
        PortalEnergy = new PortalEnergy(30159).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("etherlegacy:flintandgold").setUnlocalizedName("item129");
        PurpleSword = new ItemOlympianSword(30160, EnumToolMaterialTutorial).setTextureName("etherlegacy:rubysword").setUnlocalizedName("item").setUnlocalizedName("item130");
        Legacy.registerContent(mod_olympian.class);
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyHelmet, 1), (Object[])new Object[]{"TTT", "T T", Character.valueOf('T'), Ruby});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyPlate, 1), (Object[])new Object[]{"T T", "TTT", "TTT", Character.valueOf('T'), Ruby});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyLegs, 1), (Object[])new Object[]{"TTT", "T T", "T T", Character.valueOf('T'), Ruby});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyBoots, 1), (Object[])new Object[]{"T T", "T T", Character.valueOf('T'), Ruby});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazHelmet, 1), (Object[])new Object[]{"TTT", "T T", Character.valueOf('T'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazPlate, 1), (Object[])new Object[]{"T T", "TTT", "TTT", Character.valueOf('T'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazLegs, 1), (Object[])new Object[]{"TTT", "T T", "T T", Character.valueOf('T'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazBoots, 1), (Object[])new Object[]{"T T", "T T", Character.valueOf('T'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SapphireHelmet, 1), (Object[])new Object[]{"TTT", "T T", "   ", Character.valueOf('T'), Sapphire});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SapphirePlate, 1), (Object[])new Object[]{"T T", "TTT", "TTT", Character.valueOf('T'), Sapphire});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SapphireLegs, 1), (Object[])new Object[]{"TTT", "T T", "T T", Character.valueOf('T'), Sapphire});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SapphireBoots, 1), (Object[])new Object[]{"T T", "T T", Character.valueOf('T'), Sapphire});
        Ether = new BiomeGenOlympian(top.luotiany1.ether.EtherConfig.legacyBiome).setBiomeName("EtherBiome").setHeight(new BiomeGenBase.Height(0.0f, 0.6f)).setEnableSnow();
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatineHelmet, 1), (Object[])new Object[]{"TTT", "T T", "   ", Character.valueOf('T'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatinePlate, 1), (Object[])new Object[]{"T T", "TTT", "TTT", Character.valueOf('T'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatineLegs, 1), (Object[])new Object[]{"TTT", "T T", "T T", Character.valueOf('T'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatineBoots, 1), (Object[])new Object[]{"T T", "T T", Character.valueOf('T'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaHelmet, 1), (Object[])new Object[]{"TTT", "T T", "   ", Character.valueOf('T'), Agatha});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaPlate, 1), (Object[])new Object[]{"T T", "TTT", "TTT", Character.valueOf('T'), Agatha});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaLegs, 1), (Object[])new Object[]{"TTT", "T T", "T T", Character.valueOf('T'), Agatha});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaBoots, 1), (Object[])new Object[]{"T T", "T T", Character.valueOf('T'), Agatha});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(FlyingStaff, 1), (Object[])new Object[]{"TTT", "TXT", "TTT", Character.valueOf('X'), ItemStickWhite, Character.valueOf('T'), Topaz});
        LanguageRegistry.addName((Object)((Object)OlympianPortal), (String)"Portal to the Ether");
        LanguageRegistry.addName((Object)SapphireSword, (String)"Sapphire Sword");
        LanguageRegistry.addName((Object)HolyStone, (String)"Ice Stone");
        LanguageRegistry.addName((Object)DarkDirt, (String)"Ether Dirt");
        LanguageRegistry.addName((Object)WhitePlank, (String)"White Planks");
        LanguageRegistry.addName((Object)ItemStickWhite, (String)"Stick");
        LanguageRegistry.addName((Object)CelestialHelmet, (String)"Celestial Helmet");
        LanguageRegistry.addName((Object)CelestialPlate, (String)"Celestial Plate");
        LanguageRegistry.addName((Object)CelestialLegs, (String)"Celestial Pants");
        LanguageRegistry.addName((Object)CelestialBoots, (String)"Celestial Boots");
        LanguageRegistry.addName((Object)WoodenAxe, (String)"Wooden Axe");
        LanguageRegistry.addName((Object)WoodenShovel, (String)"Wooden Shovel");
        LanguageRegistry.addName((Object)WoodenPickaxe, (String)"Wooden Pickaxe");
        LanguageRegistry.addName((Object)StoneSword, (String)"Stone Sword");
        LanguageRegistry.addName((Object)WoodenSword, (String)"Wooden Sword");
        LanguageRegistry.addName((Object)StoneAxe, (String)"Stone Axe");
        LanguageRegistry.addName((Object)StoneShovel, (String)"Stone Shovel");
        LanguageRegistry.addName((Object)StonePickaxe, (String)"Stone Pickaxe");
        LanguageRegistry.addName((Object)TopazAxe, (String)"Topaz Axe");
        LanguageRegistry.addName((Object)TopazShovel, (String)"Topaz Shovel");
        LanguageRegistry.addName((Object)TopazPickaxe, (String)"Topaz Pickaxe");
        LanguageRegistry.addName((Object)AgathaAxe, (String)"Agate Axe");
        LanguageRegistry.addName((Object)AgathaShovel, (String)"Agate Shovel");
        LanguageRegistry.addName((Object)AgathaPickaxe, (String)"Agate Pickaxe");
        LanguageRegistry.addName((Object)RubyAxe, (String)"Ruby Axe");
        LanguageRegistry.addName((Object)RubyPickAxe, (String)"Ruby Pickaxe");
        LanguageRegistry.addName((Object)Cloud, (String)"Cloud");
        LanguageRegistry.addName((Object)CottonCandy, (String)"Cotton Candy");
        GameRegistry.addRecipe((ItemStack)Legacy.stack(woodstairs, 4), (Object[])new Object[]{"  x", " xx", "xxx", Character.valueOf('x'), WhitePlank});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(holystairs, 4), (Object[])new Object[]{"  x", " xx", "xxx", Character.valueOf('x'), HolyStone});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(etherstairs, 4), (Object[])new Object[]{"  x", " xx", "xxx", Character.valueOf('x'), EtherBricks});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(icestairs, 4), (Object[])new Object[]{"  x", " xx", "xxx", Character.valueOf('x'), smooth_icestone});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PortalEnergy, 1), (Object[])new Object[]{"z ", " x", Character.valueOf('x'), Items.flint, Character.valueOf('z'), Items.gold_ingot});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WhitePlank, 4), (Object[])new Object[]{"x", Character.valueOf('x'), OlympianLog});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(ItemStickWhite, 4), (Object[])new Object[]{"x", "x", Character.valueOf('x'), WhitePlank});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(Blocks.crafting_table, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), WhitePlank});
        GameRegistry.addRecipe((ItemStack)Legacy.stack((Block)Blocks.chest, 1), (Object[])new Object[]{"xxx", "x x", "xxx", Character.valueOf('x'), WhitePlank});
        GameRegistry.addRecipe((ItemStack)Legacy.stack((Block)Blocks.stone_slab, 1), (Object[])new Object[]{"xxx", "x x", "xxx", Character.valueOf('x'), HolyStone});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(Blocks.wooden_door, 1), (Object[])new Object[]{"xx", "xx", "xx", Character.valueOf('x'), WhitePlank});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(Blocks.stone_stairs, 1), (Object[])new Object[]{"  x", " xx", "xxx", Character.valueOf('x'), HolyStone});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WithePlankFence, 4), (Object[])new Object[]{"xxx", "xxx", Character.valueOf('x'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(IceStoneFence, 4), (Object[])new Object[]{"xxx", "xxx", Character.valueOf('x'), HolyStone});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AmethystBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Amethyst});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglantineBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Eglantine});
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PurpleSword, 1), (Object[])new Object[]{"x", "x", "y", Character.valueOf('x'), Ruby, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(DeathSword, 1), (Object[])new Object[]{"x", "x", "y", Character.valueOf('x'), Eglantine, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaSword, 1), (Object[])new Object[]{"x", "x", "y", Character.valueOf('x'), Agatha, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SapphireSword, 1), (Object[])new Object[]{"x", "x", "y", Character.valueOf('x'), Sapphire, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazSword, 1), (Object[])new Object[]{"x", "x", "y", Character.valueOf('x'), Topaz, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PurpleGem, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), Agatha});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RedGem, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), Ruby});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(BlueGem, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), Sapphire});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(GreenGem, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PoisonStaff, 1), (Object[])new Object[]{"x", "y", "y", Character.valueOf('x'), GreenGem, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(FireStaff, 1), (Object[])new Object[]{"x", "y", "y", Character.valueOf('x'), RedGem, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(DarkStaff, 1), (Object[])new Object[]{"x", "y", "y", Character.valueOf('x'), PurpleGem, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(SlowStaff, 1), (Object[])new Object[]{"x", "y", "y", Character.valueOf('x'), BlueGem, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(Ghost, 1), (Object[])new Object[]{"yyy", "yxy", "yyy", Character.valueOf('x'), Sapphire, Character.valueOf('y'), Blocks.glass});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PaMarina, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), Sapphire, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(PickAxeMarina, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), Sapphire, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AxeMarina, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), Sapphire, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(BlueTorch, 4), (Object[])new Object[]{"x", "z", Character.valueOf('x'), Amethyst, Character.valueOf('z'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WoodenSword, 1), (Object[])new Object[]{" x ", " x ", " y ", Character.valueOf('x'), WhitePlank, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WoodenShovel, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), WhitePlank, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WoodenPickaxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), WhitePlank, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(WoodenAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), WhitePlank, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(StoneSword, 1), (Object[])new Object[]{" x ", " x ", " y ", Character.valueOf('x'), HolyStone, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(StoneShovel, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), HolyStone, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(StonePickaxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), HolyStone, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(StoneAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), HolyStone, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyPickAxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), Ruby, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(RubyAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), Ruby, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazShovel, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), Topaz, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazPickaxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), Topaz, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), Topaz, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaShovel, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), Agatha, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaPickaxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), Agatha, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AgathaAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), Agatha, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatineShovel, 1), (Object[])new Object[]{" x ", " y ", " y ", Character.valueOf('x'), Eglantine, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatinePickAxe, 1), (Object[])new Object[]{"xxx", " y ", " y ", Character.valueOf('x'), Eglantine, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglatineAxe, 1), (Object[])new Object[]{"xx ", "xy ", " y ", Character.valueOf('x'), Eglantine, Character.valueOf('y'), ItemStickWhite});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(EglantineBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Eglantine});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(TopazBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Topaz});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(AmethystBlock, 1), (Object[])new Object[]{"xxx", "xxx", "xxx", Character.valueOf('x'), Amethyst});
        GameRegistry.addRecipe((ItemStack)Legacy.stack(DungeonStone, 1), (Object[])new Object[]{"xx", "xx", Character.valueOf('x'), HolyStone});
        GameRegistry.addSmelting(mod_olympian.SapphireOre, (ItemStack)Legacy.stack(Sapphire, 1), (float)2.0f);
        GameRegistry.addSmelting(mod_olympian.EglantineOre, (ItemStack)Legacy.stack(Eglantine, 1), (float)2.0f);
        GameRegistry.addSmelting(mod_olympian.AgathaOre, (ItemStack)Legacy.stack(Agatha, 1), (float)2.0f);
        GameRegistry.addSmelting(mod_olympian.Cloud, (ItemStack)Legacy.stack(CottonCandy, 1), (float)2.0f);
        GameRegistry.addSmelting(mod_olympian.HolyStone, (ItemStack)Legacy.stack(smooth_icestone, 1), (float)2.0f);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        GameRegistry.registerFuelHandler((IFuelHandler)new FuelRegistry());
        LanguageRegistry.addName((Object)woodstairs, (String)"White Wooden Stairs");
        LanguageRegistry.addName((Object)holystairs, (String)"Ice Stone Stairs");
        LanguageRegistry.addName((Object)icestairs, (String)"Smooth Ice Stone Stairs");
        LanguageRegistry.addName((Object)etherstairs, (String)"Ether Brick Stairs");
        LanguageRegistry.addName((Object)FlyingStaff, (String)"Flying Staff");
        LanguageRegistry.addName((Object)FireFlower, (String)"Fire Flower");
        LanguageRegistry.addName((Object)FireEssence, (String)"Fire Essence");
        LanguageRegistry.addName((Object)EtherBricks, (String)"Ice Stone Bricks");
        LanguageRegistry.addName((Object)TopazBlock, (String)"Block of Topaz");
        LanguageRegistry.addName((Object)EglantineBlock, (String)"Block of Jasper");
        LanguageRegistry.addName((Object)AmethystBlock, (String)"Block of Amethyst");
        LanguageRegistry.addName((Object)DungeonStone, (String)"Ice Stone Pillar");
        LanguageRegistry.addName((Object)BlackBerry, (String)"Bush of Black Berry");
        LanguageRegistry.addName((Object)Orange, (String)"Bush of Gooseberry");
        LanguageRegistry.addName((Object)PoisonStaff, (String)"Staf of Poison");
        LanguageRegistry.addName((Object)FireStaff, (String)"Staff of Fire");
        LanguageRegistry.addName((Object)SlowStaff, (String)"Staff of Slowness");
        LanguageRegistry.addName((Object)DarkStaff, (String)"Staff of Darkness");
        LanguageRegistry.addName((Object)WithePlankFence, (String)"Wooden Fence");
        LanguageRegistry.addName((Object)BlackFlower, (String)"Orchid");
        LanguageRegistry.addName((Object)Violet, (String)"Violet");
        LanguageRegistry.addName((Object)smooth_icestone, (String)"Smooth Ice Stone");
        LanguageRegistry.addName((Object)IceStoneFence, (String)"Ice Stone Fence");
        LanguageRegistry.addName((Object)GoldenWood, (String)"Wood");
        LanguageRegistry.addName((Object)EnderSword, (String)"Ender Sword");
        LanguageRegistry.addName((Object)IceSword, (String)"Ice Sword");
        LanguageRegistry.addName((Object)VulcanusSword, (String)"Vulcanus Sword");
        LanguageRegistry.addName((Object)ThunderSword, (String)"Thunder Sword");
        LanguageRegistry.addName((Object)Amethyst, (String)"Amethyst");
        LanguageRegistry.addName((Object)Sapphire, (String)"Sapphire");
        LanguageRegistry.addName((Object)Eglantine, (String)"Jasper");
        LanguageRegistry.addName((Object)BlueTorch, (String)"Cold Torch");
        LanguageRegistry.addName((Object)OblivionCutie, (String)"Cutie");
        LanguageRegistry.addName((Object)OlimpyanSapling, (String)"Sapling Of Ether");
        LanguageRegistry.addName((Object)GreenApple, (String)"Bush of Green Apple");
        LanguageRegistry.addName((Object)GreenAplle, (String)"Green Apple");
        LanguageRegistry.addName((Object)OlympianLog, (String)"White Wood");
        LanguageRegistry.addName((Object)OlympianGrass, (String)"Olympian Grass");
        LanguageRegistry.addName((Object)Topaz, (String)"\u00a7DTopaz");
        LanguageRegistry.addName((Object)Ruby, (String)"Ruby");
        LanguageRegistry.addName((Object)PurpleSword, (String)"Ruby Sword");
        LanguageRegistry.addName((Object)PortalEnergy, (String)"Flint and Gold");
        LanguageRegistry.addName((Object)DarkLeaf, (String)"Olympian Leaves");
        LanguageRegistry.addName((Object)Sapphire, (String)"Sapphire");
        LanguageRegistry.addName((Object)AgathaOre, (String)"Agate Ore");
        LanguageRegistry.addName((Object)SapphireOre, (String)"Sapphire Ore");
        LanguageRegistry.addName((Object)EglantineOre, (String)"Jasper Ore");
        LanguageRegistry.addName((Object)RubyOre, (String)"Ruby Ore");
        LanguageRegistry.addName((Object)AmethystOre, (String)"Amethyst Ore");
        LanguageRegistry.addName((Object)TopazOre, (String)"Topaz Ore");
        LanguageRegistry.addName((Object)Ghost, (String)"Observer");
        LanguageRegistry.addName((Object)AgathaSword, (String)"Sword Of Agate");
        LanguageRegistry.addName((Object)Agatha, (String)"Agate");
        LanguageRegistry.addName((Object)TopazSword, (String)"Topaz Sword");
        LanguageRegistry.addName((Object)AxeMarina, (String)"Axe of Sapphire");
        LanguageRegistry.addName((Object)PaMarina, (String)"Sapphire Shovel");
        LanguageRegistry.addName((Object)PickAxeMarina, (String)"Sapphire Pickaxe");
        LanguageRegistry.addName((Object)EglatineShovel, (String)"Axe of Jasper");
        LanguageRegistry.addName((Object)EglatineAxe, (String)"Jasper Axe");
        LanguageRegistry.addName((Object)EglatinePickAxe, (String)"Jasper Pickaxe");
        LanguageRegistry.addName((Object)DeathSword, (String)"Eglantine Sword");
        LanguageRegistry.addName((Object)DivineBlood, (String)"Divine Blood");
        LanguageRegistry.addName((Object)DivineEssence, (String)"Divine Essence");
        LanguageRegistry.addName((Object)AgathaHelmet, (String)"Agate Helmet");
        LanguageRegistry.addName((Object)AgathaPlate, (String)"Agate Plate");
        LanguageRegistry.addName((Object)AgathaLegs, (String)"Agate Legs");
        LanguageRegistry.addName((Object)AgathaBoots, (String)"Agate Boots");
        LanguageRegistry.addName((Object)EglatineHelmet, (String)"Jasper Helmet");
        LanguageRegistry.addName((Object)EglatinePlate, (String)"Jasper Plate");
        LanguageRegistry.addName((Object)EglatineLegs, (String)"Jasper Legs");
        LanguageRegistry.addName((Object)EglatineBoots, (String)"Jasper Boots");
        LanguageRegistry.addName((Object)GreenGem, (String)"Gem of Poison");
        LanguageRegistry.addName((Object)BlueGem, (String)"Gem of Slowness");
        LanguageRegistry.addName((Object)RedGem, (String)"Gem of Fire");
        LanguageRegistry.addName((Object)PurpleGem, (String)"Gem of Darkness");
        LanguageRegistry.addName((Object)RubyHelmet, (String)"Ruby Helmet");
        LanguageRegistry.addName((Object)RubyPlate, (String)"Ruby Plate");
        LanguageRegistry.addName((Object)RubyLegs, (String)"Ruby Legs");
        LanguageRegistry.addName((Object)RubyBoots, (String)"Ruby Boots");
        LanguageRegistry.addName((Object)TopazHelmet, (String)"Topaz Helmet");
        LanguageRegistry.addName((Object)TopazPlate, (String)"Topaz Plate");
        LanguageRegistry.addName((Object)TopazLegs, (String)"Topaz Legs");
        LanguageRegistry.addName((Object)TopazBoots, (String)"Topaz Boots");
        LanguageRegistry.addName((Object)SapphireHelmet, (String)"Sapphire Helmet");
        LanguageRegistry.addName((Object)SapphirePlate, (String)"Sapphire Plate");
        LanguageRegistry.addName((Object)SapphireLegs, (String)"Sapphire Legs");
        LanguageRegistry.addName((Object)SapphireBoots, (String)"Sapphire Boots");
        LanguageRegistry.addName((Object)RingOfFire, (String)"Ring of Fire");
        LanguageRegistry.addName((Object)RingOfRuin, (String)"Ring of Ruin");
        LanguageRegistry.addName((Object)OrangeFruit, (String)"Gooseberry");
        LanguageRegistry.addName((Object)BlackBerryFruit, (String)"Black Berry");
    }

    public static boolean isGood(int i, int j) {
        return i == 0 || i == Legacy.id(mod_olympian.Cloud);
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
    }

    @Mod.EventHandler
    public void load(FMLInitializationEvent event) {
        proxy.registerRenderThings();
    }

    @Mod.EventHandler public void cognitionPostInit(cpw.mods.fml.common.event.FMLPostInitializationEvent event) {
        top.luotiany1.ether.cognition.CognitionContent.recipes();
    }

    @Mod.EventHandler public void cognitionStop(cpw.mods.fml.common.event.FMLServerStoppedEvent event) {
        top.luotiany1.ether.cognition.SafeHeavenTravel.clear();
    }

    static {
        rarity = 18;
        OlympianPortal = (BlockPortalOlimpyam)new BlockPortalOlimpyam(557, 0).setLightLevel(1.0f).setTextureName("etherlegacy:etherportal").setHardness(7.0f).setUnlocalizedName("item01");
        OlympianGrass = new OlimpyamGrass(240, 0).setStepSound(net.minecraft.block.Block.soundTypeGrass).setHardness(0.5f).setLightOpacity(255).setTextureName("etherlegacy:olympiangrass_top").setUnlocalizedName("item02");
        CustomFire = (CustomBlockFire)new CustomBlockFire(554).setHardness(0.0f).setLightLevel(1.0f).setStepSound(Block.soundTypeWood).setTextureName("etherlegacy:fire").setUnlocalizedName("item03");
        OlympianLog = new BlockOlympianWood(556, 0).setHardness(0.8f).setLightOpacity(255).setTextureName("etherlegacy:log").setStepSound(Block.soundTypeWood).setUnlocalizedName("item04");
        woodstairs = new BlockWhiteWoodStairs(808, Blocks.log, 0).setHardness(5.0f).setResistance(3.0f).setTextureName("etherlegacy:etherstairs1");
        holystairs = new BlockHolyStoneStairs(809, Blocks.stone, 0).setHardness(5.0f).setResistance(3.0f).setTextureName("etherlegacy:etherstairs2");
        icestairs = new BlockSmoothIceStoneStairs(810, Blocks.stone, 0).setHardness(5.0f).setResistance(3.0f).setTextureName("etherlegacy:etherstairs3");
        etherstairs = new BlockEtherBricksStairs(811, Blocks.stone, 0).setHardness(5.0f).setResistance(3.0f).setTextureName("etherlegacy:etherstairs4");
        smooth_icestone = new LegacyBlock(Material.rock).setHardness(9.0f).setTextureName("etherlegacy:smooth_icestone").setCreativeTab(CreativeTabs.tabBlock).setUnlocalizedName("item05");
        FireTrap = new OlympianCustomBlocks(994, false, 0).setHardness(2.0f).setResistance(10.0f).setStepSound(Block.soundTypeStone).setTextureName("etherlegacy:holystone").setUnlocalizedName("item06");
        EtherBricks = new LegacyBlock(Material.rock).setHardness(0.8f).setLightOpacity(255).setTextureName("etherlegacy:etherbricks").setStepSound(Block.soundTypeStone).setCreativeTab(CreativeTabs.tabBlock).setUnlocalizedName("item07");
        GoldenWood = new BlockGoldenWood(841).setHardness(0.8f).setLightOpacity(255).setTextureName("etherlegacy:etherplank").setUnlocalizedName("item08").setStepSound(Block.soundTypeWood);
        WoodTop = new BlockGoldenWood(996).setHardness(0.8f).setLightOpacity(255).setTextureName("etherlegacy:olympianlog_top").setStepSound(Block.soundTypeWood).setUnlocalizedName("item09");
        GreenApple = new BlockAplleBush(559).setHardness(0.1f).setTextureName("etherlegacy:apllebush").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item11");
        BlackBerry = new BlockBerryBush(991).setHardness(0.1f).setTextureName("etherlegacy:berrybush").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item12");
        Orange = new BlockOrangeBush(992).setHardness(0.1f).setTextureName("etherlegacy:orangebush").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item13");
        BlackFlower = new BlockEtherFlowers(890).setHardness(0.1f).setTextureName("etherlegacy:darkflower").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item14");
        FireFlower = new BlockFireFlower(645).setHardness(0.1f).setTextureName("etherlegacy:fireflower").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item15");
        FireEssence = new ItemFirePowder(847).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("etherlegacy:firepowder").setUnlocalizedName("item16");
        Violet = new BlockEtherFlowers(892).setHardness(0.1f).setTextureName("etherlegacy:purpleflower").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item17");
        OblivionCutie = new ItemFood(3, 2.0f, true).setCreativeTab(CreativeTabs.tabFood).setTextureName("etherlegacy:ethercutie").setUnlocalizedName("item18");
        OlimpyanSapling = new OlimpyanSapling(575).setHardness(0.0f).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("etherlegacy:ethersapling").setStepSound(net.minecraft.block.Block.soundTypeGrass).setUnlocalizedName("item19");
        BlueTorch = new BlueTorch(576).setHardness(0.0f).setCreativeTab(CreativeTabs.tabDecorations).setTextureName("etherlegacy:ethertorch").setLightLevel(1.0f).setStepSound(Block.soundTypeWood).setUnlocalizedName("item20");
        ItemStickWhite = new ItemOlympian(539).setTextureName("etherlegacy:etherstick").setUnlocalizedName("item21");
        Cloud = new BlockCloud(621, 0).setHardness(0.1f).setCreativeTab(CreativeTabs.tabBlock).setTextureName("etherlegacy:cloud").setStepSound(Block.soundTypeSnow).setUnlocalizedName("item22");
        DungeonStone = new MultiTextureBlock(800, 0).setHardness(80.0f).setLightOpacity(255).setTextureName("etherlegacy:dungeonstone").setUnlocalizedName("item23");
        TopazBlock = new OlympianBlocks(970, 16).setHardness(3.0f).setLightOpacity(255).setTextureName("etherlegacy:topazblock").setUnlocalizedName("item24");
        EglantineBlock = new OlympianBlocks(971, 16).setHardness(3.0f).setLightOpacity(255).setTextureName("etherlegacy:eglantineblock").setUnlocalizedName("item25");
        AmethystBlock = new OlympianBlocks(972, 16).setHardness(3.0f).setLightOpacity(255).setTextureName("etherlegacy:amethystblock").setUnlocalizedName("item26");
        DungeonStone2 = new OlympianBlocks(777, 0).setHardness(3.0f).setLightOpacity(255).setTextureName("etherlegacy:icestone_top").setUnlocalizedName("item27");
        WithePlankFence = new BlockEtherFence(999, "etherplank", Material.wood).setHardness(1.0f).setLightOpacity(255).setTextureName("etherlegacy:etherfence_1").setStepSound(Block.soundTypeWood).setLightOpacity(0).setUnlocalizedName("item28");
        IceStoneFence = new BlockEtherFence(998, "holystone", Material.rock).setHardness(1.0f).setLightOpacity(255).setTextureName("etherlegacy:etherfence_2").setStepSound(Block.soundTypeStone).setLightOpacity(0).setUnlocalizedName("item29");
        ItemAppleSeeds = new ItemOlympian(880).setTextureName("etherlegacy:seeds").setUnlocalizedName("item30");
        proxy = new CommonProxyOlympian();
        dimension = 4;
    }
}

