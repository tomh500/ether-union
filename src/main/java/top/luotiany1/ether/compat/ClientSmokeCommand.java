package top.luotiany1.ether.compat;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import top.luotiany1.ether.legacy.client.mod_olympian;
import top.luotiany1.ether.reborn.AOM;
import top.luotiany1.ether.reborn.common.items.ItemManager;

public final class ClientSmokeCommand extends CommandBase {
    @Override public String getCommandName() { return "ether-smoke-view"; }
    @Override public String getCommandUsage(ICommandSender sender) { return "/ether-smoke-view [legacy]"; }
    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public int compareTo(Object other) {
        return getCommandName().compareTo(((net.minecraft.command.ICommand)other).getCommandName());
    }

    @Override public void processCommand(ICommandSender sender, String[] args) {
        EntityPlayerMP player = getCommandSenderAsPlayer(sender);
        if (args.length > 0 && !args[0].equals("legacy")) {
            top.luotiany1.ether.cognition.CognitionState state = top.luotiany1.ether.cognition.CognitionSystem.get(player);
            player.setGameType(net.minecraft.world.WorldSettings.getGameTypeById(0));
            player.setHealth(20);
            player.addPotionEffect(new net.minecraft.potion.PotionEffect(net.minecraft.potion.Potion.regeneration.id, 1200, 5));
            state.entered = true;
            top.luotiany1.ether.cognition.CognitionSystem.clearEpisodes(player, state);
            if (args[0].equals("exposure")) {
                state.corruption = state.resistance = state.curseTicks = 0;
                state.exposureClock = state.recoveryClock = state.resistanceClock = 0;
                state.entered = state.witherLocked = false;
            } else if (args[0].equals("cognition")) {
                state.corruption = 50;
                state.slotEffect[0] = top.luotiany1.ether.cognition.CognitionEffect.INPUT_LAG.ordinal();
                state.effects[state.slotEffect[0]] = 300;
                state.slotEffect[3] = top.luotiany1.ether.cognition.CognitionEffect.INTERACTION_HESITATION.ordinal();
                state.effects[state.slotEffect[3]] = 600;
                state.witherLocked = false;
                player.inventory.setInventorySlotContents(4, new ItemStack(top.luotiany1.ether.cognition.CognitionContent.essence));
                player.inventory.setInventorySlotContents(5, new ItemStack(top.luotiany1.ether.cognition.CognitionContent.primordial, 8));
            } else {
                state.corruption = 100;
                state.witherLocked = true;
                state.curseTicks = args[0].equals("boundary") ? 3599 : args[0].equals("serious") ? 5999 : args[0].equals("finale") ? 10799 : 0;
            }
            top.luotiany1.ether.cognition.CognitionSystem.sync(player, 0);
            System.out.println("ETHER_CLIENT_COGNITION " + args[0]);
            return;
        }
        boolean legacy = args.length > 0 && args[0].equals("legacy");
        int id = legacy ? mod_olympian.dimension : AOM.netherID;
        DimensionManager.initDimension(id);
        final WorldServer world = DimensionManager.getWorld(id);
        world.getGameRules().setOrCreateGameRule("doMobSpawning", "false");
        if (!legacy) {
            for (int x = -18; x <= 18; x++) for (int z = -18; z <= 18; z++) {
                world.setBlock(x, 70, z, x % 8 == 0 && z % 8 == 0 ? Blocks.glowstone : Blocks.netherrack, 0, 2);
                for (int y = 71; y <= 78; y++) world.setBlock(x, y, z, Blocks.air, 0, 2);
            }
        }
        player.mcServer.getConfigurationManager().transferPlayerToDimension(player, id, new Teleporter(world) {
            @Override public void placeInPortal(Entity entity, double x, double y, double z, float yaw) {}
        });
        player.capabilities.isCreativeMode = true;
        player.capabilities.allowFlying = true;
        player.capabilities.isFlying = legacy;
        player.sendPlayerAbilities();
        player.playerNetServerHandler.setPlayerLocation(legacy ? -250.5 : 0.5,
            legacy ? 87 : 71, legacy ? -245.5 : 12.5, legacy ? 145 : 180, legacy ? 25 : 18);
        player.inventory.setInventorySlotContents(0, new ItemStack(ItemManager.lighter));
        player.inventory.setInventorySlotContents(1, new ItemStack(net.minecraft.init.Items.flint_and_steel));
        player.inventory.setInventorySlotContents(2, new ItemStack(mod_olympian.PortalEnergy));
        player.inventory.setInventorySlotContents(3, new ItemStack(ItemManager.wings));
        player.inventoryContainer.detectAndSendChanges();
        System.out.println("ETHER_CLIENT_VIEW " + id);
    }
}
