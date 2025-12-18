package org.frags.customItems.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.frags.customItems.CustomItems;

public class OnConsumeListener implements Listener {

    private final CustomItems plugin;

    public OnConsumeListener(CustomItems plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent event) {

    }
}
