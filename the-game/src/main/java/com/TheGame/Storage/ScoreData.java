package com.TheGame.Storage;

public class ScoreData implements Comparable<ScoreData> {
    public String name;
    public String time;
    public String date;
    public int score;

    public ScoreData() {
    }

    public ScoreData(String name, String time, String date, int score) {
        this.name = name;
        this.time = time;
        this.date = date;
        this.score = score;
    }

    @Override
    public int compareTo(ScoreData other) {
        return Integer.compare(other.score, this.score);
    }
}
