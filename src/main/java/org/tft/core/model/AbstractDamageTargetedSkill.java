package org.tft.core.model;

import java.util.Objects;

public abstract class AbstractDamageTargetedSkill extends AbstractTargetedSkill{
    private final DamagePacket.DamageType damageType;
    private final double damageRatio;

    protected AbstractDamageTargetedSkill(String name, int manaCost, DamagePacket.DamageType damageType, double damageRatio) {
        super(name, manaCost);
        this.damageType = Objects.requireNonNull(damageType, "damageType must not be null");
        this.damageRatio = Math.max(damageRatio, 0);
    }

    @Override
    public final void cast(Champion caster, Champion target) {
        if(canBeCastBy(caster) && canBeUsedOn(target)) {
            int rawAmount = switch (this.getDamageType()) {
                case PHYSICAL_DAMAGE -> caster.getStats().getCurrentAttackDamage();
                case MAGIC_DAMAGE -> caster.getStats().getCurrentAbilityPower();
            };
            int calculatedDamage = (int) Math.floor(rawAmount * this.getDamageRatio());
            DamagePacket damage = new DamagePacket(calculatedDamage, this.getDamageType(), caster);
            caster.getStats().updateCurrentMana(-this.getManaCost());
            target.receiveDamage(damage);
            onAfterCast(caster, target);
        }
    }

    public DamagePacket.DamageType getDamageType() {
        return damageType;
    }

    public double getDamageRatio() {
        return damageRatio;
    }

    protected void onAfterCast(Champion caster, Champion target) {
    }

    @Override
    public boolean canBeUsedOn(Champion target) {

        return super.canBeUsedOn(target);
    }
}
