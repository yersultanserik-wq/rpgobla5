package com.narxoz.rpg.raid.bridge.effect;

import com.narxoz.rpg.raid.composite.UnitLeaf;

import java.util.List;

public interface EffectImplementor {
    String getEffectName();
    void apply(UnitLeaf caster, List<UnitLeaf> targets, int skillPower);
}
