package com.TheGame.PauseScene;

public class PauseData {
    private final String sceneName;
    private PauseResult result;

    public PauseData(String sceneName) {
        this.sceneName = sceneName;
        result = null;
    }

    public String getSceneName() {
        return sceneName;
    }

    public PauseResult getResult() {
        return result;
    }

    public void setResult(PauseResult result) {
        this.result = result;
    }
}
