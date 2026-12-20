package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.EtherGenMinable;
import top.luotiany1.ether.legacy.dimension.WorldGenEtherBigTrees;
import top.luotiany1.ether.legacy.dimension.WorldGenWhiteTree;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.OreGenEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public class OlympianBiomeDecorator
extends BiomeDecorator {
    public World currentWorld;
    public Random randomGenerator;
    public int chunk_X;
    public WorldGenerator sandGen;
    public int chunk_Z;
    public WorldGenerator BlackBerry;
    public WorldGenerator FireFlower;
    public WorldGenerator Orange;
    public WorldGenerator EtherBigTree;
    public WorldGenerator Aqua;
    public WorldGenerator Topaz;
    public WorldGenerator Vulcanus;
    public WorldGenerator Ruby;
    public WorldGenerator DarkDirt;
    public WorldGenerator Axinite;
    public WorldGenerator Ametista;
    public WorldGenerator CanaVerde;
    public WorldGenerator BlackFlowers;
    public WorldGenerator EtherMushroom;
    public WorldGenerator Violet;
    public WorldGenerator WhiteTree;
    public int firesPerChunk;
    public int treesPerChunk;

    public OlympianBiomeDecorator(BiomeGenBase par1BiomeGenBase) {
        super();
        this.Aqua = new EtherGenMinable(Legacy.id(mod_olympian.DarkDirt), 7);
        this.Topaz = new EtherGenMinable(Legacy.id(mod_olympian.TopazOre), 9);
        this.BlackFlowers = new WorldGenFlowers(mod_olympian.BlackFlower);
        this.Violet = new WorldGenFlowers(mod_olympian.Violet);
        this.CanaVerde = new WorldGenFlowers(mod_olympian.GreenApple);
        this.BlackBerry = new WorldGenFlowers(mod_olympian.BlackBerry);
        this.Orange = new WorldGenFlowers(mod_olympian.Orange);
        this.WhiteTree = new WorldGenWhiteTree();
        this.EtherBigTree = new WorldGenEtherBigTrees();
        this.FireFlower = new WorldGenFlowers(mod_olympian.FireFlower);
        this.Vulcanus = new EtherGenMinable(Legacy.id(mod_olympian.SapphireOre), 8);
        this.Axinite = new EtherGenMinable(Legacy.id(mod_olympian.EglantineOre), 7);
        this.Ametista = new EtherGenMinable(Legacy.id(mod_olympian.AmethystOre), 9);
        this.Ruby = new EtherGenMinable(Legacy.id(mod_olympian.RubyOre), 7);
        this.flowersPerChunk = 4;
        this.treesPerChunk = 20;
        this.firesPerChunk = 9;
    }

    public void decorateChunk(World par1World, Random par2Random, BiomeGenBase biome, int par3, int par4) {
        if (this.currentWorld != null) {
            throw new RuntimeException("Already decorating!!");
        }
        this.currentWorld = par1World;
        this.randomGenerator = par2Random;
        this.chunk_X = par3;
        this.chunk_Z = par4;
        this.decorate();
        this.currentWorld = null;
        this.randomGenerator = null;
    }

    protected void decorate() {
        int var7;
        int var4;
        int var2;
        MinecraftForge.EVENT_BUS.post((Event)new DecorateBiomeEvent.Pre(this.currentWorld, this.randomGenerator, this.chunk_X, this.chunk_Z));
        this.generateOres();
        this.generateOres();
        int var3 = 0;
        boolean doGen = TerrainGen.decorate((World)this.currentWorld, (Random)this.randomGenerator, (int)this.chunk_X, (int)this.chunk_Z, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.FLOWERS);
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.CanaVerde.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.Orange.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.BlackBerry.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            if (this.randomGenerator.nextInt(4) == 0) {
                var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            }
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.FireFlower.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.Violet.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.BlackFlowers.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        doGen = TerrainGen.decorate((World)this.currentWorld, (Random)this.randomGenerator, (int)this.chunk_X, (int)this.chunk_Z, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.CACTUS);
        for (var2 = 0; doGen && var2 < this.cactiPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.EtherMushroom.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        doGen = TerrainGen.decorate((World)this.currentWorld, (Random)this.randomGenerator, (int)this.chunk_X, (int)this.chunk_Z, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.CACTUS);
        for (var2 = 0; doGen && var2 < this.cactiPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(128);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.cactusGen.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
    }

    protected void genStandardOre(int par1, WorldGenerator par2WorldGenerator, int par3, int par4) {
        for (int var5 = 0; var5 < par1; ++var5) {
            int var6 = this.chunk_X + this.randomGenerator.nextInt(16);
            int var7 = this.randomGenerator.nextInt(par4 - par3) + par3;
            int var8 = this.chunk_Z + this.randomGenerator.nextInt(16);
            par2WorldGenerator.generate(this.currentWorld, this.randomGenerator, var6, var7, var8);
        }
    }

    protected void generateOres() {
        this.genStandardOre(2, this.Aqua, 0, 128);
        this.genStandardOre(2, this.Vulcanus, 0, 128);
        this.genStandardOre(2, this.Axinite, 0, 128);
        this.genStandardOre(2, this.Ametista, 0, 128);
        this.genStandardOre(2, this.Ruby, 0, 128);
        this.genStandardOre(2, this.Topaz, 0, 128);
        MinecraftForge.ORE_GEN_BUS.post((Event)new OreGenEvent.Post(this.currentWorld, this.randomGenerator, this.chunk_X, this.chunk_Z));
    }
}

