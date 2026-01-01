package org.frags.customItems.menu;

import org.bukkit.entity.Player;

public class PlayerMenuUtility {

    private Player player;

    public PlayerMenuUtility(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }
}
