package top.luotiany1.ether.reborn.client;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.client.Minecraft;
import top.luotiany1.ether.reborn.AOM;

public final class PseudoNetherMist {
    public static net.minecraft.util.IIcon cloud;
    @SubscribeEvent public void textures(net.minecraftforge.client.event.TextureStitchEvent.Pre event) {
        if (event.map.getTextureType() == 0) cloud = event.map.registerIcon("ether:miasma");
    }
    private boolean active() {
        Minecraft game = Minecraft.getMinecraft();
        return game.theWorld != null && game.theWorld.provider.dimensionId == AOM.netherID;
    }

    @SubscribeEvent public void tick(TickEvent.ClientTickEvent event) {
        Minecraft game = Minecraft.getMinecraft();
        if (event.phase != TickEvent.Phase.END || !active() || game.thePlayer == null ||
            game.gameSettings.particleSetting == 2 || game.theWorld.getTotalWorldTime() % 3 != 0) return;
        java.util.Random random = game.theWorld.rand;
        for (int i = 0; i < (game.gameSettings.particleSetting == 0 ? 5 : 2); i++) {
            double x = game.thePlayer.posX + (random.nextDouble() - 0.5) * 30;
            double z = game.thePlayer.posZ + (random.nextDouble() - 0.5) * 30;
            int bx = net.minecraft.util.MathHelper.floor_double(x);
            int bz = net.minecraft.util.MathHelper.floor_double(z);
            int top = Math.min(125, (int)game.thePlayer.posY + 4);
            for (int y = top; y > Math.max(1, top - 14); y--) {
                if (!game.theWorld.isAirBlock(bx, y, bz) || !game.theWorld.getBlock(bx, y - 1, bz).getMaterial().isSolid()) continue;
                game.effectRenderer.addEffect(new GroundMiasmaFX(game.theWorld, x, y + 0.7, z));
                break;
            }
        }
    }
}
