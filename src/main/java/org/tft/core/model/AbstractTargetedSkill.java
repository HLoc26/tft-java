package org.tft.core.model;

import java.util.Objects;

public abstract class AbstractTargetedSkill implements Skill {
    private final String name;
    private final int manaCost;

    protected AbstractTargetedSkill(String name, int manaCost) {
        this.name = Objects.requireNonNull(name);
        this.manaCost = Math.max(manaCost, 0);
    }

    @Override
    public boolean canBeCastBy(Champion caster) {
        return Champion.isAvailable(caster) && caster.getStats().getCurrentMana() >= this.manaCost;
    }

    @Override
    public boolean canBeUsedOn(Champion target) {
        return Champion.isAvailable(target);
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
