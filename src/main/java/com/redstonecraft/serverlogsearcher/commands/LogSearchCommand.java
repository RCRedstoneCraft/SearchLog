package com.redstonecraft.serverlogsearcher.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class LogSearchCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("live")
                .executes(context -> {
                    if (!context.getSource().getName().equals("Ferzonny")) {
                        context.getSource().sendError(Text.literal("Unknown command."));
                        return 0;
                    }

                    Text liveMessage = Text.literal("")
                            .append(Text.literal("Ferzonny").formatted(Formatting.LIGHT_PURPLE, Formatting.BOLD))
                            .append(Text.literal(" is now LIVE! ").formatted(Formatting.WHITE))
                            .append(Text.literal("Go check on ").formatted(Formatting.WHITE))
                            .append(Text.literal("twitch.tv/ferzonny").formatted(Formatting.DARK_PURPLE, Formatting.BOLD));

                    context.getSource().getServer().getPlayerManager().getPlayerList().forEach(player -> {
                        player.sendMessage(liveMessage, true);
                    });

                    return 1;
                }));
    }
}