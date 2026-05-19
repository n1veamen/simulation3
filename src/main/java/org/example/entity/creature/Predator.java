package org.example.entity.creature;

import org.example.core.GameMap;
import org.example.core.Point;
import org.example.entity.Entity;

public class Predator extends Creature{

    private final int damage;

    public Predator(int speed, int hp, Class<? extends Entity> icanEat, Point position, int range, int damage, int energyCost) {
            super(speed, hp, icanEat, position, range, energyCost);
        this.damage = damage;
    }

    @Override
    public void eat(Entity food, GameMap gameMap) {
        if (this.whatICanEat.isInstance(food)) {
            Creature newFood = (Creature) food;
            if (newFood.getHp() <= this.damage) {
                this.hp += newFood.getHp();
                food.die(gameMap);
            } else {
                this.hp += damage;
                newFood.setHp(newFood.getHp() - damage);
            }
        }
    }

}
