package org.example.entity;

import org.example.core.GameMap;
import org.example.core.Point;

public class Entity {
    protected Point position;

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public void die(GameMap gameMap) {
        gameMap.delFromMap(this);
    }
}
