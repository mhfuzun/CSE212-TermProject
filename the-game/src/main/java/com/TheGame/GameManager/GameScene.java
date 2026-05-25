package com.TheGame.GameManager;

public enum GameScene {
    MAIN("main"),
    GAME("game"),
    CONSTRUCTER("constructer"),
    HIGH_SCORES("high_scores"),
    OPTIONS("options"),
    RESULT("result"),
    PAUSE("pause");

    private final String sceneName;

    GameScene(String sceneName) {
        this.sceneName = sceneName;
    }

    public String getSceneName() {
        return sceneName;
    }

    public static GameScene fromSceneName(String sceneName) {
        for (GameScene scene : values()) {
            if (scene.sceneName.equals(sceneName)) {
                return scene;
            }
        }

        return null;
    }
}
