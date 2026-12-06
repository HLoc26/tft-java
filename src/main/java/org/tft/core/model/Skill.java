package org.tft.core.model;

public interface Skill {
    String getName();
    int getManaCost();
    void cast(Champion caster, Champion target);
    boolean canBeCastBy(Champion caster);
    boolean canBeUsedOn(Champion target); //         return Objects.nonNull(target) && target.isAlive();
}
