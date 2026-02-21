package org.frags.customItems.managers;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.frags.customItems.CustomItems;
import org.frags.customItems.objects.ItemProvider;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ItemManager implements ItemProvider {

    private final CustomItems plugin;
    private final Map<String, ItemStack> itemMap = new HashMap<>();
    private final MiniMessage mm = MiniMessage.miniMessage();

    public ItemManager(CustomItems plugin) {
        this.plugin = plugin;
        loadItems();
    }

    @Override
    public String getItemId(ItemStack item) {
        if (item == null || item.getItemMeta() == null) return null;

        return item.getItemMeta().getPersistentDataContainer().get(CustomItems.customkey, PersistentDataType.STRING);
    }

    @Override
    public ItemStack getItem(String id) {
        ItemStack item = itemMap.get(id);
        if (item == null) return null;
        return item.clone();
    }

    @Override
    public boolean isItem(ItemStack item) {
        if (item == null || item.getItemMeta() == null) return false;

        return item.getItemMeta().getPersistentDataContainer().has(CustomItems.customkey, PersistentDataType.STRING);
    }

    public Set<String> getAllIds() {
        return itemMap.keySet();
    }

    public void loadItems() {
        itemMap.clear();

        ConfigurationSection itemsSection = plugin.getItemsFile().getConfig().getConfigurationSection("items");

        if (itemsSection == null) return;

        for (String itemId : itemsSection.getKeys(false)) {


            String serializedBytes = itemsSection.getString(itemId);
            byte[] serializedItem =  Base64.getDecoder().decode(serializedBytes);
            ItemStack item = ItemStack.deserializeBytes(serializedItem);

            if (item.getType() != Material.AIR) {
                itemMap.put(itemId, item);
            }
        }
    }
}
