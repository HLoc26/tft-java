package org.tft.core.model;

public record DamagePacket(
        int rawAmount,
        DamageType type,
        Champion attacker
) {
    public enum DamageType {
        PHYSICAL_DAMAGE,
        MAGIC_DAMAGE
    }
}
