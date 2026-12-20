package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.EtherGenClouds;
import top.luotiany1.ether.legacy.dimension.EtherGenMinable;
import top.luotiany1.ether.legacy.dimension.FloatingCastle;
import top.luotiany1.ether.legacy.dimension.WorldGenEtherBigTrees;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSand;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.SpawnerAnimals;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.MapGenCaves;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public class ChunkProviderOlympian
implements IChunkProvider {
    private BiomeGenBase[] biomesForGeneration;
    public static int gumCount;
    private Random random;
    private NoiseGeneratorOctaves noiseGenerator1;
    private NoiseGeneratorOctaves noiseGenerator2;
    private NoiseGeneratorOctaves noiseGenerator3;
    private NoiseGeneratorOctaves noiseGenerator4;
    private NoiseGeneratorOctaves noiseGenerator5;
    public NoiseGeneratorOctaves noiseGenerator6;
    public NoiseGeneratorOctaves noiseGenerator7;
    public NoiseGeneratorOctaves noiseGenerator8;
    private World worldObj;
    private double[] field_28080_q;
    private double[] field_28079_r = new double[256];
    private double[] field_28078_s = new double[256];
    private double[] field_28077_t = new double[256];
    private MapGenCaves mapGenCaves = new MapGenCaves();
    private Chunk[] field_28075_v;
    double[] field_28093_d;
    double[] field_28092_e;
    double[] field_28091_f;
    double[] field_28090_g;
    double[] field_28089_h;
    int[][] field_28088_i = new int[32][32];
    private double[] field_28074_w;
    public Block topAetherBlock;
    public Block fillerAetherBlock;

    public ChunkProviderOlympian(World world, long l) {
        this.worldObj = world;
        this.random = new Random(l);
        this.noiseGenerator1 = new NoiseGeneratorOctaves(this.random, 16);
        this.noiseGenerator2 = new NoiseGeneratorOctaves(this.random, 16);
        this.noiseGenerator3 = new NoiseGeneratorOctaves(this.random, 8);
        this.noiseGenerator4 = new NoiseGeneratorOctaves(this.random, 4);
        this.noiseGenerator5 = new NoiseGeneratorOctaves(this.random, 4);
        this.noiseGenerator6 = new NoiseGeneratorOctaves(this.random, 10);
        this.noiseGenerator7 = new NoiseGeneratorOctaves(this.random, 16);
        this.noiseGenerator8 = new NoiseGeneratorOctaves(this.random, 8);
    }

    public void func_28071_a(int i, int j, Block[] abyte0) {
        int byte0 = 2;
        int k = byte0 + 1;
        int byte1 = 33;
        int l = byte0 + 1;
        this.field_28080_q = this.func_28073_a(this.field_28080_q, i * byte0, 0, j * byte0, k, byte1, l);
        for (int i1 = 0; i1 < byte0; ++i1) {
            for (int j1 = 0; j1 < byte0; ++j1) {
                for (int k1 = 0; k1 < 32; ++k1) {
                    double d = 0.25;
                    double d1 = this.field_28080_q[((i1 + 0) * l + (j1 + 0)) * byte1 + (k1 + 0)];
                    double d2 = this.field_28080_q[((i1 + 0) * l + (j1 + 1)) * byte1 + (k1 + 0)];
                    double d3 = this.field_28080_q[((i1 + 1) * l + (j1 + 0)) * byte1 + (k1 + 0)];
                    double d4 = this.field_28080_q[((i1 + 1) * l + (j1 + 1)) * byte1 + (k1 + 0)];
                    double d5 = (this.field_28080_q[((i1 + 0) * l + (j1 + 0)) * byte1 + (k1 + 1)] - d1) * d;
                    double d6 = (this.field_28080_q[((i1 + 0) * l + (j1 + 1)) * byte1 + (k1 + 1)] - d2) * d;
                    double d7 = (this.field_28080_q[((i1 + 1) * l + (j1 + 0)) * byte1 + (k1 + 1)] - d3) * d;
                    double d8 = (this.field_28080_q[((i1 + 1) * l + (j1 + 1)) * byte1 + (k1 + 1)] - d4) * d;
                    for (int l1 = 0; l1 < 4; ++l1) {
                        double d9 = 0.125;
                        double d10 = d1;
                        double d11 = d2;
                        double d12 = (d3 - d1) * d9;
                        double d13 = (d4 - d2) * d9;
                        for (int i2 = 0; i2 < 8; ++i2) {
                            int j2 = i2 + i1 * 8 << 11 | 0 + j1 * 8 << 7 | k1 * 4 + l1;
                            int c = 128;
                            double d14 = 0.125;
                            double d15 = d10;
                            double d16 = (d11 - d10) * d14;
                            for (int k2 = 0; k2 < 8; ++k2) {
                                Block l2 = null;
                                if (d15 > 0.0) {
                                    l2 = mod_olympian.HolyStone;
                                }
                                abyte0[j2] = l2;
                                j2 += c;
                                d15 += d16;
                            }
                            d10 += d12;
                            d11 += d13;
                        }
                        d1 += d5;
                        d2 += d6;
                        d3 += d7;
                        d4 += d8;
                    }
                }
            }
        }
    }

    public void func_28072_a(int i, int j, Block[] abyte0) {
        double d = 0.03125;
        this.field_28079_r = this.noiseGenerator4.generateNoiseOctaves(this.field_28079_r, i * 16, j * 16, 0, 16, 16, 1, d, d, 1.0);
        this.field_28078_s = this.noiseGenerator4.generateNoiseOctaves(this.field_28078_s, i * 16, 109, j * 16, 16, 1, 16, d, 1.0, d);
        this.field_28077_t = this.noiseGenerator5.generateNoiseOctaves(this.field_28077_t, i * 16, j * 16, 0, 16, 16, 1, d * 2.0, d * 2.0, d * 2.0);
        for (int k = 0; k < 16; ++k) {
            for (int l = 0; l < 16; ++l) {
                int i1 = (int)(this.field_28077_t[k + l * 16] / 3.0 + 3.0 + this.random.nextDouble() * 0.25);
                int j1 = -1;
                this.topAetherBlock = mod_olympian.OlympianGrass;
                this.fillerAetherBlock = mod_olympian.DarkDirt;
                Block byte0 = this.topAetherBlock;
                Block byte1 = this.fillerAetherBlock;
                Block byte2 = mod_olympian.HolyStone;
                for (int k1 = 127; k1 >= 0; --k1) {
                    int l1 = (l * 16 + k) * 128 + k1;
                    Block byte3 = abyte0[l1];
                    if (byte3 == null || byte3 == Blocks.air) {
                        j1 = -1;
                        continue;
                    }
                    if (byte3 != byte2) continue;
                    if (j1 == -1) {
                        if (i1 <= 0) {
                            byte0 = null;
                            byte1 = byte2;
                        }
                        j1 = i1;
                        if (k1 >= 0) {
                            abyte0[l1] = byte0;
                            continue;
                        }
                        abyte0[l1] = byte1;
                        continue;
                    }
                    if (j1 <= 0) continue;
                    --j1;
                    abyte0[l1] = byte1;
                }
            }
        }
    }

    private double[] func_28073_a(double[] ad, int i, int j, int k, int l, int i1, int j1) {
        if (ad == null) {
            ad = new double[l * i1 * j1];
        }
        double d = 684.412;
        double d1 = 684.412;
        this.field_28090_g = this.noiseGenerator6.generateNoiseOctaves(this.field_28090_g, i, k, l, j1, 1.121, 1.121, 0.5);
        this.field_28089_h = this.noiseGenerator7.generateNoiseOctaves(this.field_28089_h, i, k, l, j1, 200.0, 200.0, 0.5);
        this.field_28093_d = this.noiseGenerator3.generateNoiseOctaves(this.field_28093_d, i, j, k, l, i1, j1, (d *= 2.0) / 80.0, d1 / 160.0, d / 80.0);
        this.field_28092_e = this.noiseGenerator1.generateNoiseOctaves(this.field_28092_e, i, j, k, l, i1, j1, d, d1, d);
        this.field_28091_f = this.noiseGenerator2.generateNoiseOctaves(this.field_28091_f, i, j, k, l, i1, j1, d, d1, d);
        int k1 = 0;
        int l1 = 0;
        int i2 = 16 / l;
        for (int j2 = 0; j2 < l; ++j2) {
            int k2 = j2 * i2 + i2 / 2;
            for (int l2 = 0; l2 < j1; ++l2) {
                double d4;
                int i3 = l2 * i2 + i2 / 2;
                double d2 = 1.0;
                d2 *= d2;
                d2 *= d2;
                d2 = 1.0 - d2;
                double d3 = (this.field_28090_g[l1] + 256.0) / 512.0;
                if ((d3 *= d2) > 1.0) {
                    d3 = 1.0;
                }
                if ((d4 = this.field_28089_h[l1] / 8000.0) < 0.0) {
                    d4 = -d4 * 0.3;
                }
                if ((d4 = d4 * 3.0 - 2.0) > 1.0) {
                    d4 = 1.0;
                }
                d4 /= 8.0;
                d4 = 0.0;
                if (d3 < 0.0) {
                    d3 = 0.0;
                }
                d3 += 0.5;
                d4 = d4 * (double)i1 / 16.0;
                ++l1;
                double d5 = (double)i1 / 2.0;
                for (int j3 = 0; j3 < i1; ++j3) {
                    double d6 = 0.0;
                    double d7 = ((double)j3 - d5) * 8.0 / d3;
                    if (d7 < 0.0) {
                        d7 *= -1.0;
                    }
                    double d8 = this.field_28092_e[k1] / 512.0;
                    double d9 = this.field_28091_f[k1] / 512.0;
                    double d10 = (this.field_28093_d[k1] / 10.0 + 1.0) / 2.0;
                    d6 = d10 < 0.0 ? d8 : (d10 > 1.0 ? d9 : d8 + (d9 - d8) * d10);
                    d6 -= 8.0;
                    int k3 = 32;
                    if (j3 > i1 - k3) {
                        double d11 = (float)(j3 - (i1 - k3)) / ((float)k3 - 1.0f);
                        d6 = d6 * (1.0 - d11) + -30.0 * d11;
                    }
                    if (j3 < (k3 = 8)) {
                        double d12 = (float)(k3 - j3) / ((float)k3 - 1.0f);
                        d6 = d6 * (1.0 - d12) + -30.0 * d12;
                    }
                    ad[k1] = d6;
                    ++k1;
                }
            }
        }
        return ad;
    }

    public void populate(IChunkProvider par1IChunkProvider, int par2, int par3) {
        BlockSand.fallInstantly = true;
        BiomeGenBase biomegenbase = this.worldObj.getWorldChunkManager().getBiomeGenAt(par2 + 16, par3 + 16);
        int var4 = par2 * 16;
        int var5 = par3 * 16;
        BiomeGenBase var6 = this.worldObj.getBiomeGenForCoords(var4 + 16, var5 + 16);
        this.random.setSeed(this.worldObj.getSeed());
        long var7 = this.random.nextLong() / 2L * 2L + 1L;
        long var9 = this.random.nextLong() / 2L * 2L + 1L;
        this.random.setSeed((long)par2 * var7 + (long)par3 * var9 ^ this.worldObj.getSeed());
        boolean var11 = false;
        WorldGenEtherBigTrees tree1 = new WorldGenEtherBigTrees();
        for (int x = 0; x < 1; ++x) {
            int Xcoord = var4 + this.random.nextInt(16);
            int Zcoord = var5 + this.random.nextInt(16);
            int i = this.worldObj.getHeightValue(Xcoord, Zcoord);
            tree1.generate(this.worldObj, this.random, Xcoord, i, Zcoord);
        }
        if (this.random.nextInt(13) == 0) {
            int l3 = var4 + this.random.nextInt(16);
            int l7 = this.random.nextInt(120) + 32;
            int l12 = var5 + this.random.nextInt(16);
            new EtherGenClouds(Legacy.id(mod_olympian.Cloud), 1, 8, false).generate(this.worldObj, this.random, l3, l7, l12);
        }
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        boolean doGen = TerrainGen.populate((IChunkProvider)par1IChunkProvider, (World)this.worldObj, (Random)this.random, (int)par2, (int)par3, (boolean)false, (PopulateChunkEvent.Populate.EventType)PopulateChunkEvent.Populate.EventType.DUNGEON);
        for (int attempt = 0; doGen && attempt < 8; ++attempt) {
            int l3 = var4 + this.random.nextInt(16);
            int l7 = this.random.nextInt(120) + 32;
            int l12 = var5 + this.random.nextInt(16);
            new FloatingCastle().generate(this.worldObj, this.random, l3, l7, l12);
        }
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        int k = par2 * 16;
        int l = par3 * 16;
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        if (this.random.nextInt(50) == 0) {
            int k3 = k + this.random.nextInt(16);
            int k7 = this.random.nextInt(32) + 96;
            int k12 = l + this.random.nextInt(16);
            new EtherGenClouds(Legacy.id(mod_olympian.Cloud), 2, 4, false).generate(this.worldObj, this.random, k3, k7, k12);
        }
        if (this.random.nextInt(7) == 0) {
            int i4 = k + this.random.nextInt(16);
            int i8 = this.random.nextInt(64) + 32;
            int i13 = l + this.random.nextInt(16);
            new EtherGenClouds(Legacy.id(mod_olympian.Cloud), 0, 16, false).generate(this.worldObj, this.random, i4, i8, i13);
        }
        if (this.random.nextInt(50) == 0) {
            int j4 = k + this.random.nextInt(16);
            int j8 = this.random.nextInt(32);
            int j13 = l + this.random.nextInt(16);
            new EtherGenClouds(Legacy.id(mod_olympian.Cloud), 0, 64, true).generate(this.worldObj, this.random, j4, j8, j13);
        }
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        EtherGenMinable EtherGenMinable2 = new EtherGenMinable(Legacy.id(mod_olympian.AgathaOre), 13);
        EtherGenMinable2 = new EtherGenMinable(Legacy.id(mod_olympian.EglantineOre), 13);
        EtherGenMinable2 = new EtherGenMinable(Legacy.id(mod_olympian.SapphireOre), 13);
        EtherGenMinable2 = new EtherGenMinable(Legacy.id(mod_olympian.AmethystOre), 13);
        EtherGenMinable2 = new EtherGenMinable(Legacy.id(mod_olympian.RubyOre), 13);
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        SpawnerAnimals.performWorldGenSpawning((World)this.worldObj, (BiomeGenBase)biomegenbase, (int)(par2 + 8), (int)(par3 + 8), (int)16, (int)16, (Random)this.random);
        biomegenbase.decorate(this.worldObj, this.random, var4, var5);
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post(par1IChunkProvider, this.worldObj, this.random, par2, par3, false));
        var4 += 8;
        var5 += 8;
        for (int var12 = 0; var12 < 16; ++var12) {
            for (int var13 = 0; var13 < 16; ++var13) {
                int var14 = this.worldObj.getPrecipitationHeight(var4 + var12, var5 + var13);
                if (this.worldObj.isBlockFreezable(var12 + var4, var14 - 1, var13 + var5)) {
                    Legacy.setBlock(this.worldObj, var12 + var4, var14 - 1, var13 + var5, Legacy.id(Blocks.ice));
                }
                if (!this.worldObj.canSnowAt(var12 + var4, var14, var13 + var5, true)) continue;
                Legacy.setBlock(this.worldObj, var12 + var4, var14, var13 + var5, Legacy.id(Blocks.snow_layer));
            }
        }
        BlockSand.fallInstantly = false;
    }

    public Chunk provideChunk(int i, int j) {
        this.random.setSeed((long)i * 341873128712L + (long)j * 132897987541L);
        Block[] abyte0 = new Block[32768];
        this.func_28071_a(i, j, abyte0);
        this.func_28072_a(i, j, abyte0);
        Block[] blocks = new Block[65536];
        for (int column = 0; column < 256; column++)
            System.arraycopy(abyte0, column * 128, blocks, column * 256, 128);
        this.mapGenCaves.generate((IChunkProvider)this, this.worldObj, i, j, blocks);
        Chunk chunk = new Chunk(this.worldObj, blocks, new byte[blocks.length], i, j);
        java.util.Arrays.fill(chunk.getBiomeArray(), (byte)mod_olympian.Ether.biomeID);
        chunk.generateSkylightMap();
        return chunk;
    }

    public ChunkPosition findClosestStructure(World world, String s, int i, int j, int k) {
        return null;
    }

    public boolean saveChunks(boolean par1, IProgressUpdate par2IProgressUpdate) {
        return true;
    }

    public boolean canSave() {
        return true;
    }

    public String makeString() {
        return "RandomLevelSource";
    }

    public List getPossibleCreatures(EnumCreatureType par1EnumCreatureType, int par2, int par3, int par4) {
        BiomeGenBase biomegenbase = this.worldObj.getBiomeGenForCoords(par2, par4);
        return biomegenbase == null ? null : biomegenbase.getSpawnableList(par1EnumCreatureType);
    }

    public boolean unloadQueuedChunks() {
        return false;
    }

    public int getLoadedChunkCount() {
        return 0;
    }

    public void recreateStructures(int i, int j) {
    }

    public void saveExtraData() {
    }

    public boolean chunkExists(int i, int j) {
        return true;
    }

    public Chunk loadChunk(int i, int j) {
        return provideChunk(i, j);
    }
}

