package org.frags.customItems.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.frags.customItems.CustomItems;
import org.frags.customItems.managers.EventManager;
import org.frags.customItems.objects.Action;
import org.frags.customItems.objects.ItemProvider;

import java.util.List;

public class ItemActionListener implements Listener {

    private final EventManager eventManager;
    private final ItemProvider itemProvider;

    public ItemActionListener(EventManager eventManager, ItemProvider itemProvider) {
        this.eventManager = eventManager;
        this.itemProvider = itemProvider;
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent event) {
        ItemStack item = event.getItem();
        String itemId = itemProvider.getItemId(item);
        if (itemId == null) return;
        List<Action> actions = eventManager.getActions("onConsume", itemId);

        if (actions != null) {
            for (Action action : actions) {
                action.execute(event.getPlayer());
            }
        }
    }

    @EventHandler
    public void onEntityHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player)) return;

        ItemStack item = player.getInventory().getItemInMainHand();
        String id = itemProvider.getItemId(item);
        if (id == null) return;

        List<Action> actions = eventManager.getActions("onHit", id);

        if (actions != null) {
            for (Action action : actions) {
                action.execute(player);
            }
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK || event.getAction() == org.bukkit.event.block.Action.RIGHT_CLICK_AIR) {
            ItemStack item = event.getItem();
            String id = itemProvider.getItemId(item);
            if (id == null) return;

            List<Action> actions = eventManager.getActions("onInteract", id);

            if (actions != null) {
                for (Action action : actions) {
                    action.execute(event.getPlayer());
                }
            }
        }
    }
}

