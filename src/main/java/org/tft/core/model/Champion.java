package org.tft.core.model;

import java.util.Objects;

public class Champion {
    private final String name;

    private Skill skill;
    private final ChampionStats stats;

    public Champion(String name, Skill skill, ChampionStats stats) {
        this.name = name;
        this.skill = skill;
        this.stats = stats;
    }

    public void doNormalAttack(Champion target) {
        boolean attackSucceed = false;
        if (Champion.isAvailable(target) && !isSelf(target) && this.isAlive()) {
            DamagePacket damage = new DamagePacket(
                    this.stats.getCurrentAttackDamage(),
                    DamagePacket.DamageType.PHYSICAL_DAMAGE,
                    this);
            target.receiveDamage(damage);
            attackSucceed = true;
        }

        if(attackSucceed) {
            this.stats.updateCurrentMana(5); // Later on, update based on trait
        }
    }

    public void useSkill(Champion target) {
        if (skill.canBeUsedOn(target) && skill.canBeCastBy(this) && this.isAlive()) {
            this.skill.cast(this, target);
        }
    }

    public void receiveDamage(DamagePacket damage) {
        if(!this.isAlive() || isSelf(damage.attacker())) return;
        this.stats.updateCurrentHealth(-calculateActualDamage(damage));
        if (!this.getStats().isHealthEmpty()) {
            this.stats.updateCurrentMana(3); // TODO: IDK, just leave it like this for now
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
