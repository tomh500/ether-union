package top.luotiany1.ether.reborn.client;
import top.luotiany1.ether.reborn.common.CommonProxy;
import top.luotiany1.ether.reborn.common.items.ItemManager;
import top.luotiany1.ether.reborn.client.entity.*;
import top.luotiany1.ether.reborn.client.entity.RenderAngelCreeper;
import top.luotiany1.ether.reborn.client.entity.RenderAtlas;
import top.luotiany1.ether.reborn.client.entity.RenderBlue;
import top.luotiany1.ether.reborn.client.entity.RenderDestroyer;
import top.luotiany1.ether.reborn.client.entity.RenderElf;
import top.luotiany1.ether.reborn.client.entity.RenderFlyingPig;
import top.luotiany1.ether.reborn.client.entity.RenderGhasquid;
import top.luotiany1.ether.reborn.client.entity.RenderPurple;
import top.luotiany1.ether.reborn.client.entity.RenderRed;
import top.luotiany1.ether.reborn.client.entity.RenderYellow;
import cpw.mods.fml.client.registry.RenderingRegistry;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderSnowball;
public class ClientProxy extends CommonProxy {
 @Override public void receiveCognition(top.luotiany1.ether.cognition.CognitionNetwork.Status message) {
  top.luotiany1.ether.cognition.client.CognitionClient.receive(message);
 }
 @Override public void registerRenders() {
  super.registerRenders();
  top.luotiany1.ether.cognition.client.CognitionClient cognition = new top.luotiany1.ether.cognition.client.CognitionClient();
  net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(cognition);
  cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(cognition);
  PseudoNetherMist mist = new PseudoNetherMist();
  net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(mist);
  cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(mist);
  cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(new MountKeys());
  if (Boolean.getBoolean("ether.clientSmoke"))
      cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(new ClientSmoke());
  cpw.mods.fml.common.FMLCommonHandler.instance().bus().register(new KeyHandlerCustom());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityGhasquid.class, (Render)new RenderGhasquid());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityElf.class, (Render)new RenderElf());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityElfRed.class, (Render)new RenderRed());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityElfBlue.class, (Render)new RenderBlue());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityElfYellow.class, (Render)new RenderYellow());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityElfPurple.class, (Render)new RenderPurple());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAngelCreeper.class, (Render)new RenderAngelCreeper());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAtlas.class, (Render)new RenderAtlas());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityDestroyer.class, (Render)new RenderDestroyer());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityFlyingPig.class, (Render)new RenderFlyingPig());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityFire.class, (Render)new RenderSnowball(ItemManager.redGem));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityDecomposition.class, (Render)new RenderSnowball(ItemManager.purpleGem));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityPoison.class, (Render)new RenderSnowball(ItemManager.greenGem));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntitySlowness.class, (Render)new RenderSnowball(ItemManager.blueGem));
 }
 @Override public Object getClientGuiElement(int id, net.minecraft.entity.player.EntityPlayer player, net.minecraft.world.World world, int x, int y, int z) {
  if (id == top.luotiany1.ether.reborn.AOM.GUI_CUSTOM_INV) return new GuiPlayerInventory(player, player.inventory, ExtendedPlayer.get(player).inventory);
  return null;
 }
}
