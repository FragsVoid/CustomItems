package org.frags.customItems.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.frags.customItems.CustomItems;

public class BlockPlaceListener implements Listener {

    private final CustomItems plugin;

    public BlockPlaceListener(CustomItems plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();

        if (item.getType().isAir()) return;

        if (plugin.getItemProvider().isItem(item)) event.setCancelled(true);
    }
}
