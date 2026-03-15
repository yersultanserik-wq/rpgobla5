package com.narxoz.rpg.raid.bridge.effect;

import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public class SplashDamageEffect implements EffectImplementor {
    @Override
    public String getEffectName() {
        return "SplashDamage";
    }

    @Override
    public void apply(UnitLeaf caster, List<UnitLeaf> targets, int skillPower) {
        if (targets.isEmpty()) {
            return;
        }

        int rawDamage = Math.max(1, (caster.getRawAttack() + skillPower) / 2);
        System.out.println(caster.getName() + " unleashes splash damage on " + targets.size() + " target(s) for raw " + rawDamage + " each");
        for (UnitLeaf target : targets) {
            target.receiveDamage(rawDamage);
            System.out.println(" -> " + target.getName() + " HP now " + target.getHp());
        }
    }
}
