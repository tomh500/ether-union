package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.common.blocks.BlockManager;
import top.luotiany1.ether.reborn.common.dimension.EtherGenMinable;
import top.luotiany1.ether.reborn.common.gen.WorldGenEtherMushroom;
import cpw.mods.fml.common.IWorldGenerator;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public class CustomWorldGenerator
implements IWorldGenerator {
    public int flowersPerChunk;
    public int mushroomPerChunk;

    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
        if (world.provider.dimensionId == top.luotiany1.ether.reborn.AOM.etherID)
            this.generateEther(world, random, chunkX * 16, chunkZ * 16);
        else if (world.provider.dimensionId == top.luotiany1.ether.reborn.AOM.netherID)
            this.generateNether(world, random, chunkX * 16, chunkZ * 16);
    }

    private void generateNether(World world, Random random, int chunkX, int chunkZ) {
    }

    private void generateEther(World world, Random random, int chunkX, int chunkZ) {
        int var2;
        this.flowersPerChunk = 10;
        this.mushroomPerChunk = 5;
        for (int j2 = 0; j2 < 30; ++j2) {
            int xCoord = chunkX + random.nextInt(16);
            int yCoord = random.nextInt(128);
            int zCoord = chunkZ + random.nextInt(16);
            new EtherGenMinable(BlockManager.SapphireOre, 5).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.RubyOre, 4).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.TopazOre, 6).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.EglantineOre, 5).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.AgateOre, 5).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.AmethystOre, 6).generate(world, random, xCoord, yCoord, zCoord);
            new EtherGenMinable(BlockManager.alpheaDirt, 9).generate(world, random, xCoord, yCoord, zCoord);
        }
        boolean doGen = TerrainGen.decorate((World)world, (Random)random, (int)chunkX, (int)chunkZ, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.FLOWERS);
        boolean var3 = false;
        for (var2 = 0; doGen && var2 < this.flowersPerChunk; ++var2) {
            int xCoord = chunkX + random.nextInt(16) + 8;
            int yCoord = random.nextInt(120) + 32;
            int zCoord = chunkZ + random.nextInt(16) + 8;
            new WorldGenFlowers(BlockManager.etherTallGrass).generate(world, random, xCoord, yCoord, zCoord);
            new WorldGenFlowers(BlockManager.etherTallGrass).generate(world, random, xCoord, yCoord, zCoord);
        }
        boolean mushroom = TerrainGen.decorate((World)world, (Random)random, (int)chunkX, (int)chunkZ, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.TREE);
        for (var2 = 0; mushroom && var2 < this.mushroomPerChunk; ++var2) {
            int xCoord = chunkX + random.nextInt(16) + 8;
            int yCoord = random.nextInt(120) + 32;
            int zCoord = chunkZ + random.nextInt(16) + 8;
            new WorldGenEtherMushroom(doGen).generate(world, random, xCoord, yCoord, zCoord);
            new WorldGenEtherMushroom(doGen).generate(world, random, xCoord, yCoord, zCoord);
        }
    }
}

