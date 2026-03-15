package com.narxoz.rpg.raid;

import com.narxoz.rpg.raid.composite.CombatNode;
import com.narxoz.rpg.raid.composite.UnitLeaf;

public class RaidEngine {
    public void raidBattle(CombatNode attackers, CombatNode defenders) {
        System.out.println("\n=== RAID BATTLE START ===");
        System.out.println(attackers.getNodeName() + " vs " + defenders.getNodeName());

        int round = 1;
        while (attackers.isAlive() && defenders.isAlive()) {
            System.out.println("\n-- Raid Round " + round + " --");
            resolveTeamTurn(attackers, defenders);
            if (!defenders.isAlive()) {
                break;
            }

            resolveTeamTurn(defenders, attackers);
            printStatus(attackers, defenders);
            round++;
        }

        System.out.println("\n=== RAID RESULT ===");
        if (attackers.isAlive()) {
            System.out.println("Winner: " + attackers.getNodeName());
        } else {
            System.out.println("Winner: " + defenders.getNodeName());
        }
        System.out.println("=== RAID BATTLE END ===\n");
    }

    private void resolveTeamTurn(CombatNode actingTeam, CombatNode targetTeam) {
        for (UnitLeaf unit : actingTeam.getAliveUnits()) {
            if (!targetTeam.isAlive()) {
                return;
            }
            unit.performAction(targetTeam);
        }
    }

    private void printStatus(CombatNode a, CombatNode b) {
        System.out.println("Status: " + a.getNodeName() + " total HP=" + a.getTotalHp()
                + " | " + b.getNodeName() + " total HP=" + b.getTotalHp());
    }
}
