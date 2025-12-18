package org.frags.customItems.objects;

import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ItemFunctions {

    private ItemStack itemStack;
    private List<Action> actions;

    public ItemFunctions(ItemStack itemStack, List<Action> actions) {
        this.itemStack = itemStack;
        this.actions = actions;
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    public List<Action> getActions() {
        return actions;
    }
}
