package org.lyxith.crossserver_paper;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import static org.lyxith.crossserver.commands.MainCommand.mainCmd;

public final class PaperMain extends JavaPlugin {
public final String platform = "Paper";
    @Override
    public void onEnable() {
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            CommandDispatcher<CommandSourceStack> dispatcher = (CommandDispatcher) event.registrar().getDispatcher();
            dispatcher.register(mainCmd(platform).createBuilder());
        });
    }
    @Override
    public void onDisable() {
    }
}
