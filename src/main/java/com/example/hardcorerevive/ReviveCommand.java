package com.example.hardcorerevive;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.portal.TeleportTransition;

public final class ReviveCommand {
    private ReviveCommand() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        // No .requires(...) here, so it works without cheats / op permissions.
        dispatcher.register(Commands.literal("revive").executes(ReviveCommand::run));
    }

    private static int run(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();
        ServerPlayer player = source.getPlayerOrException();

        if (!player.level().getServer().isHardcore() || !player.isSpectator()) {
            source.sendFailure(Component.literal("You can only use /revive as a spectator in a hardcore world."));
            return 0;
        }

        player.setGameMode(GameType.SURVIVAL);
        // Send the player to their bed / respawn point, or world spawn if they have none
        player.teleport(player.findRespawnPositionAndUseSpawnBlock(true, TeleportTransition.DO_NOTHING));
        player.resetFallDistance();
        DeathHistory.wipe(player);

        source.sendSuccess(() -> Component.literal("You have been revived and your death history was erased."), false);
        return 1;
    }
}
