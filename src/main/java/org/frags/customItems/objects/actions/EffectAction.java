package org.frags.customItems.objects.actions;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.frags.customItems.objects.Action;

public class EffectAction extends Action {

    private final PotionEffectType effect;
    private final int duration;
    private final int amplifier;

    private boolean ambient = true;
    private boolean particles = true;
    private boolean icon = true;

    public EffectAction(PotionEffectType effect, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
        this.effect = effect;
        this.duration = duration;
        this.amplifier = amplifier;
        this.ambient = ambient;
        this.particles = particles;
        this.icon = icon;
    }

    public EffectAction(PotionEffectType effect, int duration, int amplifier) {
        this.effect = effect;
        this.duration = duration;
        this.amplifier = amplifier;
    }

    @Override
    public boolean execute(Player player) {
        player.addPotionEffect(new PotionEffect(effect, duration, amplifier, ambient, particles, icon));
        return true;
    }
}
