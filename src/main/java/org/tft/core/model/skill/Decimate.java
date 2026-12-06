package org.tft.core.model.skill;

import org.tft.core.model.AbstractDamageTargetedSkill;
import org.tft.core.model.Champion;
import org.tft.core.model.DamagePacket;
import org.tft.core.model.Skill;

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
