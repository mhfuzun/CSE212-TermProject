package com.TheGame.Storage;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.PortakalMini.Storage.PortakalStorage;

public class GameStorage extends PortakalStorage {
    public static final int MAX_HIGH_SCORES = 10;
    public static final String HIGH_SCORE_CSV_PATH = "data/highScores.csv";

    public Map<String, MapLayoutData> customeMap;
    public List<ScoreData> scores;

    public GameStorage(String path) {
        super(path);

        customeMap = new HashMap<>();
        scores = new ArrayList<>();
    }

    public boolean isMapExist(String name) {
        ensureCollections();
        if (name == null) return false;

        return customeMap.containsKey(name);
    }

    public void addMap(String name, MapLayoutData data) {
        ensureCollections();
        if (customeMap.containsKey(name)) throw new IllegalArgumentException("Map with name '" + name + "' already exists.");

        putMap(name, data);
    }

    public void setMap(String name, MapLayoutData map) {
        putMap(name, map);
    }

    public void putMap(String name, MapLayoutData map) {
        ensureCollections();
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Map name can not be empty.");
        }
        if (map == null) {
            throw new IllegalArgumentException("Map data can not be null.");
        }

        customeMap.put(name, map.copy());
    }

    public MapLayoutData getMap(String name) {
        ensureCollections();
        if (!customeMap.containsKey(name)) throw new IllegalArgumentException("Map with name '" + name + "' does NOT exist.");

        return customeMap.get(name).copy();
    }

    public MapLayoutData findMap(String name) {
        ensureCollections();
        if (name == null || !customeMap.containsKey(name)) return null;

        return customeMap.get(name).copy();
    }

    public void addScore(ScoreData data) {
        ensureCollections();
        if (data == null) return;

        scores.add(data);
        Collections.sort(scores);

        while (scores.size() > MAX_HIGH_SCORES) {
            scores.remove(scores.size() - 1);
        }

        saveScoresCsv();
    }

    public List<ScoreData> getScores() {
        ensureCollections();
        return scores;
    }

    public List<ScoreData> getHighScores() {
        ensureCollections();
        Collections.sort(scores);
        int limit = Math.min(MAX_HIGH_SCORES, scores.size());

        return new ArrayList<>(scores.subList(0, limit));
    }

    public void clearScores() {
        ensureCollections();
        scores.clear();
        saveScoresCsv();
    }

    public void exportScoresCsv() {
        saveScoresCsv();
    }

    public boolean isHighScore(int score) {
        ensureCollections();
        Collections.sort(scores);
        return scores.size() < MAX_HIGH_SCORES
            || score > scores.get(scores.size() - 1).score;
    }

    private void ensureCollections() {
        if (customeMap == null) {
            customeMap = new HashMap<>();
        }
        if (scores == null) {
            scores = new ArrayList<>();
        }
    }

    private void saveScoresCsv() {
        ensureCollections();
        try {
            Path path = Path.of(HIGH_SCORE_CSV_PATH);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            List<String> lines = new ArrayList<>();
            lines.add("name,time,date,score");
            for (ScoreData score : getHighScores()) {
                lines.add(String.join(
                    ",",
                    csvValue(score.name),
                    csvValue(score.time),
                    csvValue(score.date),
                    Integer.toString(score.score)
                ));
            }

            Files.write(path, lines);
        } catch (IOException e) {
            throw new RuntimeException("High score CSV save failed: " + HIGH_SCORE_CSV_PATH, e);
        }
    }

    private String csvValue(String value) {
        if (value == null) {
            value = "";
        }

        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\"") || escaped.contains("\n")) {
            return "\"" + escaped + "\"";
        }

        return escaped;
    }
}
