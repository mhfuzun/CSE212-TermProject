package com.TheGame.GameManager;

import com.TheGame.GameScene.Map.AbstractMapConfiguration;
import com.TheGame.GameScene.Tank.PlayerType;
import com.TheGame.GameScene.Types.PlayerScoreTable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GameResult {
    private final AbstractMapConfiguration stage;
    private final int playerCount;
    private final boolean stageClear;
    private final Map<PlayerType, PlayerScoreTable> playerScoreTables;

    public GameResult(AbstractMapConfiguration stage, int playerCount, boolean stageClear, Map<?, PlayerScoreTable> playerScoreTables) {
        this.stage = stage;
        this.playerCount = playerCount;
        this.stageClear = stageClear;
        this.playerScoreTables = copyScoreTables(playerScoreTables);
    }

    public AbstractMapConfiguration getStage() {
        return stage;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public boolean isStageClear() {
        return stageClear;
    }

    public Map<PlayerType, PlayerScoreTable> getPlayerScoreTables() {
        return Collections.unmodifiableMap(playerScoreTables);
    }

    public int getTotalScore() {
        int totalScore = 0;

        for (PlayerScoreTable scoreTable : playerScoreTables.values()) {
            totalScore += scoreTable.calculateTotalScore();
        }

        return totalScore;
    }

    private Map<PlayerType, PlayerScoreTable> copyScoreTables(Map<?, PlayerScoreTable> source) {
        Map<PlayerType, PlayerScoreTable> copy = new HashMap<>();
        if (source == null) {
            return copy;
        }

        for (PlayerScoreTable scoreTable : source.values()) {
            if (scoreTable != null) {
                copy.put(scoreTable.getPlayer(), scoreTable.copy());
            }
        }

        return copy;
    }
}
