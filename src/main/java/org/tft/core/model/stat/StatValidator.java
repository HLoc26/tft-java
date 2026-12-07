package org.tft.core.model.stat;

import java.util.List;

public class StatValidator {

    public static boolean validate(ChampionStats stats) {
        if (stats == null) {
            return false;
        }

        List<Double> statsRequiresPositive = List.of(
                (double) stats.getMaxHealth(),
                (double) stats.getBaseAttackDamage(),
                stats.getBaseAttackSpeed()
        );

        if (!allPositive(statsRequiresPositive)) {
            return false;
        }

        int currHealth = stats.getCurrentHealth();
        int maxHealth = stats.getMaxHealth();
        if (currHealth < 0 || maxHealth < currHealth) {
            return false;
        }

        int maxMana = stats.getMaxMana();
        int currMana = stats.getCurrentMana();
        if (currMana < 0 || maxMana < currMana) {
            return false;
        }

        double critRate = stats.getCriticalRate();
        if (critRate < 0 || critRate > 1) {
            return false;
        }

        double critDmg = stats.getCriticalDamageMultiplier();
        return critDmg >= 1;
    }

    private static boolean allPositive(List<Double> stats) {
        return stats.stream().allMatch(value -> value != null && Double.isFinite(value) && value > 0);
    }
}
