package org.example.view;

import org.example.core.Actions;
import org.example.core.GameMap;
import org.example.core.Point;
import org.example.entity.Entity;
import org.example.entity.creature.Creature;
import org.example.entity.creature.Herbivore;
import org.example.entity.creature.Predator;
import org.example.entity.terrain.Grass;
import org.example.entity.terrain.Rock;
import org.example.entity.terrain.Tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MapRenderer {

    private final GameMap gameMap;
    private final Map<Creature, List<Point>> trailByCreature = new HashMap<>();

    public MapRenderer(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public void runSimulation(Actions actions, int actsCount) {
        runSimulation(actions, actsCount, 500L);
    }

    public void runSimulation(Actions actions, int actsCount, long delayMs) {
        if (actions == null) {
            throw new IllegalArgumentException("actions must not be null");
        }
        if (actsCount < 0) {
            throw new IllegalArgumentException("actsCount must be >= 0");
        }
        if (delayMs < 0) {
            throw new IllegalArgumentException("delayMs must be >= 0");
        }

        render();
        for (int i = 0; i < actsCount; i++) {
            Map<Creature, Point> beforeMove = captureCreaturePositions();
            actions.act(gameMap);
            Map<Creature, Point> afterMove = captureCreaturePositions();
            updateTrails(beforeMove, afterMove);
            render();

            if (i < actsCount - 1) {
                try {
                    Thread.sleep(delayMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public void render() {
        int w = gameMap.getMapWidth();
        int h = gameMap.getMapHeight();
        int cellWidth = 2;
        Map<Creature, Point> currentPositions = captureCreaturePositions();
        Map<Point, String> trailSpriteByPoint = buildTrailSprites(currentPositions);

        printBorder(w, cellWidth);
        for (int y = 0; y < h; y++) {
            System.out.print("│");
            for (int x = 0; x < w; x++) {
                Point coords = new Point(x, y);
                Entity entity = gameMap.getEntityAt(coords);

                String sprite;
                if (entity == null) {
                    String trailSprite = trailSpriteByPoint.get(coords);
                    sprite = trailSprite == null ? "⬛" : trailSprite;
                } else if (entity instanceof Herbivore) {
                    sprite = "🐑";
                } else if (entity instanceof Predator) {
                    sprite = "🐺";
                } else if (entity instanceof Grass) {
                    sprite = "\uD83D\uDFE9";
                } else if (entity instanceof Rock) {
                    sprite = "⬜";
                } else if (entity instanceof Tree) {
                    sprite = "⬜";
                } else {
                    sprite = "❓";
                }

                System.out.print(sprite);
            }
            System.out.println("│");
        }
        printBorder(w, cellWidth);
        System.out.println(" 🐑=Herbivore  🐺=Predator  🌿=Grass  🪨=Rock  🌳=Tree  ⬛=Empty  ⬆️⬇️⬅️➡️=Trail");
        System.out.println();
    }

    private Map<Creature, Point> captureCreaturePositions() {
        Map<Creature, Point> positions = new HashMap<>();
        for (Entity entity : gameMap.getWorld()) {
            if (entity instanceof Creature creature) {
                positions.put(creature, creature.getPosition());
            }
        }
        return positions;
    }

    private void updateTrails(Map<Creature, Point> beforeMove, Map<Creature, Point> afterMove) {
        dropDeadCreatureTrails(afterMove);
        for (Map.Entry<Creature, Point> entry : afterMove.entrySet()) {
            Creature creature = entry.getKey();
            Point newPoint = entry.getValue();
            Point oldPoint = beforeMove.get(creature);
            List<Point> trail = trailByCreature.computeIfAbsent(creature, key -> new ArrayList<>());

            if (oldPoint != null && !oldPoint.equals(newPoint)) {
                if (containsPoint(trail, newPoint)) {
                    trail.clear();
                }
                if (gameMap.getEntityAt(oldPoint) == null) {
                    trail.add(copyPoint(oldPoint));
                }
            }

            trimTrailToConnectedSegment(creature, trail, newPoint);
        }
    }

    private void dropDeadCreatureTrails(Map<Creature, Point> aliveCreatures) {
        Iterator<Map.Entry<Creature, List<Point>>> iterator = trailByCreature.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Creature, List<Point>> entry = iterator.next();
            if (!aliveCreatures.containsKey(entry.getKey())) {
                iterator.remove();
            }
        }
    }

    private void trimTrailToConnectedSegment(Creature creature, List<Point> trail, Point creaturePosition) {
        Point nextPoint = creaturePosition;
        for (int i = trail.size() - 1; i >= 0; i--) {
            Point trailPoint = trail.get(i);
            boolean occupiedNow = gameMap.getEntityAt(trailPoint) != null;
            boolean connected = isAdjacent(trailPoint, nextPoint);

            if (occupiedNow || !connected) {
                trail.subList(0, i + 1).clear();
                break;
            }

            nextPoint = trailPoint;
        }

        if (trail.isEmpty()) {
            trailByCreature.remove(creature);
        }
    }

    private Map<Point, String> buildTrailSprites(Map<Creature, Point> currentPositions) {
        Map<Point, String> sprites = new HashMap<>();
        for (Map.Entry<Creature, List<Point>> entry : trailByCreature.entrySet()) {
            List<Point> trail = entry.getValue();
            Point nextPoint = currentPositions.get(entry.getKey());
            if (nextPoint == null) {
                continue;
            }

            for (int i = trail.size() - 1; i >= 0; i--) {
                Point trailPoint = trail.get(i);
                sprites.put(trailPoint, resolveTrailArrow(trailPoint, nextPoint));
                nextPoint = trailPoint;
            }
        }
        return sprites;
    }

    private String resolveTrailArrow(Point from, Point to) {
        int dx = to.getX() - from.getX();
        int dy = to.getY() - from.getY();

        if (dx > 0) {
            return "➡️";
        } else if (dx < 0) {
            return "⬅️";
        } else if (dy > 0) {
            return "⬇️";
        } else if (dy < 0) {
            return "⬆️";
        } else {
            return "⬛";
        }
    }

    private boolean containsPoint(List<Point> points, Point point) {
        for (Point existingPoint : points) {
            if (existingPoint.equals(point)) {
                return true;
            }
        }
        return false;
    }

    private boolean isAdjacent(Point from, Point to) {
        int dx = Math.abs(from.getX() - to.getX());
        int dy = Math.abs(from.getY() - to.getY());
        return dx + dy == 1;
    }

    private Point copyPoint(Point point) {
        return new Point(point.getX(), point.getY());
    }

    private void printBorder(int width, int cellWidth) {
        System.out.print("┌");
        for (int i = 0; i < width * cellWidth; i++) {
            System.out.print("─");
        }
        System.out.println("┐");
    }

}
