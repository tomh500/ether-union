package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class CommonProxyOlympian
implements IGuiHandler {
    public void RegisterRendersinfo() {
    }

    public void init() {
        this.RegisterRendersinfo();
    }

    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return null;
    }

    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return null;
    }

    public void registerSounds() {
    }

    public void registerJumpCatcher() {
    }

    public void registerRenderThings() {
    }

    public void RegisterRenders() {
    }
}

