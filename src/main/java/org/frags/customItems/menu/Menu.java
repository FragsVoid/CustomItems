package org.frags.customItems.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.frags.customItems.CustomItems;

import java.util.ArrayList;
import java.util.List;

public abstract class Menu<P extends JavaPlugin, U extends PlayerMenuUtility> implements InventoryHolder {

    private final MiniMessage mm = MiniMessage.miniMessage();

    protected final P plugin;
    protected final U playerMenuUtility;

    protected Inventory inventory;

    protected static String defaultMenu;

    public Menu(P plugin, U playerMenuUtility) {
        this.plugin = plugin;
        this.playerMenuUtility = playerMenuUtility;
    }

    public abstract Component getMenuName();

    public abstract int getSlots();

    public abstract void handleMenu(InventoryClickEvent event);

    public abstract void handleClose(InventoryCloseEvent event);

    public abstract void setMenuItems();

    public void open() {
        inventory = Bukkit.createInventory(this, getSlots(), getMenuName());

        this.setMenuItems();

        playerMenuUtility.getPlayer().openInventory(inventory);
    }

    public static String getDefaultMenu() {
        return defaultMenu;
    }

    public static void setDefaultMenu(String defaultMenu) {
        Menu.defaultMenu = defaultMenu;
    }

    protected ItemStack makeItem(String material, String name, List<String> lore) {
        try {
            Material mat = Material.valueOf(material.toUpperCase());
            return makeItem(mat, name, lore);
        } catch (IllegalArgumentException e) {
            Bukkit.getLogger().warning("Material not found: " + material);
            return null;
        }
    }

    protected ItemStack makeItem(Material mat, String name, List<String> lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();

        meta.displayName(mm.deserialize(name));

        if (lore != null && !lore.isEmpty()) {
            List<Component> loreComponents = new ArrayList<>();
            for (String l : lore) {
                loreComponents.add(mm.deserialize(l));
            }
            meta.lore(loreComponents);
        }
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    protected String formatMaterialName(Material material) {
        String name = material.name().toLowerCase().replace("_", " ");
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    private String formatMaterialName(String string) {
        String name = string.toLowerCase().replace("_", " ");
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }
}