package org.tft;

import org.tft.core.model.*;
import org.tft.core.model.skill.championskill.Decimate;
import org.tft.core.model.skill.championskill.TheHextechUltimatum;
import org.tft.core.model.stat.ChampionStatBuilder;
import org.tft.core.model.stat.ChampionStats;
import org.tft.ui.ConsoleCombatRenderer;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final double TICK_SECONDS = 0.1;
    private static final int MAX_TICKS = 1000;
    private static final int FRAME_DELAY_MS = 100;
    private static final int MAX_VISIBLE_LOGS = 5;

    public static void main(String[] args) {

        ChampionStatBuilder camilleStatBuilder = new ChampionStatBuilder();
        ChampionStats camilleStats = camilleStatBuilder
                .setInitialHealth(550)
                .setMana(75, 125)
                .setAttackDamage(55)
                .setAbilityPower(100)
                .setAttackSpeed(0.6)
                .setArmor(30)
                .setMagicResistant(20)
                .build();
        Champion camille = new Champion("Camille", new TheHextechUltimatum(), camilleStats);

        ChampionStatBuilder dariusStatBuilder = new ChampionStatBuilder();
        ChampionStats dariusStats = dariusStatBuilder
                .setInitialHealth(600)
                .setMana(0, 100)
                .setAttackDamage(50)
                .setAbilityPower(100)
                .setAttackSpeed(0.5)
                .setArmor(40)
                .setMagicResistant(20)
                .build();

        Champion darius = new Champion("Darius", new Decimate(), dariusStats);

        ConsoleCombatRenderer renderer = new ConsoleCombatRenderer();
        Deque<String> recentLogs = new ArrayDeque<>();

        double camilleAttackGauge = 0.0;
        double dariusAttackGauge = 0.0;

        renderer.renderFrame(0.0, camille, camilleAttackGauge, darius, dariusAttackGauge,
                new ArrayList<>(recentLogs), true);

        int tick = 0;
        while (camille.isAlive() && darius.isAlive() && tick < MAX_TICKS) {
            tick++;

            double time = tick * TICK_SECONDS;

            if (camille.useSkill(darius)) {
                appendLog(recentLogs, String.format("[%.1fs] %s casts %s (%s HP: %d)",
                        time,
                        camille.getName(),
                        camille.getSkill().getName(),
                        darius.getName(),
                        darius.getStats().getCurrentHealth()));
                continue;
            }

            if (darius.useSkill(camille)) {
                appendLog(recentLogs, String.format("[%.1fs] %s casts %s (%s HP: %d)",
                        time,
                        darius.getName(),
                        darius.getSkill().getName(),
                        camille.getName(),
                        camille.getStats().getCurrentHealth()));
                continue;
            }

            camilleAttackGauge += camille.getStats().getCurrentAttackSpeed() * TICK_SECONDS;
            dariusAttackGauge += darius.getStats().getCurrentAttackSpeed() * TICK_SECONDS;

            if (camilleAttackGauge >= 1.0 && camille.isAlive() && darius.isAlive()) {
                camilleAttackGauge -= 1.0;
                appendLog(recentLogs, performAction(time, camille, darius));
            }

            if (dariusAttackGauge >= 1.0 && darius.isAlive() && camille.isAlive()) {
                dariusAttackGauge -= 1.0;
                appendLog(recentLogs, performAction(time, darius, camille));
            }

            renderer.renderFrame(time, camille, camilleAttackGauge, darius, dariusAttackGauge,
                    new ArrayList<>(recentLogs), true);

            try {
                Thread.sleep(FRAME_DELAY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        renderer.renderResult(camille, darius);
    }

    private static String performAction(double time, Champion attacker, Champion target) {
        if (attacker.doNormalAttack(target)) {
            return String.format("[%.1fs] %s hits %s (%s HP: %d)",
                    time,
                    attacker.getName(),
                    target.getName(),
                    target.getName(),
                    target.getStats().getCurrentHealth());
        }

        return String.format("[%.1fs] %s skips action", time, attacker.getName());
    }

    private static void appendLog(Deque<String> logs, String entry) {
        if (logs.size() >= MAX_VISIBLE_LOGS) {
            logs.removeFirst();
        }
        logs.addLast(entry);
    }
}
