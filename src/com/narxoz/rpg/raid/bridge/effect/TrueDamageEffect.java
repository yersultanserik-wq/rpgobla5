package com.narxoz.rpg.raid.bridge.effect;

import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public class TrueDamageEffect implements EffectImplementor {
    @Override
    public String getEffectName() {
        return "TrueDamage";
    }

    @Override
    public void apply(UnitLeaf caster, List<UnitLeaf> targets, int skillPower) {
        if (targets.isEmpty()) {
            return;
        }

        int trueDamage = caster.getRawAttack() + skillPower;
        System.out.println(caster.getName() + " inflicts true damage on " + targets.size() + " target(s) for " + trueDamage + " each");
        for (UnitLeaf target : targets) {
            target.receiveTrueDamage(trueDamage);
            System.out.println(" -> " + target.getName() + " HP now " + target.getHp());
        }
    }
}
