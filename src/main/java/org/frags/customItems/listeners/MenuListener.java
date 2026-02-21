package org.frags.customItems.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.ItemStack;
import org.frags.customItems.CustomItems;

import java.util.*;

public class MenuListener implements Listener {

    private final CustomItems plugin;
    private final Map<UUID, ItemStack> itemsToRestore = new HashMap<>();

    public MenuListener(CustomItems plugin) {
        this.plugin = plugin;
    }

    public boolean isMenuItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        String id = plugin.getItemProvider().getItemId(item);
        if (id == null) return false;
        return id.equalsIgnoreCase("main_menu");
    }

    // --- 1. INTERACCIÓN (ABRIR MENÚ) ---
    @EventHandler
    public void onMainMenuItemClick(PlayerInteractEvent e) {
        if (isMenuItem(e.getItem())) {
            if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
                e.setCancelled(true);
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "zmenu open zmenu:survival_menu " + e.getPlayer().getName());
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent event) {
        if (isMenuItem(event.getCurrentItem())) {
            event.setCancelled(true);
            return;
        }

        if (event.getClick() == ClickType.NUMBER_KEY) {
            ItemStack itemInHotbar = event.getWhoClicked().getInventory().getItem(event.getHotbarButton());
            if (isMenuItem(itemInHotbar)) {
                event.setCancelled(true);
            }
        }

        if (isMenuItem(event.getCursor())) {
            event.setCancelled(true);
            event.getWhoClicked().getInventory().addItem(event.getCursor());
            event.setCursor(null);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onSwapHand(PlayerSwapHandItemsEvent event) {
        if (isMenuItem(event.getMainHandItem()) || isMenuItem(event.getOffHandItem())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (isMenuItem(event.getItemDrop().getItemStack())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDie(PlayerDeathEvent event) {
        List<ItemStack> drops = event.getDrops();
        List<ItemStack> itemsToKeep = event.getItemsToKeep();

        Iterator<ItemStack> iterator = drops.iterator();

        while (iterator.hasNext()) {
            ItemStack drop = iterator.next();

            if (isMenuItem(drop)) {
                itemsToKeep.add(drop);

                iterator.remove();
            }
        }
    }
}