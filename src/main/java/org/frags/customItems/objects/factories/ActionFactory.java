package org.frags.customItems.objects.factories;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.frags.customItems.CustomItems;
import org.frags.customItems.objects.Action;
import org.frags.customItems.objects.actions.CommandAction;
import org.frags.customItems.objects.actions.EffectAction;
import org.frags.customItems.objects.actions.MessageAction;
import org.frags.customItems.objects.actions.SoundAction;

import java.util.ArrayList;
import java.util.List;

public class ActionFactory {

    private final static MiniMessage miniMessage = MiniMessage.miniMessage();

    public static List<Action> parse(List<String> list) {
        List<Action> actions = new ArrayList<>();
        for (String line : list) {
            actions.add(parse(line));
        }

        return actions;
    }

    public static Action parse(String configLine) {
        if (configLine.startsWith("[console]")) {
            //[console]gamemode 1 %player%
            String cmd = configLine.replace("[console]", "");
            return new CommandAction(cmd, true);
        }

        if (configLine.startsWith("[player]")) {
            //[player]rtp
            String cmd = configLine.replace("[player]", "");
            return new CommandAction(cmd, false);
        }

        if (configLine.startsWith("[sound]")) {
            //[sound]SOUND_NAME,vol,pitch
            String[] parts = configLine.replace("[sound]", "").split(",");
            try {
                String soundName = parts[0].trim().toLowerCase();
                NamespacedKey key = NamespacedKey.minecraft(soundName.replace(":", "."));
                Sound sound = Registry.SOUNDS.get(key);

                if (sound == null) {
                    CustomItems.INSTANCE.getLogger().warning("Sound not found in registry: " + soundName);
                    return null;
                }

                float vol = parts.length > 1 ? Float.parseFloat(parts[1]) : 1.0f;
                float pitch = parts.length > 2 ? Float.parseFloat(parts[2]) : 1.0f;
                return new SoundAction(sound, vol, pitch);
            } catch (Exception ex) {
                Bukkit.getLogger().warning("[sound] is not a valid sound");
                return null;
            }
        }

        if (configLine.startsWith("[message]")) {
            //[message]<red>Hello!
            String message =  configLine.replace("[message]", "");
            return new MessageAction(miniMessage.deserialize(message));
        }

        if (configLine.startsWith("message:")) {
            String message = configLine.replace("message:", "");
            return new MessageAction(miniMessage.deserialize(message));
        }

        if (configLine.startsWith("[effect]")) {
            //[effect]NAME,duration,amplifier,ambient,particles,icon
            //[effect]speed,200,1,false,true,true
            String[] parts = configLine.replace("[effect]", "").split(",");

            try {
                String effectName = parts[0].trim().toLowerCase();

                NamespacedKey key = NamespacedKey.minecraft(effectName.replace(":", "."));
                PotionEffectType type = Registry.POTION_EFFECT_TYPE.get(key);

                if (type == null) {
                    CustomItems.INSTANCE.getLogger().warning("PotionEffectType not found: " + effectName);
                    return null;
                }

                int duration = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 200;
                int amplifier = parts.length > 2 ? Integer.parseInt(parts[2].trim()) : 0;

                boolean ambient = parts.length <= 3 || Boolean.parseBoolean(parts[3].trim());
                boolean particles = parts.length <= 4 || Boolean.parseBoolean(parts[4].trim());
                boolean icon = parts.length <= 5 || Boolean.parseBoolean(parts[5].trim());

                return new EffectAction(type, duration, amplifier, ambient, particles, icon);
            } catch (Exception ex) {
                CustomItems.INSTANCE.getLogger().warning("Error parsing [effect] line: " + configLine);
                return null;
            }
        }

        return null;
    }
}
