package com.narxoz.rpg.raid.bridge.skill;

import com.narxoz.rpg.raid.bridge.effect.EffectImplementor;
import com.narxoz.rpg.raid.composite.CombatNode;
import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public class RaidWideSkill extends Skill {
    public RaidWideSkill(String name, int skillPower, EffectImplementor effectImplementor) {
        super(name, skillPower, effectImplementor);
    }

    @Override
    public void use(UnitLeaf caster, CombatNode targetNode) {
        List<UnitLeaf> aliveTargets = targetNode.getAliveUnits();
        if (aliveTargets.isEmpty()) {
            return;
        }

        System.out.println(caster.getName() + " uses " + getName() + " against the whole group " + targetNode.getNodeName());
        applyToTargets(caster, aliveTargets);
    }
}
