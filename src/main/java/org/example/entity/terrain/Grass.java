package org.example.entity.terrain;

import org.example.core.Point;
import org.example.entity.Entity;

public class Grass extends Entity {
    private int nutrition;

    public Grass(int nutrition, Point position) {
        this.position = position;
        this.nutrition = nutrition;
    }

    public int getNutrition() {
        return nutrition;
    }
}
