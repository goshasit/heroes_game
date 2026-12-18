
package com.heroes_task.programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class GeneratePresetImpl implements GeneratePreset {

    private static final int MAX_UNITS_PER_TYPE = 11;
    private static final int MAX_X = 3;
    private static final int MAX_Y = 21;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {

        List<Unit> sortedUnits = new ArrayList<>(unitList);

        sortedUnits.sort((unit1, unit2) -> {
            long attackComparison =
                    (long) unit2.getBaseAttack() * unit1.getCost()
                            - (long) unit1.getBaseAttack() * unit2.getCost();

            if (attackComparison != 0) {
                return Long.compare(attackComparison, 0);
            }

            long healthComparison =
                    (long) unit2.getHealth() * unit1.getCost()
                            - (long) unit1.getHealth() * unit2.getCost();

            return Long.compare(healthComparison, 0);
        });

        List<Unit> armyUnits = new ArrayList<>();
        Map<String, Integer> unitCounts = new HashMap<>();
        Set<String> occupiedCoordinates = new HashSet<>();

        Random random = new Random();

        int remainingPoints = maxPoints;
        int spentPoints = 0;

        boolean addedUnit;

        do {
            addedUnit = false;

            for (Unit unit : sortedUnits) {

                String unitType = unit.getUnitType();

                int currentCount = unitCounts.getOrDefault(unitType, 0);

                if (currentCount >= MAX_UNITS_PER_TYPE) {
                    continue;
                }

                if (unit.getCost() <= 0 || unit.getCost() > remainingPoints) {
                    continue;
                }

                int[] coordinates = findAvailableCoordinates(
                        occupiedCoordinates, random
                );

                if (coordinates == null) {
                    continue;
                }

                int newCount = currentCount + 1;

                Unit newUnit = new Unit(
                        unit.getName() + " " + newCount,
                        unitType,
                        unit.getHealth(),
                        unit.getBaseAttack(),
                        unit.getCost(),
                        unit.getAttackType(),
                        unit.getAttackBonuses(),
                        unit.getDefenceBonuses(),
                        coordinates[0],
                        coordinates[1]
                );

                armyUnits.add(newUnit);

                occupiedCoordinates.add(
                        coordinates[0] + ":" + coordinates[1]
                );

                unitCounts.put(unitType, newCount);

                remainingPoints -= unit.getCost();
                spentPoints += unit.getCost();

                addedUnit = true;
            }

        } while (addedUnit && remainingPoints > 0);

        Army army = new Army(armyUnits);
        army.setPoints(spentPoints);

        return army;
    }

    private int[] findAvailableCoordinates(
            Set<String> occupiedCoordinates,
            Random random
    ) {

        int totalCells = MAX_X * MAX_Y;
        int start = random.nextInt(totalCells);

        for (int i = 0; i < totalCells; i++) {

            int position = (start + i) % totalCells;

            int x = position % MAX_X;
            int y = position / MAX_X;

            String key = x + ":" + y;

            if (!occupiedCoordinates.contains(key)) {
                return new int[]{x, y};
            }
        }

        return null;
    }
}

