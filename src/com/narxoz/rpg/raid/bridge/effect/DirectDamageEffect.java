package com.narxoz.rpg.raid.bridge.effect;

import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public class DirectDamageEffect implements EffectImplementor {
    @Override
    public String getEffectName() {
        return "DirectDamage";
    }

    @Override
    public void apply(UnitLeaf caster, List<UnitLeaf> targets, int skillPower) {
        if (targets.isEmpty()) {
            return;
        }

        UnitLeaf target = targets.get(0);
        int rawDamage = caster.getRawAttack() + skillPower;

        System.out.println(caster.getName() + " channels direct damage into " + target.getName() + " for raw " + rawDamage);
        target.receiveDamage(rawDamage);
        System.out.println(" -> " + target.getName() + " HP now " + target.getHp());
    }
}
