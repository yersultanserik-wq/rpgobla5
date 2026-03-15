package com.narxoz.rpg.raid.bridge.skill;

import com.narxoz.rpg.raid.bridge.effect.EffectImplementor;
import com.narxoz.rpg.raid.composite.CombatNode;
import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public abstract class Skill {
    private final String name;
    private final int skillPower;
    private final EffectImplementor effectImplementor;

    protected Skill(String name, int skillPower, EffectImplementor effectImplementor) {
        this.name = name;
        this.skillPower = skillPower;
        this.effectImplementor = effectImplementor;
    }

    public String getName() {
        return name;
    }

    public int getSkillPower() {
        return skillPower;
    }

    public EffectImplementor getEffectImplementor() {
        return effectImplementor;
    }

    public String describe() {
        return name + " + " + effectImplementor.getEffectName();
    }

    public abstract void use(UnitLeaf caster, CombatNode targetNode);

    protected void applyToTargets(UnitLeaf caster, List<UnitLeaf> targets) {
        effectImplementor.apply(caster, targets, skillPower);
    }
}
