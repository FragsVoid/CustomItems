package org.frags.customItems.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.Inventory;
import org.frags.customItems.CustomItems;

public class MenuListener implements Listener {

    private final int MENU_SLOT = 8;
    private final CustomItems plugin;

    public MenuListener(CustomItems plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMainMenuItemClick(PlayerInteractEvent e) {
        Player p = e.getPlayer();
        if (p.getInventory().getHeldItemSlot() == MENU_SLOT) {
            e.setCancelled(true);
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "zmenu open zmenu:survival_menu " + p.getName());
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent event) {
        Inventory clickedInv = event.getClickedInventory();
        if (clickedInv == null) return;

        Player p = (Player) event.getWhoClicked();

        if (clickedInv.getType() == InventoryType.PLAYER || event.getView().getBottomInventory().equals(clickedInv)) {
            if (event.getSlot() == MENU_SLOT) {
                event.setCancelled(true);
                p.closeInventory();
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "zmenu open zmenu:survival_menu " + p.getName());
                return;
            }
        }

        if (event.getHotbarButton() == MENU_SLOT) {
            event.setCancelled(true);
            return;
        }

        if (event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY
                && event.getSlot() == MENU_SLOT
                && clickedInv.getType() == InventoryType.PLAYER) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onSwapHand(PlayerSwapHandItemsEvent event) {
        if (event.getPlayer().getInventory().getHeldItemSlot() == MENU_SLOT) {
            event.setCancelled(true);
        }
    }
}
