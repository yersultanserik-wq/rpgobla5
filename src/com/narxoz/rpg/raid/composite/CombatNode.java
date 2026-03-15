package com.narxoz.rpg.raid.composite;

import java.util.List;

public interface CombatNode {
    String getNodeName();
    boolean isAlive();
    int getTotalHp();
    List<UnitLeaf> getAliveUnits();
    void printStructure(String indent);
}
