package org.frags.customItems.objects.actions;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.frags.customItems.objects.Action;

public class MessageAction extends Action {

    private final Component message;

    public MessageAction(Component message) {
        this.message = message;
    }

    @Override
    public boolean execute(Player player) {
        player.sendMessage(message);
        return true;
    }
}
