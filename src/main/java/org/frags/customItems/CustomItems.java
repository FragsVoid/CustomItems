package org.frags.customItems;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.frags.customItems.commands.MainCommand;
import org.frags.customItems.commands.MiniCommand;
import org.frags.customItems.files.TemplateFile;
import org.frags.customItems.listeners.ItemActionListener;
import org.frags.customItems.listeners.JoinListener;
import org.frags.customItems.listeners.MenuListener;
import org.frags.customItems.managers.EventManager;
import org.frags.customItems.managers.ItemManager;
import org.frags.customItems.menu.MenuManager;
import org.frags.customItems.menu.MenuManagerListener;
import org.frags.customItems.menu.PlayerMenuUtility;
import org.frags.customItems.objects.ItemProvider;

import java.util.HashMap;
import java.util.Map;

public final class CustomItems extends JavaPlugin {

    public static final NamespacedKey customkey = new NamespacedKey("customitems", "customitem");

    public static CustomItems INSTANCE;
    public MiniMessage miniMessage = MiniMessage.miniMessage();

    private Map<String, String> cachedMessages = new HashMap<>();

    private static final Map<Player, PlayerMenuUtility> playerMenuUtilityMap = new HashMap<>();

    private TemplateFile messagesFile;
    private TemplateFile itemsFile;

    private EventManager eventManager;

    private ItemManager itemProvider;

    private MenuManager menuManager;

    @Override
    public void onEnable() {
        INSTANCE = this;
        loadFiles();
        loadManagers();
        MainCommand mainCommand = new MainCommand(this);
        getCommand("customitems").setExecutor(mainCommand);
        getCommand("customitems").setTabCompleter(mainCommand);
        getCommand("mini").setExecutor(new MiniCommand());
        getServer().getPluginManager().registerEvents(new ItemActionListener(eventManager, itemProvider), this);
        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
        getServer().getPluginManager().registerEvents(new MenuListener(this), this);
        getServer().getPluginManager().registerEvents(new MenuManagerListener(), this);
        getServer().getPluginManager().registerEvents(menuManager, this);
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
        itemProvider.loadItems();
        eventManager.load();
    }

    private void loadManagers() {
        this.itemProvider = new ItemManager(this);
        this.eventManager = new EventManager(this);
        this.menuManager = new MenuManager();
    }

    private void loadFiles() {
        saveDefaultConfig();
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

    public static PlayerMenuUtility getPlayerMenuUtility(Player p) {
        if (!(playerMenuUtilityMap.containsKey(p))) {
            PlayerMenuUtility playerMenuUtility = new PlayerMenuUtility(p);
            playerMenuUtilityMap.put(p, playerMenuUtility);

            return playerMenuUtility;
        } else {
            return playerMenuUtilityMap.get(p);
        }
    }

    public static CustomItems getInstance() {
        return INSTANCE;
    }

    public MenuManager getMenuManager() {
        return menuManager;
    }

    public EventManager getEventManager() {
        return eventManager;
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
