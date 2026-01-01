package org.frags.customItems.managers;

import org.bukkit.configuration.ConfigurationSection;
import org.frags.customItems.CustomItems;
import org.frags.customItems.objects.Action;
import org.frags.customItems.objects.ItemFunctions;
import org.frags.customItems.objects.factories.ActionFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventManager {

    private final CustomItems plugin;
    private final Map<String, Map<String, List<Action>>> eventsMap = new HashMap<>();

    public EventManager(CustomItems plugin) {
        this.plugin = plugin;
        load();
    }


    public void load() {
        eventsMap.clear();
        for (String eventKey : plugin.getConfig().getConfigurationSection("events").getKeys(false)) {
            ConfigurationSection eventSection = plugin.getConfig().getConfigurationSection("events." + eventKey);
            if (eventSection == null) continue;
            Map<String, List<Action>> itemAction = new HashMap<>();

            for (String itemId : eventSection.getKeys(false)) {
                List<String> rawActions = eventSection.getStringList(itemId);

                List<Action> actions = ActionFactory.parse(rawActions);
                itemAction.put(itemId, actions);
            }

            eventsMap.put(eventKey.toLowerCase(), itemAction);
        }
    }

    public List<Action> getActions(String eventKey, String itemId) {
        Map<String, List<Action>> itemAction = eventsMap.get(eventKey.toLowerCase());
        if (itemAction == null) return null;
        return itemAction.get(itemId);
    }
}
