package org.frags.customItems.commands.subcommands;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.frags.customItems.CustomItems;
import org.frags.customItems.commands.SubCommand;

import java.util.Base64;

public class ImportCommand extends SubCommand {
    @Override
    public String getName() {
        return "import";
    }

    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public String getSyntax() {
        return "/customitems import <key>";
    }

    @Override
    public boolean hasPermission(Player player) {
        return player.hasPermission("customitems.import") || player.hasPermission("customitems.admin");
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
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item.getType() == Material.AIR) {
            player.sendMessage("You need to have an item in your hand");
            return;
        }
        ItemMeta meta = item.getItemMeta();
        meta.getPersistentDataContainer().set(CustomItems.customkey, PersistentDataType.STRING, itemId);
        item.setItemMeta(meta);

        FileConfiguration config = plugin.getItemsFile().getConfig();

        String path = "items." + itemId;
        byte[] serializedItem = item.serializeAsBytes();

        String serializedBytes = Base64.getEncoder().encodeToString(serializedItem);

        config.set(path, serializedBytes);
        plugin.getItemsFile().saveConfig();
        player.sendMessage("Saved item as " + itemId);

        plugin.getItemProvider().loadItems();
    }
}
