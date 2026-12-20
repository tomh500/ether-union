package top.luotiany1.ether.reborn.client;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.client.Minecraft;
import top.luotiany1.ether.WingsNetwork;
import top.luotiany1.ether.legacy.entity.EtherFly;

public final class MountKeys {
    private boolean lastJump;
    private int ticks;
    @SubscribeEvent public void tick(TickEvent.ClientTickEvent event) {
        Minecraft game = Minecraft.getMinecraft();
        if (event.phase != TickEvent.Phase.END || game.thePlayer == null) return;
        if (!(game.thePlayer.ridingEntity instanceof EtherFly)) {
            lastJump = false;
            return;
        }
        boolean jump = game.thePlayer.movementInput.jump;
        ((EtherFly)game.thePlayer.ridingEntity).setRiderJump(jump);
        if (jump != lastJump || ++ticks % 20 == 0)
            WingsNetwork.CHANNEL.sendToServer(new WingsNetwork.RiderInput(jump));
        lastJump = jump;
    }
}
