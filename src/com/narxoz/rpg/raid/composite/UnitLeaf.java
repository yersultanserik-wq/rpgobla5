package com.narxoz.rpg.raid.composite;

import com.narxoz.rpg.adapter.Combatant;
import com.narxoz.rpg.raid.bridge.skill.Skill;

import java.util.Collections;
import java.util.List;

public class UnitLeaf implements CombatNode {
    private final Combatant combatant;
    private final Skill skill;

    public UnitLeaf(Combatant combatant, Skill skill) {
        this.combatant = combatant;
        this.skill = skill;
    }

    public String getName() {
        return combatant.name();
    }

    public int getHp() {
        return combatant.hp();
    }

    public int getRawAttack() {
        return combatant.dealDamage();
    }

    public int getDefense() {
        return combatant.defense();
    }

    public Skill getSkill() {
        return skill;
    }

    public void performAction(CombatNode targetNode) {
        if (!isAlive()) {
            return;
        }
        skill.use(this, targetNode);
    }

    public void receiveDamage(int rawDamage) {
        combatant.takeDamage(rawDamage);
    }

    public void receiveTrueDamage(int amount) {
        combatant.takeDamage(amount + getDefense());
    }

    @Override
    public String getNodeName() {
        return getName();
    }

    @Override
    public boolean isAlive() {
        return combatant.alive();
    }

    @Override
    public int getTotalHp() {
        return getHp();
    }

    @Override
    public List<UnitLeaf> getAliveUnits() {
        return isAlive() ? Collections.singletonList(this) : Collections.emptyList();
    }

    @Override
    public void printStructure(String indent) {
        String status = isAlive() ? "HP=" + getHp() : "DEAD";
        System.out.println(indent + "- " + getName() + " [" + status + "] uses " + skill.describe());
    }
}
