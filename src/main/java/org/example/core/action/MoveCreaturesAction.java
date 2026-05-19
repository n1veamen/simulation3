package org.example.core.action;

import org.example.core.GameMap;
import org.example.core.Point;
import org.example.entity.Entity;
import org.example.entity.creature.Creature;
import org.example.entity.creature.Predator;

import java.util.ArrayList;

import static org.example.core.PathFinder.findPathToEntity;

public class MoveCreaturesAction implements WorldAction {
    @Override
    public void execute(GameMap gameMap) {
        ArrayList<Entity> snapshot = new ArrayList<>(gameMap.getWorld());

        for (Entity entity : snapshot) {
            if (entity instanceof Predator predator
                    && gameMap.getWorld().contains(predator)) {

                ArrayList<Point> path = findPathToEntity(predator.getPosition(),
                        predator.getWhatICanEat(),
                        gameMap);

                predator.makeMove(path, gameMap);
            }
        }

        for (Entity entity : snapshot) {
            if (entity instanceof Creature creature
                    && !(creature instanceof Predator)
                    && gameMap.getWorld().contains(creature)) {

                ArrayList<Point> path = findPathToEntity(
                        creature.getPosition(),
                        creature.getWhatICanEat(),
                        gameMap);

                creature.makeMove(path, gameMap);
            }
        }
    }
}
