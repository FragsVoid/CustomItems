package org.frags.customItems.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.frags.customItems.CustomItems;
import org.frags.customItems.commands.subcommands.GetCommand;
import org.frags.customItems.commands.subcommands.ImportCommand;
import org.frags.customItems.commands.subcommands.ReloadCommand;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MainCommand implements CommandExecutor, TabCompleter {

    private CustomItems plugin;
    private List<SubCommand> subCommands = new ArrayList<>();

    public MainCommand(CustomItems plugin) {
        this.plugin = plugin;
        subCommands.add(new ImportCommand());
        subCommands.add(new ReloadCommand());
        subCommands.add(new GetCommand());
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (!(commandSender instanceof Player player)) return false;

        if (args.length > 0) {
            for (SubCommand subCommand : subCommands) {
                if (args[0].equalsIgnoreCase(subCommand.getName())) {
                    subCommand.perform(plugin, player, args);
                    return true;
                }
            }
        }

        if (!player.hasPermission("customitems.admin")) {
            return true;
        }
        player.sendMessage("--------------------------------");
        for (SubCommand subCommand : subCommands) {
            player.sendMessage(subCommand.getSyntax() + " - " + subCommand.getDescription());
        }
        player.sendMessage("--------------------------------");

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) return List.of();

        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            for (SubCommand subCommand : subCommands) {
                if (subCommand.hasPermission(player))
                    completions.add(subCommand.getName());
            }
            return StringUtil.copyPartialMatches(args[0], completions, new ArrayList<>());
        }
        else if (args.length == 2) {
            if (args[0].equalsIgnoreCase("get")) {
                Set<String> completions = plugin.getItemProvider().getAllIds();
                return StringUtil.copyPartialMatches(args[1], completions, new ArrayList<>());
            }
        }

        return List.of();
    }
}
