package org.tft.core.model.skill;

import org.tft.core.model.Champion;

import java.util.Objects;

public abstract class AbstractTargetedSkill implements Skill {
    private final String name;
    private final int manaCost;

    protected AbstractTargetedSkill(String name, int manaCost) {
        this.name = Objects.requireNonNull(name);
        this.manaCost = Math.max(manaCost, 0);
    }

    @Override
    public boolean canCast(Champion caster, Champion target) {
        return Champion.isAvailable(caster)
                && Champion.isAvailable(target)
                && !caster.equals(target)
                && caster.getStats().getCurrentMana() >= this.getManaCost();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }
}
