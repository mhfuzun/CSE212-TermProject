package com.TheGame.GameScene.Types;

import com.TheGame.GameScene.Tank.PlayerType;

import java.util.List;
import java.util.ArrayList;

public class PlayerScoreTable {
    private final PlayerType player;
    private List<PlayerScoreType> scores;

    public PlayerScoreTable(PlayerType player) {
        this.player = player;
        this.scores = new ArrayList<>();
    }

    public PlayerType getPlayer() {
        return player;
    }

    public List<PlayerScoreType> getScores() {
        return scores;
    }

    public int calculateTotalScore() {
        return calculateScore(PlayerScoreType.class);
    }

    public void addScore(PlayerScoreType score) {
        scores.add(score);
    }

    public void addScoresFrom(PlayerScoreTable other) {
        if (other != null) {
            scores.addAll(other.getScores());
        }
    }

    public PlayerScoreTable copy() {
        PlayerScoreTable copy = new PlayerScoreTable(player);
        copy.addScoresFrom(this);
        return copy;
    }

    public void clearScores() {
        scores.clear();
    }

    public int countScores(Class<? extends PlayerScoreType> scoreType) {
        int count = 0;

        for (PlayerScoreType score : scores) {
            if (scoreType.isInstance(score)) {
                count++;
            }
        }

        return count;
    }

    public int calculateScore(Class<? extends PlayerScoreType> scoreType) {
        int totalScore = 0;

        for (PlayerScoreType score : scores) {
            if (scoreType.isInstance(score)) {
                totalScore += score.getXpValue();
            }
        }

        return totalScore;
    }
}
