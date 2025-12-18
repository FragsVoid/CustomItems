package org.frags.customItems;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import org.frags.customItems.files.TemplateFile;
import org.frags.customItems.managers.ItemManager;
import org.frags.customItems.objects.ItemProvider;

import java.util.HashMap;
import java.util.Map;

public final class CustomItems extends JavaPlugin {

    public static final NamespacedKey customkey = new NamespacedKey("customitems", "customitem");

    public static CustomItems INSTANCE;
    public MiniMessage miniMessage = MiniMessage.miniMessage();

    private Map<String, String> cachedMessages = new HashMap<>();

    private TemplateFile messagesFile;
    private TemplateFile itemsFile;

    private ItemManager itemProvider;

    @Override
    public void onEnable() {
        // Plugin startup logic
        INSTANCE = this;
        loadFiles();
        loadManagers();
        getCommand("customitems").setExecutor(new CustomItems());
        getCommand("customitems").setTabCompleter(new CustomItems());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public void reload() {
        reloadConfig();
        messagesFile.reloadConfig();
        loadMessages();
        itemsFile.reloadConfig();
        loadManagers();
    }

    private void loadManagers() {
        this.itemProvider = new ItemManager(this);
    }

    private void loadFiles() {
        messagesFile = new TemplateFile(this, "messages.yml");
        itemsFile = new TemplateFile(this, "items.yml");

        loadMessages();
    }

    private void loadMessages() {
        cachedMessages.clear();
        for (String key : messagesFile.getConfig().getKeys(false)) {
            String message = messagesFile.getConfig().getString(key);
            cachedMessages.put(key, message);
        }
    }

    public String getMessage(String key) {
        return cachedMessages.get(key);
    }

    public ItemManager getItemProvider() {
        return itemProvider;
    }

    public TemplateFile getItemsFile() {
        return itemsFile;
    }

    public TemplateFile getMessagesFile() {
        return messagesFile;
    }
}
