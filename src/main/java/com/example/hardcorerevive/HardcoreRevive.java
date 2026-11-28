package com.example.hardcorerevive;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HardcoreRevive implements ModInitializer {
    public static final String MOD_ID = "hardcorerevive";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> ReviveCommand.register(dispatcher));
        LOGGER.info("Hardcore Revive loaded: dying in hardcore no longer locks you into spectator mode.");
    }
}
