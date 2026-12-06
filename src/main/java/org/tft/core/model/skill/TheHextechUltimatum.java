package org.tft.core.model.skill;

import org.tft.core.model.AbstractDamageTargetedSkill;
import org.tft.core.model.Champion;
import org.tft.core.model.DamagePacket;
import org.tft.core.model.Skill;

public class TheHextechUltimatum extends AbstractDamageTargetedSkill {
    public TheHextechUltimatum() {
        super("The Hextech Ultimatum", 125, DamagePacket.DamageType.MAGIC_DAMAGE, 2);
    }
}
