package org.lyxith.crossserver_fabric;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;


import static org.lyxith.crossserver.commands.MainCommand.mainCmd;


public class FabricMain implements DedicatedServerModInitializer {
    public final String platform = "Fabric";
    @Override
    public void onInitializeServer() {
        CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> {
            dispatcher.register(mainCmd(platform).createBuilder());
        });
    }
}
