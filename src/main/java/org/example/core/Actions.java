package org.example.core;

import org.example.core.action.MoveCreaturesAction;
import org.example.core.action.SpawnEntitiesAction;
import org.example.core.action.WorldAction;

import java.util.List;

public class Actions {
    private final GameMap gameMap;
    private final List<WorldAction> initActions;
    private final List<WorldAction> turnActions;

    public Actions(GameMap gameMap) {
        this(
                gameMap,
                List.of(new SpawnEntitiesAction()),
                List.of(new MoveCreaturesAction())
        );
    }

    public Actions(GameMap gameMap, List<WorldAction> initActions, List<WorldAction> turnActions) {
        this.gameMap = gameMap;
        this.initActions = initActions;
        this.turnActions = turnActions;
    }

    public List<WorldAction> getInitActions() {
        return initActions;
    }

    public List<WorldAction> getTurnActions() {
        return turnActions;
    }

    public void runInitActions() {
        runActions(initActions);
    }

    public void runTurnActions() {
        runActions(turnActions);
    }

    public void act(GameMap ignoredMap) {
        runTurnActions();
    }

    private void runActions(List<WorldAction> actions) {
        for (WorldAction action : actions) {
            action.execute(gameMap);
        }
    }
}

