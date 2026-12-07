package org.tft.core.model.stat;

import java.util.Objects;

public class ChampionStats {

    public final static double DEFAULT_CRITICAL_RATE = 0.25;
    public final static double DEFAULT_CRITICAL_DAMAGE_MULTIPLIER = 1.5;
    public final static int DEFAULT_ABILITY_POWER = 100;

    private final ResourceStat health;
    private final ResourceStat mana;
    private final ModifiableStat<Integer> attackDamage;
    private final ModifiableStat<Integer> abilityPower;
    private final ModifiableStat<Integer> armor;
    private final ModifiableStat<Integer> magicResistant;
    private final ModifiableStat<Double> attackSpeed;

    private double criticalRate;
    private double criticalDamageMultiplier;

    ChampionStats(
            ResourceStat health,
            ResourceStat mana,
            ModifiableStat<Integer> attackDamage,
            ModifiableStat<Integer> abilityPower,
            ModifiableStat<Integer> armor,
            ModifiableStat<Integer> magicResistant,
            ModifiableStat<Double> attackSpeed,
            double criticalRate,
            double criticalDamageMultiplier) {
        this.health = Objects.requireNonNull(health, "health must not be null");
        this.mana = Objects.requireNonNull(mana, "mana must not be null");
        this.attackDamage = Objects.requireNonNull(attackDamage, "attackDamage must not be null");
        this.abilityPower = Objects.requireNonNull(abilityPower, "abilityPower must not be null");
        this.armor = Objects.requireNonNull(armor, "armor must not be null");
        this.magicResistant = Objects.requireNonNull(magicResistant, "magicResistant must not be null");
        this.attackSpeed = Objects.requireNonNull(attackSpeed, "attackSpeed must not be null");
        this.criticalRate = criticalRate;
        this.criticalDamageMultiplier = criticalDamageMultiplier;

        if(!StatValidator.validate(this)) {
            throw new IllegalStateException("Invalid stats");
        }
    }

    // ================================================
    // Health
    // ================================================

    public int getCurrentHealth() {
        return health.getCurrent();
    }

    public void updateCurrentHealth(int amount) {
        this.health.modify(amount);
    }

    public int getMaxHealth() {
        return health.getMax();
    }

    public void setMaxHealth(int health) {
        this.health.setMax(health);
    }

    public boolean isHealthEmpty() {
        return this.health.isEmpty();
    }

    public boolean isHealthFull() {
        return this.health.isFull();
    }

    // ================================================
    // Mana
    // ================================================

    public int getCurrentMana() {
        return mana.getCurrent();
    }

    public void updateCurrentMana(int amount) {
        this.mana.modify(amount);
    }

    public int getMaxMana() {
        return mana.getMax();
    }

    public void setMaxMana(int mana) {
        this.mana.setMax(mana);
    }

    public boolean isManaFull() {
        return this.mana.isFull();
    }

    public boolean isManaEmpty() {
        return this.mana.isEmpty();
    }

    public void resetMana() {
        this.mana.setCurrent(0);
    }

    // ================================================
    // Attack Damage
    // ================================================

    public int getCurrentAttackDamage() {
        return attackDamage.getCurrent();
    }

    public void setCurrentAttackDamage(int damage) {
        this.attackDamage.setCurrent(damage);
    }

    public int getBaseAttackDamage() {
        return attackDamage.getBase();
    }

    // ================================================
    // Ability Damage
    // ================================================

    public int getCurrentAbilityPower() {
        return abilityPower.getCurrent();
    }

    public void setCurrentAbilityPower(int abilityPower) {
        this.abilityPower.setCurrent(abilityPower);
    }

    public int getBaseAbilityPower() {
        return abilityPower.getBase();
    }

    // ================================================
    // Armor
    // ================================================

    public int getCurrentArmor() {
        return armor.getCurrent();
    }

    public void setCurrentArmor(int armor) {
        this.armor.setCurrent(armor);
    }

    public int getBaseArmor() {
        return armor.getBase();
    }

    // ================================================
    // Magic Resistant
    // ================================================

    public int getCurrentMagicResistant() {
        return magicResistant.getCurrent();
    }

    public void setCurrentMagicResistant(int magicResistant) {
        this.magicResistant.setCurrent(magicResistant);
    }

    public int getBaseMagicResistant() {
        return magicResistant.getBase();
    }

    // ================================================
    // Attack Speed
    // ================================================

    public double getCurrentAttackSpeed() {
        return attackSpeed.getCurrent();
    }

    public void setCurrentAttackSpeed(double attackSpeed) {
        this.attackSpeed.setCurrent(attackSpeed);
    }

    public double getBaseAttackSpeed() {
        return attackSpeed.getBase();
    }

    // ================================================
    // Critical Rate
    // ================================================

    public double getCriticalRate() {
        return criticalRate;
    }

    public void setCriticalRate(double criticalRate) {
        this.criticalRate = criticalRate;
    }

    // ================================================
    // Critical Damage
    // ================================================

    public double getCriticalDamageMultiplier() {
        return criticalDamageMultiplier;
    }

    public void setCriticalDamageMultiplier(double criticalDamageMultiplier) {
        this.criticalDamageMultiplier = criticalDamageMultiplier;
    }
}
