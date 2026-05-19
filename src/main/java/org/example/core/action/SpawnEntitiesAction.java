package org.example.core.action;

import org.example.core.GameMap;
import org.example.core.Point;
import org.example.entity.creature.Herbivore;
import org.example.entity.creature.Predator;
import org.example.entity.terrain.Grass;
import org.example.entity.terrain.Rock;
import org.example.entity.terrain.Tree;

import java.util.Random;

public class SpawnEntitiesAction implements WorldAction {
    public static final int HERBIVORE_SPEED = 1;
    public static final int HERBIVORE_HP = 20;
    public static final int HERBIVORE_RANGE = 1;
    public static final int HERBIVORE_ENERGY_COST_PER_TICK = 1;

    public static final int PREDATOR_HP = 30;
    public static final int PREDATOR_SPEED = 1;
    public static final int PREDATOR_DAMAGE = 20;
    public static final int PREDATOR_RANGE = 1;
    public static final int PREDATOR_ENERGY_COST_PER_TICK = 1;

    public static final int GRASS_NUTRITION = 10;

    public static final int SPAWN_HERBIVORES = 15;
    public static final int SPAWN_PREDATORS = 5;
    public static final int SPAWN_GRASS = 100;
    public static final int SPAWN_ROCK = 30;
    public static final int SPAWN_TREE = 30;


    private final Random random = new Random();

    @Override
    public void execute(GameMap gameMap) {
        spawnGrass(gameMap);
        spawnTree(gameMap);
        spawnRock(gameMap);
        spawnHerbivores(gameMap);
        spawnPredators(gameMap);
    }

    private void spawnGrass(GameMap gameMap) {
        for (int i = 0; i < SPAWN_GRASS; i++) {
            Point point = findFreePoint(gameMap);
            gameMap.addEntity(new Grass(GRASS_NUTRITION, point));
        }
    }

    private void spawnTree(GameMap gameMap) {
        for (int i = 0; i < SPAWN_TREE; i++) {
            Point point = findFreePoint(gameMap);
            gameMap.addEntity(new Tree(point));
        }
    }

    private void spawnRock(GameMap gameMap) {
        for (int i = 0; i < SPAWN_ROCK; i++) {
            Point point = findFreePoint(gameMap);
            gameMap.addEntity(new Rock(point));
        }
    }

    private void spawnHerbivores(GameMap gameMap) {
        for (int i = 0; i < SPAWN_HERBIVORES; i++) {
            Point point = findFreePoint(gameMap);
            gameMap.addEntity(new Herbivore(
                    HERBIVORE_SPEED,
                    HERBIVORE_HP,
                    Grass.class,
                    point,
                    HERBIVORE_RANGE,
                    HERBIVORE_ENERGY_COST_PER_TICK
            ));
        }
    }

    private void spawnPredators(GameMap gameMap) {
        for (int i = 0; i < SPAWN_PREDATORS; i++) {
            Point point = findFreePoint(gameMap);
            gameMap.addEntity(new Predator(
                    PREDATOR_SPEED,
                    PREDATOR_HP,
                    Herbivore.class,
                    point,
                    PREDATOR_RANGE,
                    PREDATOR_DAMAGE,
                    PREDATOR_ENERGY_COST_PER_TICK
            ));
        }
    }

    private Point findFreePoint(GameMap gameMap) {
        Point point;
        do {
            point = generateRandomPos(gameMap);
        } while (!gameMap.isFree(point));
        return point;
    }

    private Point generateRandomPos(GameMap gameMap) {
        int width = random.nextInt(gameMap.getMapWidth());
        int height = random.nextInt(gameMap.getMapHeight());
        return new Point(width, height);
    }
}
