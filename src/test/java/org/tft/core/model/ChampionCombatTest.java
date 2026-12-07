package org.tft.core.model;

import org.junit.jupiter.api.Test;
import org.tft.core.model.skill.championskill.Decimate;
import org.tft.core.model.skill.Skill;
import org.tft.core.model.skill.championskill.TheHextechUltimatum;
import org.tft.core.model.stat.ChampionStatBuilder;
import org.tft.core.model.stat.ChampionStats;
import org.tft.core.model.stat.ResourceStat;

import static org.junit.jupiter.api.Assertions.*;

class ChampionCombatTest {

    private Champion createChampion(String name, Skill skill, int health, int initialMana, int maxMana) {
        ChampionStats stats = new ChampionStatBuilder()
                .setInitialHealth(health)
                .setMana(initialMana, maxMana)
                .setAttackDamage(50)
                .setAbilityPower(100)
                .setAttackSpeed(0.6)
                .setArmor(20)
                .setMagicResistant(20)
                .build();
        return new Champion(name, skill, stats);
    }

    @Test
    void deadChampionCannotAttackOrUseSkill() {
        Champion attacker = createChampion("Camille", new TheHextechUltimatum(), 100, 125, 125);
        Champion target = createChampion("Darius", new Decimate(), 500, 0, 100);

        attacker.getStats().updateCurrentHealth(-100);
        assertFalse(attacker.isAlive());

        assertFalse(attacker.doNormalAttack(target));
        assertFalse(attacker.useSkill(target));
        assertEquals(500, target.getStats().getCurrentHealth());
    }

    @Test
    void selfCastSkillReturnsFalseAndDoesNotConsumeMana() {
        Champion camille = createChampion("Camille", new TheHextechUltimatum(), 500, 125, 125);

        assertFalse(camille.useSkill(camille));
        assertEquals(125, camille.getStats().getCurrentMana());
        assertEquals(500, camille.getStats().getCurrentHealth());
    }

    @Test
    void decimateHealsCasterWithoutExceedingMaxHealth() {
        Champion darius = createChampion("Darius", new Decimate(), 600, 100, 100);
        Champion target = createChampion("Camille", new TheHextechUltimatum(), 500, 0, 125);

        darius.getStats().updateCurrentHealth(-50);
        assertEquals(550, darius.getStats().getCurrentHealth());

        assertTrue(darius.useSkill(target));
        assertEquals(600, darius.getStats().getCurrentHealth());
    }

    @Test
    void resourceStatMaintainsBoundsOnModifyAndSetMax() {
        ResourceStat hp = new ResourceStat(500, 300);
        assertEquals(300, hp.getCurrent());

        hp.modify(999);
        assertEquals(500, hp.getCurrent());

        hp.modify(-999);
        assertEquals(0, hp.getCurrent());

        hp.modify(400);
        hp.setMax(250);
        assertEquals(250, hp.getMax());
        assertEquals(250, hp.getCurrent());

        hp.setMax(-10);
        assertEquals(0, hp.getMax());
        assertEquals(0, hp.getCurrent());
    }

    @Test
    void builderRejectsMissingRequiredStatsOrNegativeValues() {
        ChampionStatBuilder missingStats = new ChampionStatBuilder()
                .setInitialHealth(500);
        assertThrows(RuntimeException.class, missingStats::build);

        ChampionStatBuilder zeroHealth = new ChampionStatBuilder()
                .setInitialHealth(0)
                .setMana(0, 100)
                .setAttackDamage(50)
                .setAttackSpeed(0.6);
        assertThrows(IllegalStateException.class, zeroHealth::build);
    }
}
