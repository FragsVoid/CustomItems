package org.frags.customItems.listeners;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.data.Ageable;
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
    public void onBoneMeal(PlayerInteractEvent event) {
        if (event.getAction() != org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) return;

        ItemStack item = event.getItem();
        if (item == null || item.getType() != Material.BONE_MEAL) return;

        String itemId = itemProvider.getItemId(item);
        if (itemId == null) return;
        if (!itemId.equalsIgnoreCase("vigor_fosilificado")) return;

        Block block = event.getClickedBlock();
        if (block == null) return;

        if (block.getBlockData() instanceof Ageable ageable) {
            if (ageable.getAge() == ageable.getMaximumAge()) return;

            ageable.setAge(ageable.getMaximumAge());
            block.setBlockData(ageable);

            block.getWorld().spawnParticle(org.bukkit.Particle.HAPPY_VILLAGER, block.getLocation().add(0.5, 0.5, 0.5), 15, 0.3, 0.3, 0.3);
            block.getWorld().playSound(block.getLocation(), Sound.ITEM_BONE_MEAL_USE, 1.0f, 1.0f);

            Player player = event.getPlayer();
            if (player.getGameMode() != org.bukkit.GameMode.CREATIVE) {
                item.setAmount(item.getAmount() - 1);
            }

            event.setCancelled(true);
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

