package top.luotiany1.ether.reborn.client;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.util.ScreenShotHelper;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import top.luotiany1.ether.WingsNetwork;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.reborn.AOM;

public final class ClientSmoke {
    private int stage;
    private int ticks;
    private final Minecraft game = Minecraft.getMinecraft();

    private void capture(String name) {
        System.out.println("ETHER_CLIENT_SCREENSHOT " + ScreenShotHelper.saveScreenshot(
            game.mcDataDir, name, game.displayWidth, game.displayHeight, game.getFramebuffer()).getUnformattedText());
    }

    @SubscribeEvent public void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        ticks++;
        if (stage == 0 && game.currentScreen instanceof GuiMainMenu && ticks > 30) {
            stage = 1;
            ticks = 0;
            game.gameSettings.renderDistanceChunks = 6;
            game.gameSettings.particleSetting = 0;
            game.gameSettings.gammaSetting = 0.6f;
            game.gameSettings.pauseOnLostFocus = false;
            game.launchIntegratedServer("ether-visual-" + System.currentTimeMillis(), "Ether Visual Test",
                new WorldSettings(6431641710L, WorldSettings.getGameTypeById(1), true, false, WorldType.FLAT).enableCommands());
        } else if (stage == 1 && game.thePlayer != null && ticks > 60) {
            top.luotiany1.ether.compat.LocalizationChecks.run();
            capture("cognition-zero-overworld.png");
            if (((net.minecraft.block.BlockFire)top.luotiany1.ether.reborn.common.blocks.BlockManager.DimensionalFire).getFireIcon(0) == null
                || ((net.minecraft.block.BlockFire)mod_olympian.CustomFire).getFireIcon(0) == null)
                throw new AssertionError("Custom fire icons missing");
            game.thePlayer.sendChatMessage("/ether-smoke-view");
            stage = 2;
            ticks = 0;
        } else if (stage == 2 && game.theWorld != null && game.theWorld.provider.dimensionId == AOM.netherID && ticks > 240) {
            capture("pseudo-nether-miasma.png");
            game.thePlayer.sendChatMessage("/ether-smoke-view exposure");
            stage = 20;
            ticks = 0;
        } else if (stage == 20 && ticks > 40) {
            top.luotiany1.ether.cognition.CognitionNetwork.Status status = top.luotiany1.ether.cognition.client.CognitionClient.status();
            if (ticks == 60) {
                if (status.corruption != 0 || status.resistance != 0) throw new AssertionError("Expected zero exposure");
                capture("cognition-zero-exposure.png");
            }
            if (ticks < 1100 && status.corruption > 0) throw new AssertionError("Natural exposure fired before a minute");
            if (ticks > 2400) throw new AssertionError("Natural exposure did not reach the client");
            if (status.corruption == 0) return;
            if (!status.entered || status.corruption != 1) throw new AssertionError("Unexpected natural exposure state");
            stage = 21;
            ticks = 0;
        } else if (stage == 21 && ticks > 20) {
            capture("cognition-natural-exposure.png");
            System.out.println("ETHER_CLIENT_NATURAL_EXPOSURE_OK");
            game.thePlayer.sendChatMessage("/ethercognition status");
            game.thePlayer.sendChatMessage("/ether-smoke-view cognition");
            stage = 3;
            ticks = 0;
        } else if (stage == 3 && ticks > 60) {
            game.displayGuiScreen(null);
            top.luotiany1.ether.cognition.CognitionNetwork.Status status = top.luotiany1.ether.cognition.client.CognitionClient.status();
            if (!status.entered || status.corruption != 50 || status.locked) throw new AssertionError("Cognition client status sync");
            top.luotiany1.ether.cognition.client.CognitionClient.checkInputs();
            capture("cognition-warning.png");
            game.thePlayer.sendChatMessage("/ether-smoke-view boundary");
            stage = 4;
            ticks = 0;
        } else if (stage == 4 && ticks > 50) {
            if (!top.luotiany1.ether.cognition.client.CognitionClient.status().locked
                || top.luotiany1.ether.cognition.client.CognitionClient.status().mask != 0)
                throw new AssertionError("Curse must clear all client impairments");
            capture("cognition-boundary.png");
            game.thePlayer.sendChatMessage("/ether-smoke-view serious");
            stage = 5;
            ticks = 0;
        } else if (stage == 5 && ticks > 60) {
            capture("cognition-serious.png");
            game.thePlayer.sendChatMessage("/ether-smoke-view finale");
            stage = 6;
            ticks = 0;
        } else if (stage == 6 && ticks > 50) {
            if (game.thePlayer.getHealth() > 0) throw new AssertionError("Final curse did not kill player");
            capture("cognition-finale.png");
            game.displayGuiScreen(null);
            game.thePlayer.respawnPlayer();
            stage = 7;
            ticks = 0;
        } else if (stage == 7 && ticks > 70) {
            if (top.luotiany1.ether.cognition.client.CognitionClient.status().corruption != 25
                || top.luotiany1.ether.cognition.client.CognitionClient.status().locked)
                throw new AssertionError("Curse death did not preserve 25 percent");
            System.out.println("ETHER_CLIENT_COGNITION_OK sync,input,achievements,death,respawn");
            game.thePlayer.sendChatMessage("/ether-smoke-view legacy");
            stage = 8;
            ticks = 0;
        } else if (stage == 8 && game.theWorld != null && game.theWorld.provider.dimensionId == mod_olympian.dimension && ticks > 120) {
            capture("legacy-ether-1.7.10.png");
            WingsNetwork.CHANNEL.sendToServer(new WingsNetwork.OpenInventory());
            stage = 9;
            ticks = 0;
        } else if (stage == 9 && ticks > 50) {
            capture("wings-inventory.png");
            System.out.println("ETHER_CLIENT_SMOKE_OK");
            game.shutdown();
            stage = 10;
        }
    }
}
