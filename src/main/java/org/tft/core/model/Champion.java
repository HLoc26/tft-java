package org.tft.core.model;

import org.tft.core.model.skill.DamagePacket;
import org.tft.core.model.skill.Skill;
import org.tft.core.model.stat.ChampionStats;

import java.util.Objects;

public class Champion {
    private final String name;

    private Skill skill;
    private final ChampionStats stats;

    public Champion(String name, Skill skill, ChampionStats stats) {
        this.name = Objects.requireNonNull(name.strip(), "name must not be null");
        this.skill = Objects.requireNonNull(skill, "skill must not be null");
        this.stats = Objects.requireNonNull(stats, "stats must not be null");
    }

    public boolean doNormalAttack(Champion target) {
        boolean attackSucceed = false;
        if (Champion.isAvailable(target) && Champion.isAvailable(this) && !isSelf(target)) {
            DamagePacket damage = new DamagePacket(
                    this.stats.getCurrentAttackDamage(),
                    DamagePacket.DamageType.PHYSICAL_DAMAGE,
                    this);
            target.receiveDamage(damage);
            attackSucceed = true;
        }

        if(attackSucceed) {
            this.stats.updateCurrentMana(10); // Later on, update based on trait
            return true;
        }
        return false;
    }

    public boolean useSkill(Champion target) {
        if (skill.canCast(this, target)) {
            this.skill.cast(this, target);
            return true;
        }
        return false;
    }

    public void receiveDamage(DamagePacket damage) {
        if(!this.isAlive() || Objects.isNull(damage) || isSelf(damage.attacker())) return;
        int actualDamage = calculateActualDamage(damage);
        this.stats.updateCurrentHealth(-actualDamage);
        if (!this.getStats().isHealthEmpty()) {
            int manaReceived = Math.min(42, (int) Math.floor(0.01 * damage.rawAmount() + 0.07 * actualDamage));
            this.stats.updateCurrentMana(manaReceived);
        }
    }

    public boolean isAlive() {
        return !this.getStats().isHealthEmpty();
    }

    private int calculateActualDamage(DamagePacket damage) {
        double damageMultiplier = calculateDamageMultiplier(damage);
        return (int) Math.floor(damage.rawAmount() * damageMultiplier);
    }

    private double calculateDamageMultiplier(DamagePacket damage) {
        int defense = Math.max(switch (damage.type()) {
            case PHYSICAL_DAMAGE -> this.stats.getCurrentArmor();
            case MAGIC_DAMAGE -> this.stats.getCurrentMagicResistant();
        }, 0);

        return 100.0 / (100.0 + defense);
    }

    private boolean isSelf(Champion champion) {
        return Objects.equals(this, champion);
    }

    public String getName() {
        return name;
    }

    public Skill getSkill() {
        return skill;
    }

    public ChampionStats getStats() {
        return stats;
    }

    public static boolean isAvailable(Champion target) {
        return Objects.nonNull(target) && target.isAlive();
    }
}
