package com.heroes_task.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SuitableForAttackUnitsFinderImpl
        implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(
            List<List<Unit>> unitsByRow,
            boolean isLeftArmyTarget) {

        List<Unit> suitableUnits = new ArrayList<>();

        int frontRow = isLeftArmyTarget
                ? unitsByRow.size() - 1
                : 0;

        int direction = isLeftArmyTarget ? -1 : 1;

        for (int i = 0; i < unitsByRow.size(); i++) {

            List<Unit> currentRow = unitsByRow.get(i);

            Set<Integer> occupiedPositions = new HashSet<>();

            if (i != frontRow) {

                int blockingRowIndex = i - direction;

                if (blockingRowIndex >= 0
                        && blockingRowIndex < unitsByRow.size()) {

                    for (Unit other : unitsByRow.get(blockingRowIndex)) {
                        if (other.isAlive()) {
                            occupiedPositions.add(other.getyCoordinate());
                        }
                    }
                }
            }

            for (Unit unit : currentRow) {

                if (!unit.isAlive()) {
                    continue;
                }

                if (i == frontRow
                        || !occupiedPositions.contains(unit.getyCoordinate())) {

                    suitableUnits.add(unit);
                }
            }
        }

        if (suitableUnits.isEmpty()) {
            System.out.println("Unit can not find target for attack!");
        }

        return suitableUnits;
    }
}