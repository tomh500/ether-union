package top.luotiany1.ether.legacy.dimension;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.legacy.dimension.ChunkProviderOlympian;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.chunk.IChunkProvider;

public class WorldProviderOlympian
extends WorldProvider {
    public void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChunkManagerHell(mod_olympian.Ether, 0.8f);
        this.hasNoSky = false;
    }

    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderOlympian(this.worldObj, this.worldObj.getSeed());
    }

    @SideOnly(value=Side.CLIENT)
    public float getStarBrightness(float par1) {
        return 1.0f;
    }

    public boolean canRespawnHere() {
        return false;
    }

    public double getHorizon() {
        return 1.0;
    }

    public boolean darkenSkyDuringRain() {
        return false;
    }

    public float getCloudHeight() {
        return 8.0f;
    }

    public boolean isDaytime() {
        return false;
    }

    public Vec3 getFogColor(float f, float f1) {
        int i = 2288791;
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

    public boolean canCoordinateBeSpawn(int i, int j) {
        int k = Legacy.id(this.worldObj.getTopBlock(i, j));
        if (k == 0) {
            return false;
        }
        return Legacy.block(k).getMaterial().isSolid();
    }

    public int getRespawnDimension(EntityPlayerMP player) {
        return 0;
    }

    public String getDimensionName() {
        return "The Ether";
    }
}

