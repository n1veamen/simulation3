package org.example.entity.creature;

import org.example.core.Point;
import org.example.entity.Entity;
import org.example.core.GameMap;

import java.util.ArrayList;

public abstract class Creature extends Entity {

    protected Class<? extends Entity> whatICanEat;
    protected int speed;
    protected int hp;
    protected int range;
    protected int energyCost;

    public Creature (int speed, int hp, Class<? extends Entity> icanEat, Point position, int range, int energyCost) {
        this.position = position;
        this.whatICanEat = icanEat;
        this.hp = hp;
        this.speed = speed;
        this.range = range;
        this.energyCost = energyCost;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getRange() {
        return range;
    }

    public int getSpeed() {
        return speed;
    }

    public int getHp() {
        return hp;
    }

    public Class<? extends Entity> getWhatICanEat() {
        return whatICanEat;
    }

    public void makeMove(ArrayList<Point> path, GameMap gameMap) {

        if (path.isEmpty()) {return;}

        if (isDead(gameMap)) {
            this.die(gameMap);
        } else {
            if (checkPathIsCompleted(path)) {
                Point targetPoint = path.get(path.size() - 1);
                this.eat(gameMap.getEntityAt(targetPoint), gameMap);

            } else {
                this.setPosition(path.get(0));
            }
        }
    }

    public void eat(Entity food, GameMap gameMap) {}

    public void energyCosting() {
        this.hp -= energyCost;
    }

    public boolean isDead(GameMap gameMap) {
        if (this.hp <= 0) {
            return true;
        }
        this.energyCosting();
        return false;
    }

    public boolean checkPathIsCompleted(ArrayList<Point> path) {
        return !path.isEmpty() && path.size() <= range;

    }

}
