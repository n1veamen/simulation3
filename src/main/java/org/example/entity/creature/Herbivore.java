package org.example.entity.creature;

import org.example.core.GameMap;
import org.example.core.Point;
import org.example.entity.Entity;
import org.example.entity.terrain.Grass;

public class Herbivore extends Creature{

    public Herbivore(int speed, int hp, Class<? extends Entity> icanEat, Point position, int range, int energyCost) {
        super(speed, hp, icanEat, position, range, energyCost);
    }

    @Override
    public void eat(Entity food, GameMap gameMap) {
        if (food instanceof Grass grass) {
            this.hp += grass.getNutrition();
            grass.die(gameMap);
        }
    }

}
