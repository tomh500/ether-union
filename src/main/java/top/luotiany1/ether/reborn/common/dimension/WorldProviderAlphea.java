package top.luotiany1.ether.reborn.common.dimension;

import top.luotiany1.ether.reborn.common.CommonProxy;
import top.luotiany1.ether.reborn.common.dimension.ChunkProviderEther;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;

public class WorldProviderAlphea
extends WorldProvider {
    public void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChunkManagerHell(CommonProxy.Ether, 8.0f);
        this.hasNoSky = false;
    }

    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderEther(this.worldObj, this.worldObj.getSeed());
    }

    public String getDimensionName() {
        return "the Ether";
    }

    public boolean canRespawnHere() {
        return false;
    }

    public float getCloudHeight() {
        return 8.0f;
    }

    public Vec3 getFogColor(float f, float f1) {
        int i = 2663347;
        float f2 = MathHelper.cos((float)(f * 3.141593f * 2.0f)) * 2.0f + 0.5f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = (float)(i >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(i >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(i & 0xFF) / 255.0f;
        return Vec3.createVectorHelper((double)(f3 *= f2 * 0.94f + 0.06f), (double)(f4 *= f2 * 0.94f + 0.06f), (double)(f5 *= f2 * 0.91f + 0.09f));
    }

    public boolean renderVoidFog() {
        return false;
    }

    public List canTeleportFromDimension() {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(0);
        list.add(-48);
        return list;
    }

    public float calculateCelestialAngle(long l, float f) {
        return 35.0f;
    }

    public int getRespawnDimension(EntityPlayerMP player) {
        return 0;
    }

    public boolean renderStars() {
        return true;
    }

    public double getHorizon() {
        return 1.0;
    }
}

