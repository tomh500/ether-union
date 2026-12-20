package top.luotiany1.ether.cognition;

import java.util.List;
import net.minecraft.command.*;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentTranslation;
import top.luotiany1.ether.EtherConfig;

public final class CognitionCommand extends CommandBase {
    @Override public String getCommandName() { return "ethercognition"; }
    @Override public String getCommandUsage(ICommandSender sender) { return "ether.cognition.command.usage"; }
    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public int compareTo(Object other) {
        return getCommandName().compareTo(((ICommand)other).getCommandName());
    }
    @Override public List addTabCompletionOptions(ICommandSender sender, String[] args) {
        return args.length == 1 ? getListOfStringsMatchingLastWord(args, "status", "set") : null;
    }
    @Override public void processCommand(ICommandSender sender, String[] args) {
        EntityPlayerMP player = getCommandSenderAsPlayer(sender);
        CognitionState state = CognitionSystem.get(player);
        if (args.length == 2 && args[0].equals("set")) {
            if (!sender.canCommandSenderUseCommand(2, getCommandName()))
                throw new CommandException("commands.generic.permission");
            int value = parseIntBounded(sender, args[1], 0, 100);
            CognitionSystem.clearEpisodes(player, state);
            state.corruption = value;
            state.entered = true;
            state.exposureClock = state.recoveryClock = state.resistanceClock = 0;
            if (value == 100) state.witherLocked = true;
            CognitionSystem.enforceWither(player, state);
            player.addChatMessage(new ChatComponentTranslation("ether.cognition.command.set", value));
        } else if (args.length > 1 || args.length == 1 && !args[0].equals("status")) {
            throw new WrongUsageException(getCommandUsage(sender));
        }
        CognitionSystem.sync(player, 0);
        player.addChatMessage(new ChatComponentTranslation("ether.cognition.command.status",
            state.corruption, state.resistance, state.resistanceCap, player.dimension));
        String reason;
        if (!CognitionConfig.enabled) reason = "disabled";
        else if (!CognitionSystem.affected(player)) reason = "creative";
        else if (state.witherLocked) reason = "locked";
        else if (player.dimension == EtherConfig.netherDimension) {
            player.addChatMessage(new ChatComponentTranslation("ether.cognition.command.exposure",
                seconds(CognitionConfig.exposureTicks - state.exposureClock)));
            reason = state.corruption == 0 ? (state.resistance > 0 ? "stored" : "waiting")
                : state.tier() == 0 ? "below" : "active";
        } else if (CognitionConfig.isHeaven(player.dimension)) {
            if (state.corruption == 0 && state.resistance >= state.resistanceCap)
                player.addChatMessage(new ChatComponentTranslation("ether.cognition.command.capped"));
            else player.addChatMessage(new ChatComponentTranslation(state.corruption > 0
                    ? "ether.cognition.command.recovery" : "ether.cognition.command.resistance",
                    seconds((state.corruption > 0 ? CognitionConfig.recoveryTicks : CognitionConfig.resistanceTicks)
                        - (state.corruption > 0 ? state.recoveryClock : state.resistanceClock))));
            reason = "heaven";
        } else reason = state.corruption > 0 ? "outside" : state.resistance > 0 ? "stored" : "hidden";
        player.addChatMessage(new ChatComponentTranslation("ether.cognition.command." + reason));
    }
    private static int seconds(int ticks) { return Math.max(0, (ticks + 19) / 20); }
}
