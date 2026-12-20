package top.luotiany1.ether.reborn.common.dimension;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderHell;

public class WorldProviderNether
extends WorldProvider {
    public void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChunkManagerHell(top.luotiany1.ether.reborn.common.CommonProxy.Nether, 2.0f);
        this.isHellWorld = true;
        this.hasNoSky = true;
    }

    protected void generateLightBrightnessTable() {
        float f = 0.1f;
        for (int i = 0; i <= 15; ++i) {
            float f1 = 1.0f - (float)i / 15.0f;
            this.lightBrightnessTable[i] = (1.0f - f1) / (f1 * 3.0f + 1.0f) * (1.0f - f) + f;
        }
    }

    public IChunkProvider createChunkGenerator() {
        return new PseudoNetherChunks(this.worldObj, this.worldObj.getSeed());
    }

    public boolean isSurfaceWorld() {
        return false;
    }

    public float calculateCelestialAngle(long par1, float par3) {
        return 0.5f;
    }

    public boolean canRespawnHere() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean doesXZShowFog(int par1, int par2) {
        return true;
    }

    public String getDimensionName() {
        return "\u4f2a-\u4e0b\u754c";
    }

}

