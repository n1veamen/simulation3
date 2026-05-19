package org.example.core;

import org.example.entity.Entity;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private int mapWidth;
    private int mapHeight;
    private ArrayList<Entity> world;

    public GameMap(int mapWidth, int mapHeight) {
        this.world = new ArrayList<>();
        this.mapHeight = mapHeight;
        this.mapWidth = mapWidth;

    }

    public void addEntity(Entity entity) {
        world.add(entity);
    }

    public int getMapHeight() {
        return mapHeight;
    }

    public int getMapWidth() {
        return mapWidth;
    }

    public ArrayList<Entity> getWorld() {
        return world;
    }

    public Entity getEntityAt(Point point) {
        for (Entity entity : world) {
            if (entity.getPosition().equals(point)) {
                return entity;
            }
        }

        return null;
    }

    public boolean isFree(Point point) {
        for (Entity entity : world) {
            if (point.equals(entity.getPosition())) {
                return false;
            }
        }
        return true;
    }

    public void delFromMap(Entity entity) {
        world.remove(entity);
    }
}
