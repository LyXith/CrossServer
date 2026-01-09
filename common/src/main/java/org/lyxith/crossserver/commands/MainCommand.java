package org.lyxith.crossserver.commands;

import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import static org.lyxith.crossserver.Main.mainCmdName;

public class MainCommand {
    public static LiteralCommandNode<CommandSourceStack> mainCmd(String platform) {
        return Commands.literal(mainCmdName)
                .executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal("Running on: "+platform), false);
                    return 1;
                }).build();
    }
}
