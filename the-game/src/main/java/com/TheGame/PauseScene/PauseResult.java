package com.TheGame.PauseScene;

public class PauseResult {
    private final PauseResultType resultType;

    public PauseResult(PauseResultType resultType) {
        this.resultType = resultType;
    }

    public PauseResultType getResultType() {
        return resultType;
    }
}
