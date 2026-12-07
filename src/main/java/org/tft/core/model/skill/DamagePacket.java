package org.tft.core.model.skill;

import org.tft.core.model.Champion;

import java.util.Objects;

public record DamagePacket(
        int rawAmount,
        DamageType type,
        Champion attacker
) {
    public DamagePacket {
        if(rawAmount < 0) {
            throw new IllegalArgumentException("damage must be non-negative");
        }
        Objects.requireNonNull(type, "damage type must not be null");
        Objects.requireNonNull(attacker, "attacker must not be null");
    }

    public enum DamageType {
        PHYSICAL_DAMAGE,
        MAGIC_DAMAGE
    }
}
