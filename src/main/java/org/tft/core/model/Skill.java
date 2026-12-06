package org.tft.core.model;

public interface Skill {
    String getName();
    int getManaCost();
    void cast(Champion caster, Champion target);
    boolean canCast(Champion caster, Champion target);
}