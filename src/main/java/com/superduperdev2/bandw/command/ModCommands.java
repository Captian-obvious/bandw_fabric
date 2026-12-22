package com.superduperdev2.bandw.command;

import com.superduperdev2.bandw.Defiance;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.ServerCommandSource;

public class ModCommands {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        Defiance.LOGGER.info("WIP: ModCommands.register()");
    };
};