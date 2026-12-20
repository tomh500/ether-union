package top.luotiany1.ether;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.*;
import cpw.mods.fml.relauncher.Side;
import io.netty.buffer.ByteBuf;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.entity.player.EntityPlayerMP;
import top.luotiany1.ether.reborn.AOM;

public final class WingsNetwork {
    public static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("etherunion");
    private static final ConcurrentLinkedQueue<EntityPlayerMP> pending = new ConcurrentLinkedQueue<EntityPlayerMP>();
    private static final ConcurrentLinkedQueue<RiderInput> riderInputs = new ConcurrentLinkedQueue<RiderInput>();

    public static void init() {
        CHANNEL.registerMessage(OpenHandler.class, OpenInventory.class, 0, Side.SERVER);
        CHANNEL.registerMessage(RiderHandler.class, RiderInput.class, 1, Side.SERVER);
        FMLCommonHandler.instance().bus().register(new WingsNetwork());
    }

    public static final class OpenInventory implements IMessage {
        @Override public void fromBytes(ByteBuf buffer) {}
        @Override public void toBytes(ByteBuf buffer) {}
    }

    public static final class OpenHandler implements IMessageHandler<OpenInventory, IMessage> {
        @Override public IMessage onMessage(OpenInventory message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().playerEntity;
            if (!pending.contains(player)) pending.offer(player);
            return null;
        }
    }

    public static final class RiderInput implements IMessage {
        private boolean jump;
        private EntityPlayerMP player;
        public RiderInput() {}
        public RiderInput(boolean jump) { this.jump = jump; }
        @Override public void fromBytes(ByteBuf buffer) { jump = buffer.readBoolean(); }
        @Override public void toBytes(ByteBuf buffer) { buffer.writeBoolean(jump); }
    }

    public static final class RiderHandler implements IMessageHandler<RiderInput, IMessage> {
        @Override public IMessage onMessage(RiderInput message, MessageContext context) {
            message.player = context.getServerHandler().playerEntity;
            riderInputs.offer(message);
            return null;
        }
    }

    @SubscribeEvent public void tick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        RiderInput input;
        while ((input = riderInputs.poll()) != null) {
            if (input.player.ridingEntity instanceof top.luotiany1.ether.legacy.entity.EtherFly)
                ((top.luotiany1.ether.legacy.entity.EtherFly)input.player.ridingEntity).setRiderJump(input.jump);
        }
        EntityPlayerMP player;
        while ((player = pending.poll()) != null) {
            if (player.isDead || !player.playerNetServerHandler.netManager.isChannelOpen()) continue;
            player.openGui(AOM.instance, AOM.GUI_CUSTOM_INV, player.worldObj,
                (int)player.posX, (int)player.posY, (int)player.posZ);
        }
    }
}
