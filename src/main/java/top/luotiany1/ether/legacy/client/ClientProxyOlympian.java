package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.client.registry.RenderingRegistry;
import top.luotiany1.ether.legacy.client.CommonProxyOlympian;
import top.luotiany1.ether.legacy.entity.EntityAlchemy2;
import top.luotiany1.ether.legacy.entity.EntityAlchemy4;
import top.luotiany1.ether.legacy.entity.EntityAlchemy5;
import top.luotiany1.ether.legacy.entity.EntityAlchemy8;
import top.luotiany1.ether.legacy.entity.EntityAngelCreeper;
import top.luotiany1.ether.legacy.entity.EntityAngelWarrior;
import top.luotiany1.ether.legacy.entity.EntityAtlas;
import top.luotiany1.ether.legacy.entity.EntityCowOfHeaven;
import top.luotiany1.ether.legacy.entity.EntityDamon;
import top.luotiany1.ether.legacy.entity.EntityDarkAvenger;
import top.luotiany1.ether.legacy.entity.EntityDestroyer;
import top.luotiany1.ether.legacy.entity.EntityFlyPig;
import top.luotiany1.ether.legacy.entity.EntityGuardianAngel;
import top.luotiany1.ether.legacy.entity.EntityGuardianGirl;
import top.luotiany1.ether.legacy.entity.EntityIcedWave;
import top.luotiany1.ether.legacy.entity.EntityOgre;
import top.luotiany1.ether.legacy.entity.EntityValkyrieCopy;
import top.luotiany1.ether.legacy.entity.EntityWave;
import top.luotiany1.ether.legacy.entity.EntityWavePearl;
import top.luotiany1.ether.legacy.entity.EntityWhiteSpider;
import top.luotiany1.ether.legacy.entity.ModelAngelWarrior;
import top.luotiany1.ether.legacy.entity.ModelAtlas;
import top.luotiany1.ether.legacy.entity.ModelGuardianValkyrie;
import top.luotiany1.ether.legacy.entity.RenderAlchemy1;
import top.luotiany1.ether.legacy.entity.RenderAlchemy3;
import top.luotiany1.ether.legacy.entity.RenderAlchemy4;
import top.luotiany1.ether.legacy.entity.RenderAlchemy5;
import top.luotiany1.ether.legacy.entity.RenderAngelCreeper;
import top.luotiany1.ether.legacy.entity.RenderAngelWarrior;
import top.luotiany1.ether.legacy.entity.RenderAngelWave;
import top.luotiany1.ether.legacy.entity.RenderAtlas;
import top.luotiany1.ether.legacy.entity.RenderCrowOfHeaven;
import top.luotiany1.ether.legacy.entity.RenderDamon;
import top.luotiany1.ether.legacy.entity.RenderDarkAvenger;
import top.luotiany1.ether.legacy.entity.RenderDestroyer;
import top.luotiany1.ether.legacy.entity.RenderFlyPig;
import top.luotiany1.ether.legacy.entity.RenderGuardianAngel;
import top.luotiany1.ether.legacy.entity.RenderIceWave;
import top.luotiany1.ether.legacy.entity.RenderMagic;
import top.luotiany1.ether.legacy.entity.RenderOgre;
import top.luotiany1.ether.legacy.entity.RenderValkyrie;
import top.luotiany1.ether.legacy.entity.RenderValkyrieCopy;
import top.luotiany1.ether.legacy.entity.RenderWhiteSpider;
import net.minecraft.client.renderer.entity.Render;

public class ClientProxyOlympian
extends CommonProxyOlympian {
    private float zLevel;

    @Override
    public void registerRenderThings() {
        top.luotiany1.ether.compat.TickRegistry.registerTickHandler(new Flying(), cpw.mods.fml.relauncher.Side.CLIENT);
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityCowOfHeaven.class, (Render)new RenderCrowOfHeaven());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityDamon.class, (Render)new RenderDamon());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityDestroyer.class, (Render)new RenderDestroyer());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAngelCreeper.class, (Render)new RenderAngelCreeper());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityFlyPig.class, (Render)new RenderFlyPig());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAngelWarrior.class, (Render)new RenderAngelWarrior());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityWhiteSpider.class, (Render)new RenderWhiteSpider());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityGuardianGirl.class, (Render)new RenderValkyrie(new ModelGuardianValkyrie(), 0.3f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityGuardianAngel.class, (Render)new RenderGuardianAngel(new ModelAngelWarrior(), 0.3f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityDarkAvenger.class, (Render)new RenderDarkAvenger());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityValkyrieCopy.class, (Render)new RenderValkyrieCopy());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAtlas.class, (Render)new RenderAtlas(new ModelAtlas(), 0.3f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityOgre.class, (Render)new RenderOgre());
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAlchemy2.class, (Render)new RenderAlchemy1(1.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAlchemy4.class, (Render)new RenderAlchemy3(1.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAlchemy5.class, (Render)new RenderAlchemy4(1.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityAlchemy8.class, (Render)new RenderAlchemy5(1.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityWave.class, (Render)new RenderAngelWave(2.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityIcedWave.class, (Render)new RenderIceWave(1.0f));
        RenderingRegistry.instance();
        RenderingRegistry.registerEntityRenderingHandler(EntityWavePearl.class, (Render)new RenderMagic(3.0f));
    }
}

