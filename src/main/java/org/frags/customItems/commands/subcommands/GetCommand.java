package org.frags.customItems.commands.subcommands;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.frags.customItems.CustomItems;
import org.frags.customItems.commands.SubCommand;

public class GetCommand extends SubCommand {
    @Override
    public String getName() {
        return "get";
    }

    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public String getSyntax() {
        return "/customitems get <id>";
    }

    @Override
    public boolean hasPermission(Player player) {
        return player.hasPermission("customitems.get") || player.hasPermission("customitems.admin");
    }

    @Override
    public void perform(CustomItems plugin, Player player, String[] args) {
        if (!hasPermission(player)) {
            player.sendMessage(plugin.miniMessage.deserialize(plugin.getMessage("no_permission")));
            return;
        }

        if (args.length != 2) {
            player.sendMessage("Wrong usage: " + getSyntax());
            return;
        }

        String itemId = args[1].toLowerCase();
        ItemStack item = plugin.getItemProvider().getItem(itemId);
        if (item == null) {
            player.sendMessage("That id does not exist");
            return;
        }

        player.getInventory().addItem(item);
        player.sendMessage("Added");
    }
}
