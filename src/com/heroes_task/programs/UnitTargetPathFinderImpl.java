package com.heroes_task.programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {

    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1},
            {-1, -1},
            {1, 1},
            {-1, 1},
            {1, -1}
    };

    @Override
    public List<Edge> getTargetPath(
            Unit attackUnit,
            Unit targetUnit,
            List<Unit> existingUnitList) {

        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();

        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        Edge[][] parents = new Edge[WIDTH][HEIGHT];

        Set<String> obstacles = new HashSet<>();

        for (Unit unit : existingUnitList) {
            if (unit != attackUnit
                    && unit != targetUnit
                    && unit.isAlive()) {

                obstacles.add(
                        unit.getxCoordinate() + ","
                                + unit.getyCoordinate()
                );
            }
        }

        Queue<Edge> queue = new ArrayDeque<>();

        queue.add(new Edge(startX, startY));
        visited[startX][startY] = true;

        boolean found = false;

        while (!queue.isEmpty()) {

            Edge current = queue.poll();

            int x = current.getX();
            int y = current.getY();

            if (x == targetX && y == targetY) {
                found = true;
                break;
            }

            for (int[] direction : DIRECTIONS) {

                int nextX = x + direction[0];
                int nextY = y + direction[1];

                if (!isValid(nextX, nextY, obstacles, targetUnit)) {
                    continue;
                }

                if (visited[nextX][nextY]) {
                    continue;
                }

                visited[nextX][nextY] = true;

                parents[nextX][nextY] = new Edge(x, y);

                queue.add(new Edge(nextX, nextY));
            }
        }

        if (!found) {
            System.out.println(
                    "Unit " + attackUnit.getName()
                            + " cannot find path to attack unit "
                            + targetUnit.getName()
            );

            return new ArrayList<>();
        }

        List<Edge> path = new ArrayList<>();

        int currentX = targetX;
        int currentY = targetY;

        while (currentX != startX || currentY != startY) {

            path.add(new Edge(currentX, currentY));

            Edge parent = parents[currentX][currentY];

            currentX = parent.getX();
            currentY = parent.getY();
        }

        path.add(new Edge(startX, startY));

        Collections.reverse(path);

        return path;
    }

    private boolean isValid(
            int x,
            int y,
            Set<String> obstacles,
            Unit targetUnit) {

        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return false;
        }

        boolean notBlocked = !obstacles.contains(x + "," + y);

        boolean isTarget =
                x == targetUnit.getxCoordinate()
                        && y == targetUnit.getyCoordinate();

        return notBlocked || isTarget;
    }
}