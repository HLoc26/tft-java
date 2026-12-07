package org.tft.core.model.skill.championskill;

import org.tft.core.model.Champion;
import org.tft.core.model.skill.AbstractDamageTargetedSkill;
import org.tft.core.model.skill.DamagePacket;

public class Decimate extends AbstractDamageTargetedSkill {
    public Decimate() {
        super("Decimate", 100, DamagePacket.DamageType.PHYSICAL_DAMAGE, 1.5);
    }

    @Override
    protected void onAfterCast(Champion caster, Champion target) {
        if(caster.isAlive()) {
            caster.getStats().updateCurrentHealth(+100);
        }
    }
}
