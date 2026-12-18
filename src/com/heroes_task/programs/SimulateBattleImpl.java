
package com.heroes_task.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class SimulateBattleImpl implements SimulateBattle {

    private PrintBattleLog printBattleLog;

    @Override
    public void simulate(Army playerArmy, Army computerArmy)
            throws InterruptedException {

        Comparator<Unit> comparator =
                Comparator.comparingInt(Unit::getBaseAttack).reversed();

        int round = 0;

        while (true) {

            List<Unit> playerUnits = getAliveUnits(playerArmy);
            List<Unit> computerUnits = getAliveUnits(computerArmy);

            if (playerUnits.isEmpty() || computerUnits.isEmpty()) {
                System.out.println("Battle is over!");
                return;
            }

            PriorityQueue<Unit> playerQueue =
                    new PriorityQueue<>(comparator);

            PriorityQueue<Unit> computerQueue =
                    new PriorityQueue<>(comparator);

            playerQueue.addAll(playerUnits);
            computerQueue.addAll(computerUnits);

            boolean attackPerformed = false;

            while (!playerQueue.isEmpty() || !computerQueue.isEmpty()) {

                if (!playerQueue.isEmpty()) {
                    Unit unit = playerQueue.poll();

                    if (unit.isAlive()) {
                        Unit target = unitAttack(unit);

                        if (target != null && target != unit) {
                            attackPerformed = true;

                            if (!target.isAlive()) {
                                computerQueue.remove(target);
                            }
                        }
                    }
                }

                if (!computerQueue.isEmpty()) {
                    Unit unit = computerQueue.poll();

                    if (unit.isAlive()) {
                        Unit target = unitAttack(unit);

                        if (target != null && target != unit) {
                            attackPerformed = true;

                            if (!target.isAlive()) {
                                playerQueue.remove(target);
                            }
                        }
                    }
                }
            }

            round++;

            playerUnits = getAliveUnits(playerArmy);
            computerUnits = getAliveUnits(computerArmy);

            System.out.println();
            System.out.println("Round " + round + " is over!");
            System.out.println("Player army has "
                    + playerUnits.size() + " units");
            System.out.println("Computer army has "
                    + computerUnits.size() + " units");
            System.out.println();

            if (playerUnits.isEmpty() || computerUnits.isEmpty()) {
                System.out.println("Battle is over!");
                return;
            }

            if (!attackPerformed) {
                System.out.println(
                        "Battle stopped: no possible attacks."
                );
                return;
            }
        }
    }

    private List<Unit> getAliveUnits(Army army) {
        return army.getUnits().stream()
                .filter(Unit::isAlive)
                .toList();
    }

    private Unit unitAttack(Unit unit) throws InterruptedException {
        Unit target = unit.getProgram().attack();
        printBattleLog.printBattleLog(unit, target);
        return target;
    }
}
