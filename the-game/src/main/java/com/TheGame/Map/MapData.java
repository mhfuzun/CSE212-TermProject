package com.TheGame.Map;

import java.util.List;
import java.util.ArrayList;

import com.PortakalMini.Types.*;

public enum MapData {
    // Stage 1
    STAGE_ONE (
        "Stage One", 
        1,
        1,
        new ArrayList<Vector2>(List.of(
            new Vector2(0, 0)
        )),
        new ArrayList<Vector2>(List.of(
            new Vector2(25, 10)
        )),
        new String[] {
            "....SSGGSS................",
            "....SSGGSS................",
            "..GGGG..GGGSS.......II....",
            "..GGGG..GGGSS.......II....",
            "..GGGG..GGGGGGSS..........",
            "..GGGG..GGGGGGSS..........",
            "..GG..GG..GGGGGGGSS.......",
            "..GG..GG..GGGGGGGSS.......",
            "..GGGGGG..GGGGGGGGGG......",
            "..GGGGGG..GGGGGGGGGG......",
            "..GGGG....GGGGGGGGGGSS....",
            "..GGGG....GGGGGGGGGGSS....",
            "......GG......GGGGGGGGGG..",
            "......GG......GGGGGGGGGG..",
            "......GG....GGGG..GGGGGG..",
            "......GG....GGGG..GGGGGG..",
            "WWWW......GGGGGG..GGGGSS..",
            "WWWW......GGGGGG..GGGGSS..",
            "BB........GGGGGGGGGGGG....",
            "BB........GGGGGGGGGGGG....",
            "BBBBBB......GGGGGGGGGG....",
            "SSBBBB....................",
            "SSSSSS....................",
            "SSSSSS......BBBB..........",
            "SSSSSS......BXYB..........",
            "SSSSSS......BYYB.........."
        });
    ;
    
    private final String name;
    private final int levelid;
    private final int enemyCount;
    private final List<Vector2> enemySpamPoints;
    private final List<Vector2> playerSpawnPoints;
    private final String[] mapLayout;
    
    private MapData(
        String name, 
        int levelid,
        int enemyCount,
        List<Vector2> enemySpamPoints,
        List<Vector2> playerSpawnPoints,
        String[] mapLayout) {
        this.name = name;
        this.levelid = levelid;
        this.enemyCount = enemyCount;
        this.enemySpamPoints = enemySpamPoints;
        this.playerSpawnPoints = playerSpawnPoints;
        this.mapLayout = mapLayout;
    }

    public String getName() {
        return name;
    }

    public int getLevelid() {
        return levelid;
    }

    public String[] getMapLayout() {
        return mapLayout;
    }

    public List<Vector2> getEnemySpamPoints() {
        return enemySpamPoints;
    }

    public List<Vector2> getPlayerSpawnPoints() {
        return playerSpawnPoints;
    }

    public int getEnemyCount() {
        return enemyCount;
    }

    public int geyMapLayoutWidth() {
        return mapLayout[0].length();
    }

    public int geyMapLayoutHeight() {
        return mapLayout.length;
    }
}
