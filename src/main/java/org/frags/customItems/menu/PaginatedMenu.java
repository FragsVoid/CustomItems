package org.frags.customItems.menu;

import org.bukkit.plugin.java.JavaPlugin;

public abstract class PaginatedMenu<P extends JavaPlugin, U extends PlayerMenuUtility> extends Menu<P, U> {

    protected int page;

    protected int maxItemsPerPage = 28;

    protected int index = 0;


    public PaginatedMenu(P plugin, U playerMenuUtility, int page) {
        super(plugin, playerMenuUtility);
        this.page = page;
    }

    public int getStartIndex() {
        return page * maxItemsPerPage;
    }

    public int getMaxItemsPerPage() {
        return maxItemsPerPage;
    }
}