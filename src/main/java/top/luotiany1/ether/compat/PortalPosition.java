package top.luotiany1.ether.compat;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.world.Teleporter;
public final class PortalPosition extends ChunkCoordinates {
    public long lastUpdateTime;
    public PortalPosition(Teleporter owner, int x, int y, int z, long time) {
        super(x, y, z);
        lastUpdateTime = time;
    }
}
