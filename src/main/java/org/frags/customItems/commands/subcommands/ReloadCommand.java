package org.frags.customItems.commands.subcommands;

import org.bukkit.entity.Player;
import org.frags.customItems.CustomItems;
import org.frags.customItems.commands.SubCommand;

public class ReloadCommand extends SubCommand {
    @Override
    public String getName() {
        return "reload";
    }

    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public String getSyntax() {
        return "/customitems reload";
    }

    @Override
    public boolean hasPermission(Player player) {
        return player.hasPermission("customitems.reload") || player.hasPermission("customitems.admin");
    }

    @Override
    public void perform(CustomItems plugin, Player player, String[] args) {
        if (!hasPermission(player)) {
            player.sendMessage(plugin.miniMessage.deserialize(plugin.getMessage("no_permission")));
            return;
        }

        plugin.reload();
        player.sendMessage(plugin.miniMessage.deserialize("Configuration reloaded"));
    }
}
