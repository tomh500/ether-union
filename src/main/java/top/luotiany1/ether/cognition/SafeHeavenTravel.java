package top.luotiany1.ether.cognition;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.util.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraftforge.common.DimensionManager;

/** Probe at most one chunk per tick; never teleport until a safe landing has been verified. */
public final class SafeHeavenTravel {
    private static final Map<EntityPlayerMP, Search> searches = new LinkedHashMap<EntityPlayerMP, Search>();
    private static final class Search {
        final int dimension, originX, originZ;
        final List<int[]> chunks = new ArrayList<int[]>();
        int cursor;
        Search(EntityPlayerMP player, int dimension) {
            this.dimension = dimension;
            originX = MathHelper.floor_double(player.posX);
            originZ = MathHelper.floor_double(player.posZ);
            int cx = originX >> 4, cz = originZ >> 4;
            for (int radius = 0; radius <= 8; radius++)
                for (int dx = -radius; dx <= radius; dx++) for (int dz = -radius; dz <= radius; dz++)
                    if (Math.max(Math.abs(dx), Math.abs(dz)) == radius) chunks.add(new int[]{cx + dx, cz + dz});
        }
    }

    public static void request(EntityPlayerMP player) {
        if (searches.containsKey(player)) return;
        for (int id : CognitionConfig.heavenDimensions) {
            if (!DimensionManager.isDimensionRegistered(id)) continue;
            searches.put(player, new Search(player, id));
            player.addChatMessage(new ChatComponentTranslation("ether.cognition.travel.search"));
            return;
        }
        CognitionContent.positiveBuff(player);
    }

    @SubscribeEvent public void tick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Iterator<Map.Entry<EntityPlayerMP, Search>> iterator = searches.entrySet().iterator();
        int budget = 2;
        while (iterator.hasNext() && budget-- > 0) {
            Map.Entry<EntityPlayerMP, Search> entry = iterator.next();
            EntityPlayerMP player = entry.getKey();
            Search search = entry.getValue();
            if (!CognitionConfig.enabled || !player.isEntityAlive() || player.dimension != -1
                || player.playerNetServerHandler == null || !player.playerNetServerHandler.netManager.isChannelOpen()) {
                iterator.remove();
                continue;
            }
            if (DimensionManager.getWorld(search.dimension) == null) DimensionManager.initDimension(search.dimension);
            final WorldServer world = DimensionManager.getWorld(search.dimension);
            int[] chunk = search.chunks.get(search.cursor++);
            world.getChunkFromChunkCoords(chunk[0], chunk[1]);
            double[] landing = findLanding(world, chunk[0], chunk[1], search.originX, search.originZ);
            if (landing != null) {
                player.mcServer.getConfigurationManager().transferPlayerToDimension(player, search.dimension, new Teleporter(world) {
                    @Override public void placeInPortal(Entity entity, double x, double y, double z, float yaw) {}
                });
                player.fallDistance = 0;
                player.playerNetServerHandler.setPlayerLocation(landing[0], landing[1], landing[2], player.rotationYaw, player.rotationPitch);
                player.addChatMessage(new ChatComponentTranslation("ether.cognition.travel.success"));
                iterator.remove();
            } else if (search.cursor >= search.chunks.size()) {
                player.addChatMessage(new ChatComponentTranslation("ether.cognition.travel.failed"));
                CognitionContent.positiveBuff(player);
                iterator.remove();
            }
        }
    }

    public static double[] findLanding(WorldServer world, int chunkX, int chunkZ, int originX, int originZ) {
        int nearestX = Math.max(chunkX * 16 + 1, Math.min(chunkX * 16 + 14, originX));
        int nearestZ = Math.max(chunkZ * 16 + 1, Math.min(chunkZ * 16 + 14, originZ));
        for (int probe = 0; probe < 10; probe++) {
            int x = probe == 0 ? nearestX : chunkX * 16 + 2 + (probe - 1) % 3 * 5;
            int z = probe == 0 ? nearestZ : chunkZ * 16 + 2 + (probe - 1) / 3 * 5;
            for (int y = world.getActualHeight() - 3; y >= 3; y--) {
                if (!CognitionSystem.safeFeet(world, x + .5, y, z + .5)) continue;
                boolean safe = true;
                for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++)
                    if (!CognitionSystem.safeFeet(world, x + dx + .5, y, z + dz + .5)) safe = false;
                if (safe) return new double[]{x + .5, y, z + .5};
            }
        }
        return null;
    }

    public static void clear() { searches.clear(); }
}
