package org.frags.customItems.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.frags.customItems.CustomItems;

public class JoinListener implements Listener {

    private final CustomItems plugin;

    public JoinListener(CustomItems customItems) {
        this.plugin = customItems;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.getPlayer().getInventory().setItem(8, plugin.getItemProvider().getItem("main_menu"));
    }
}
