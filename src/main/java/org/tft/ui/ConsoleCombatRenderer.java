package org.tft.ui;

import org.tft.core.model.Champion;

import java.util.List;

/**
 * Renders the head-to-head combat state in pure ASCII for console output.
 */
public class ConsoleCombatRenderer {

    private static final int BAR_WIDTH = 20;
    private static final int CARD_WIDTH = 62;

    /**
     * Clears the console (via ANSI escape codes) and draws a full combat frame.
     */
    public void renderFrame(
            double elapsedSeconds,
            Champion left,
            double leftAttackGauge,
            Champion right,
            double rightAttackGauge,
            List<String> recentLogs,
            boolean clearScreen) {
        if (clearScreen) {
            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();
        }

        StringBuilder sb = new StringBuilder();
        String border = "+" + "-".repeat(CARD_WIDTH - 2) + "+";

        sb.append(border).append('\n');
        sb.append(formatCenteredLine(String.format("TFT HEADLESS ARENA  |  TIME: %5.1fs", elapsedSeconds))).append('\n');
        sb.append(border).append('\n');

        appendChampionBlock(sb, left, leftAttackGauge);
        sb.append(formatCenteredLine("VS")).append('\n');
        appendChampionBlock(sb, right, rightAttackGauge);

        sb.append(border).append('\n');
        sb.append(formatLeftLine("COMBAT LOG:")).append('\n');
        if (recentLogs.isEmpty()) {
            sb.append(formatLeftLine("  (Waiting for first strike...)")).append('\n');
        } else {
            for (String log : recentLogs) {
                sb.append(formatLeftLine("  > " + log)).append('\n');
            }
        }
        sb.append(border).append('\n');

        System.out.print(sb);
    }

    /**
     * Renders the final combat outcome banner.
     */
    public void renderResult(Champion left, Champion right) {
        String border = "+" + "=".repeat(CARD_WIDTH - 2) + "+";
        String resultText;
        if (left.isAlive() && !right.isAlive()) {
            resultText = "VICTORY: " + left.getName().toUpperCase();
        } else if (right.isAlive() && !left.isAlive()) {
            resultText = "VICTORY: " + right.getName().toUpperCase();
        } else {
            resultText = "RESULT: DRAW / TIMEOUT";
        }

        System.out.println(border);
        System.out.println(formatCenteredLine(resultText));
        System.out.println(border);
    }

    private void appendChampionBlock(StringBuilder sb, Champion champion, double attackGauge) {
        String status = champion.isAlive() ? "ALIVE" : "KO";
        String header = String.format(
                "%s [%s]  |  AS: %.2f  AD: %d  AP: %d",
                champion.getName(),
                status,
                champion.getStats().getCurrentAttackSpeed(),
                champion.getStats().getCurrentAttackDamage(),
                champion.getStats().getCurrentAbilityPower());
        sb.append(formatLeftLine(header)).append('\n');

        int hp = champion.getStats().getCurrentHealth();
        int maxHp = champion.getStats().getMaxHealth();
        String hpBar = buildBar(hp, maxHp, '#', '.');
        sb.append(formatLeftLine(String.format("HP  [%s] %4d/%-4d", hpBar, hp, maxHp))).append('\n');

        int mana = champion.getStats().getCurrentMana();
        int maxMana = champion.getStats().getMaxMana();
        String manaBar = buildBar(mana, maxMana, '=', '.');
        sb.append(formatLeftLine(String.format("MP  [%s] %4d/%-4d", manaBar, mana, maxMana))).append('\n');

        int gaugePercent = (int) Math.round(Math.max(0.0, Math.min(1.0, attackGauge)) * 100);
        String atkBar = buildGaugeBar(attackGauge);
        sb.append(formatLeftLine(String.format("ATK [%s] %3d%%", atkBar, gaugePercent))).append('\n');
    }

    private String buildBar(int current, int max, char fillChar, char emptyChar) {
        if (max <= 0) {
            return String.valueOf(emptyChar).repeat(BAR_WIDTH);
        }
        double ratio = Math.max(0.0, Math.min(1.0, (double) current / max));
        int filled = (int) Math.round(ratio * BAR_WIDTH);
        return String.valueOf(fillChar).repeat(filled)
                + String.valueOf(emptyChar).repeat(BAR_WIDTH - filled);
    }

    private String buildGaugeBar(double gauge) {
        double clamped = Math.max(0.0, Math.min(1.0, gauge));
        int filled = (int) Math.round(clamped * BAR_WIDTH);
        if (filled <= 0) {
            return ".".repeat(BAR_WIDTH);
        }
        if (filled >= BAR_WIDTH) {
            return "=".repeat(BAR_WIDTH);
        }
        return "=".repeat(filled - 1) + ">" + ".".repeat(BAR_WIDTH - filled);
    }

    private String formatLeftLine(String content) {
        int innerWidth = CARD_WIDTH - 4;
        String truncated = content.length() > innerWidth
                ? content.substring(0, innerWidth - 3) + "..."
                : content;
        return "| " + truncated + " ".repeat(innerWidth - truncated.length()) + " |";
    }

    private String formatCenteredLine(String content) {
        int innerWidth = CARD_WIDTH - 4;
        String truncated = content.length() > innerWidth
                ? content.substring(0, innerWidth)
                : content;
        int leftPad = (innerWidth - truncated.length()) / 2;
        int rightPad = innerWidth - truncated.length() - leftPad;
        return "| " + " ".repeat(leftPad) + truncated + " ".repeat(rightPad) + " |";
    }
}
