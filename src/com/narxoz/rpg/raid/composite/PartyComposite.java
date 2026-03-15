package com.narxoz.rpg.raid.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PartyComposite implements CombatNode {
    private final String name;
    private final List<CombatNode> children = new ArrayList<>();

    public PartyComposite(String name) {
        this.name = name;
    }

    public void add(CombatNode node) {
        children.add(node);
    }

    public void remove(CombatNode node) {
        children.remove(node);
    }

    public List<CombatNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getNodeName() {
        return name;
    }

    @Override
    public boolean isAlive() {
        return getAliveUnits().stream().anyMatch(UnitLeaf::isAlive);
    }

    @Override
    public int getTotalHp() {
        return getAliveUnits().stream().mapToInt(UnitLeaf::getHp).sum();
    }

    @Override
    public List<UnitLeaf> getAliveUnits() {
        List<UnitLeaf> alive = new ArrayList<>();
        for (CombatNode child : children) {
            alive.addAll(child.getAliveUnits());
        }
        return alive;
    }

    @Override
    public void printStructure(String indent) {
        System.out.println(indent + "+ " + name + " (total HP=" + getTotalHp() + ")");
        for (CombatNode child : children) {
            child.printStructure(indent + "  ");
        }
    }
}
