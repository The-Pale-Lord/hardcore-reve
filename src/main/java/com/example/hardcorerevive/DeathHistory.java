package com.example.hardcorerevive;

import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.EntityType;

/** Erases everything the game records about the player's deaths. */
public final class DeathHistory {
    private DeathHistory() {}

    public static void wipe(ServerPlayer player) {
        ServerStatsCounter stats = player.getStats();

        // "Number of Deaths" and "Time Since Last Death"
        stats.setValue(player, Stats.CUSTOM.get(Stats.DEATHS), 0);
        stats.setValue(player, Stats.CUSTOM.get(Stats.TIME_SINCE_DEATH), 0);

        // "Killed By <mob>" counters
        for (EntityType<?> type : BuiltInRegistries.ENTITY_TYPE) {
            stats.setValue(player, Stats.ENTITY_KILLED_BY.get(type), 0);
        }

        // Push the cleared values to the client's statistics screen
        stats.sendStats(player);

        // Forget the last death location (used by recovery compasses)
        player.setLastDeathLocation(Optional.empty());
    }
}
