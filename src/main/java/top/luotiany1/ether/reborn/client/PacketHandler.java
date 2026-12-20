package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.common.items.ItemWings;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import cpw.mods.fml.common.network.internal.FMLProxyPacket;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;

@ChannelHandler.Sharable
public class PacketHandler
extends SimpleChannelInboundHandler<FMLProxyPacket> {
    EntityPlayer player;

    protected void channelRead0(ChannelHandlerContext ctx, FMLProxyPacket packet) throws Exception {
        MinecraftServer server = MinecraftServer.getServer();
        Item item = ((EntityPlayer)server.getEntityWorld().playerEntities.toArray()[packet.payload().readInt()]).getCurrentEquippedItem().getItem();
        if (item instanceof ItemWings) {
            ItemWings lance = (ItemWings)item;
            if (!packet.channel().equals("lanceHitEntity")) {
                if (packet.channel().equals("lanceHitValue")) {
                    float value = packet.payload().readFloat();
                } else if (packet.channel().equals("lanceIsForward")) {
                    // empty if block
                }
            }
        }
    }

    @SubscribeEvent
    public void onClientPacket(FMLNetworkEvent.ClientCustomPacketEvent event) {
    }
}

