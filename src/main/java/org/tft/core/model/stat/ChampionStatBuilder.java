package org.tft.core.model.stat;

public class ChampionStatBuilder {
    private ResourceStat health;
    private ResourceStat mana;
    private ModifiableStat<Integer> attackDamage;
    private ModifiableStat<Integer> abilityPower = new ModifiableStat<>(ChampionStats.DEFAULT_ABILITY_POWER);
    private ModifiableStat<Integer> armor = new ModifiableStat<>(0);
    private ModifiableStat<Integer> magicResistant = new ModifiableStat<>(0);
    private ModifiableStat<Double> attackSpeed;
    private double criticalRate = ChampionStats.DEFAULT_CRITICAL_RATE;
    private double criticalDamageMultiplier = ChampionStats.DEFAULT_CRITICAL_DAMAGE_MULTIPLIER;

    public ChampionStatBuilder setInitialHealth(int initialHealth) {
        this.health = new ResourceStat(initialHealth, initialHealth);
        return this;
    }

    public ChampionStatBuilder setMana(int initialMana, int maxMana) {
        this.mana = new ResourceStat(maxMana, initialMana);
        return this;
    }

    public ChampionStatBuilder setAttackDamage(int initialAD) {
        this.attackDamage = new ModifiableStat<>(initialAD, initialAD);
        return this;
    }

    public ChampionStatBuilder setAbilityPower(int initialAP) {
        this.abilityPower = new ModifiableStat<>(initialAP);
        return this;
    }

    public ChampionStatBuilder setArmor(int initialArmor) {
        this.armor = new ModifiableStat<>(initialArmor);
        return this;
    }

    public ChampionStatBuilder setMagicResistant(int initialMR) {
        this.magicResistant = new ModifiableStat<>(initialMR);
        return this;
    }

    public ChampionStatBuilder setAttackSpeed(double initialAS) {
        this.attackSpeed = new ModifiableStat<>(initialAS);
        return this;
    }

    public ChampionStatBuilder setCriticalRate(double criticalRate) {
        this.criticalRate = criticalRate;
        return this;
    }

    public ChampionStatBuilder setCriticalDamageMultiplier(double criticalDamageMultiplier) {
        this.criticalDamageMultiplier = criticalDamageMultiplier;
        return this;
    }

    public ChampionStats build() {
        return new ChampionStats(
                this.health,
                this.mana,
                this.attackDamage,
                this.abilityPower,
                this.armor,
                this.magicResistant,
                this.attackSpeed,
                this.criticalRate,
                this.criticalDamageMultiplier
        );
    }
}
