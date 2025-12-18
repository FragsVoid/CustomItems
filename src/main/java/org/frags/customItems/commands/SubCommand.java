package org.frags.customItems.commands;

import org.bukkit.entity.Player;
import org.frags.customItems.CustomItems;

public abstract class SubCommand {

    public abstract String getName();

    public abstract String getDescription();

    public abstract String getSyntax();

    public abstract boolean hasPermission(Player player);

    public abstract void perform(CustomItems plugin, Player player, String[] args);
}
