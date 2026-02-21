package org.frags.customItems.objects;

import org.bukkit.inventory.ItemStack;

public interface ItemProvider {

    ItemStack getItem(String id);

    String getItemId(ItemStack item);

    boolean isItem(ItemStack item);
}
