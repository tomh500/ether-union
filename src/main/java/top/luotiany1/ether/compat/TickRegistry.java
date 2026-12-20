package top.luotiany1.ether.compat;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import java.util.EnumSet;
public final class TickRegistry {
    private final ITickHandler handler;
    private TickRegistry(ITickHandler handler) { this.handler = handler; }
    public static void registerTickHandler(ITickHandler handler, Side side) {
        FMLCommonHandler.instance().bus().register(new TickRegistry(handler));
    }
    @SubscribeEvent public void client(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && handler.ticks().contains(TickType.CLIENT))
            handler.tickEnd(EnumSet.of(TickType.CLIENT));
    }
}
