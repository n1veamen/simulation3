package org.example.core;

import org.example.entity.Entity;

import java.util.*;

public class PathFinder {

    public PathFinder(GameMap gameMap) {}

    public static ArrayList<Point> findPathToEntity(Point start, Class<? extends Entity> targetType, GameMap map) {
        if (start == null || targetType == null || map == null) {
            return new ArrayList<>();
        }

        Queue<Point> queue = new LinkedList<>();
        Set<Point> visited = new HashSet<>();
        Map<Point, Point> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Point current = queue.poll();

            Entity entityAtCurrent = map.getEntityAt(current);
            if (entityAtCurrent != null && targetType.isInstance(entityAtCurrent)) {
                return reconstructPath(parent, current, start);
            }

            for (Point neighbor : getNeighbors(current)) {
                if (!visited.contains(neighbor) && isWalkableForTarget(neighbor, targetType, map)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }

        return new ArrayList<>();
    }

    public static ArrayList<Point> getNeighbors(Point point) {
        ArrayList<Point> neighbors = new ArrayList<>();

        neighbors.add(new Point(point.getX(), point.getY() + 1));
        neighbors.add(new Point(point.getX() + 1, point.getY()));
        neighbors.add(new Point(point.getX(), point.getY() - 1));
        neighbors.add(new Point(point.getX() - 1, point.getY()));

        Collections.shuffle(neighbors);

        return neighbors;
    }

    private static boolean isWalkableForTarget(Point point, Class<? extends Entity> targetType, GameMap map) {

        if (point.getX() < 0 || point.getX() >= map.getMapWidth()) {
            return false;
        }
        if (point.getY() < 0 || point.getY() >= map.getMapHeight()) {
            return false;
        }

        Entity entity = map.getEntityAt(point);


        if (entity == null) {
            return true;
        }


        if (targetType.isInstance(entity)) {
            return true;
        }

        return false;
    }

    private static ArrayList<Point> reconstructPath(Map<Point, Point> parent, Point target, Point start) {
        ArrayList<Point> path = new ArrayList<>();
        Point current = target;

        while (!current.equals(start)) {
            path.add(current);
            current = parent.get(current);
            if (current == null) {
                return new ArrayList<>();
            }
        }

        Collections.reverse(path);
        return path;
    }
}
