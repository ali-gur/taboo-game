package com.aligur.taboogame;

public class GameStateHolder {
    private static GameStateHolder instance;
    private GameState gameState;

    private GameStateHolder() {}

    public static GameStateHolder getInstance() {
        if (instance == null) {
            instance = new GameStateHolder();
        }
        return instance;
    }

    public void setGameState(GameState state) {
        this.gameState = state;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void reset() {
        gameState = null;
    }
}
