package top.luotiany1.ether.cognition;

import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.*;
import cpw.mods.fml.relauncher.Side;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import top.luotiany1.ether.reborn.AOM;

public final class CognitionNetwork {
    public static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("ethercognition");

    public static void init() { CHANNEL.registerMessage(Handler.class, Status.class, 0, Side.CLIENT); }

    public static void sync(EntityPlayerMP player, CognitionState state, boolean affected, int flash) {
        CHANNEL.sendTo(new Status(state, affected, flash), player);
    }

    public static final class Status implements IMessage {
        public boolean enabled, distortions, entered, locked;
        public int corruption, resistance, cap, flash;
        public long mask;
        public Status() {}
        public Status(CognitionState state, boolean affected, int flash) {
            enabled = CognitionConfig.enabled;
            distortions = affected && CognitionConfig.clientDistortions;
            entered = state.entered;
            locked = state.witherLocked;
            corruption = state.corruption;
            resistance = state.resistance;
            cap = state.resistanceCap;
            mask = affected ? state.mask() : 0;
            this.flash = flash;
        }
        @Override public void fromBytes(ByteBuf buf) {
            enabled = buf.readBoolean(); distortions = buf.readBoolean();
            entered = buf.readBoolean(); locked = buf.readBoolean();
            corruption = buf.readInt(); resistance = buf.readInt(); cap = buf.readInt();
            mask = buf.readLong(); flash = buf.readInt();
        }
        @Override public void toBytes(ByteBuf buf) {
            buf.writeBoolean(enabled); buf.writeBoolean(distortions);
            buf.writeBoolean(entered); buf.writeBoolean(locked);
            buf.writeInt(corruption); buf.writeInt(resistance); buf.writeInt(cap);
            buf.writeLong(mask); buf.writeInt(flash);
        }
    }

    public static final class Handler implements IMessageHandler<Status, IMessage> {
        @Override public IMessage onMessage(Status message, MessageContext context) {
            AOM.proxy.receiveCognition(message);
            return null;
        }
    }
}
