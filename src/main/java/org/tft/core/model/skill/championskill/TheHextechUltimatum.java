package org.tft.core.model.skill.championskill;

import org.tft.core.model.skill.AbstractDamageTargetedSkill;
import org.tft.core.model.skill.DamagePacket;

public class TheHextechUltimatum extends AbstractDamageTargetedSkill {
    public TheHextechUltimatum() {
        super("The Hextech Ultimatum", 125, DamagePacket.DamageType.MAGIC_DAMAGE, 2);
    }
}
