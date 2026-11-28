package com.example.hardcorerevive.mixin;

import com.example.hardcorerevive.DeathHistory;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerImplMixin {

    /**
     * Vanilla respawns a dead hardcore player and then forces spectator mode.
     * Right after that happens, put them back in survival and wipe death stats.
     */
    @Inject(method = "handleClientCommand", at = @At("TAIL"))
    private void hardcorerevive$reviveAfterRespawn(ServerboundClientCommandPacket packet, CallbackInfo ci) {
        if (packet.getAction() != ServerboundClientCommandPacket.Action.PERFORM_RESPAWN) {
            return;
        }

        ServerPlayer player = ((ServerGamePacketListenerImpl) (Object) this).getPlayer();
        MinecraftServer server = player.level().getServer();

        if (server.isHardcore() && player.isSpectator()) {
            player.setGameMode(GameType.SURVIVAL);
            DeathHistory.wipe(player);
        }
    }
}
