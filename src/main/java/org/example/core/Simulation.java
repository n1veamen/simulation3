package org.example.core;

import org.example.core.action.MoveCreaturesAction;
import org.example.core.action.SpawnEntitiesAction;
import org.example.core.action.WorldAction;
import org.example.view.MapRenderer;

import java.util.List;

public class Simulation {
    public static void main(String[] args) {
        GameMap gameMap = new GameMap(80, 20);

        List<WorldAction> initActions = List.of(new SpawnEntitiesAction());
        List<WorldAction> turnActions = List.of(new MoveCreaturesAction());

        Actions actions = new Actions(gameMap, initActions, turnActions);
        MapRenderer mapRenderer = new MapRenderer(gameMap);
        actions.runInitActions();
        int cycles = 1000;
        mapRenderer.runSimulation(actions, cycles);

    }

}
