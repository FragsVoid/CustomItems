package org.frags.customItems.commands;

import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class MiniCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (!sender.hasPermission("customitems.mini")) return true;
        if (args.length == 0) {
            sender.sendMessage("Send the message you want to translate");
            return true;
        }

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < args.length; i++) {
            String placeholder = "%customfont_mini_" + args[i] + "%";
            String translated = PlaceholderAPI.setPlaceholders(null, placeholder);

            builder.append(translated);

            if (i < args.length - 1) {
                builder.append(" ");
            }
        }

        sender.sendMessage(Component.text(builder.toString()));

        return true;
    }
}
