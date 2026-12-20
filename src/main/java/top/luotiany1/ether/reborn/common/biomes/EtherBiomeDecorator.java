package top.luotiany1.ether.reborn.common.biomes;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import cpw.mods.fml.common.eventhandler.Event;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public class EtherBiomeDecorator
extends BiomeDecorator {
    public World currentWorld;
    public Random randomGenerator;
    public int chunk_X;
    public int chunk_Z;
    public WorldGenerator tallGrass = new WorldGenFlowers(BlockManager.etherTallGrass);
    public WorldGenerator EtherMushroom;
    public WorldGenerator Violet;
    public WorldGenerator WhiteTree;
    public int firesPerChunk;
    public int treesPerChunk;

    public EtherBiomeDecorator(BiomeGenBase par1BiomeGenBase) {
        this.flowersPerChunk = 4;
        this.treesPerChunk = 20;
        this.firesPerChunk = 9;
    }

    public void decorate(World par1World, Random par2Random, int par3, int par4) {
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
            this.Violet.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
        }
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            var3 = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            var4 = this.randomGenerator.nextInt(61);
            var7 = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            this.tallGrass.generate(this.currentWorld, this.randomGenerator, var3, var4, var7);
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
}

