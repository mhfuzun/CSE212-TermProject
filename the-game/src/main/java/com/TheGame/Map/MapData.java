package com.TheGame.Map;

import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Types.Vector2;
import com.TheGame.Tank.TankType;

public enum MapData {
    STAGE_ONE (
        "Stage One",
        1,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC
        ),
        spawnPoints(
            new Vector2(2, 1),
            new Vector2(8, 1),
            new Vector2(13, 1),
            new Vector2(23, 1)
        ),
        defaultPlayerSpawnPoints(),
        defaultBirdPosition(),
        new String[] {
            "..........................",
            "..........................",
            "..BBBB..BBBB..BBBB..BBBB..",
            "..B....B....B....B....B...",
            "..B....B....B....B....B...",
            "..........................",
            "..BBBB..BBBB..BBBB..BBBB..",
            "..........................",
            "....BB..............BB....",
            "....BB..............BB....",
            "........BBBBBB............",
            "..........................",
            "..BBBB............BBBB....",
            "..........................",
            "....BBBB........BBBB......",
            "..........................",
            "..B....B....B....B....B...",
            "..B....B....B....B....B...",
            "..........................",
            "........BBBBBB............",
            "..........................",
            "............BBBB..........",
            "............B..B..........",
            "...........BBBBBB.........",
            "............BXYB..........",
            "............BYYB.........."
        }
    ),

    STAGE_TWO (
        "Stage Two",
        2,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_ARMOR, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_BASIC, TankType.ENEMY_FAST
        ),
        spawnPoints(
            new Vector2(2, 1),
            new Vector2(8, 1),
            new Vector2(13, 1),
            new Vector2(23, 1)
        ),
        defaultPlayerSpawnPoints(),
        defaultBirdPosition(),
        new String[] {
            "..........................",
            "..........................",
            "..BBBB..SSSS..BBBB..SSSS..",
            "..B....S....B....S....B...",
            "..B....S....B....S....B...",
            "......SS..........SS......",
            "..BBBB..BBBB..BBBB..BBBB..",
            "..........................",
            "....SS....BBBB....SS......",
            "..........................",
            "........BBBBBB............",
            "...SS............SS.......",
            "..BBBB....SS....BBBB......",
            "..........................",
            "....BBBB..SS..BBBB........",
            "..........................",
            "..B....S....B....S....B...",
            "..B....S....B....S....B...",
            "......SS..........SS......",
            "........BBBBBB............",
            "..........................",
            "............BBBB..........",
            "...........SBBBBS.........",
            "...........SBBBBS.........",
            "...........SBXYBS.........",
            "...........SBYYBS........."
        }
    ),

    STAGE_THREE (
        "Stage Three",
        3,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR,
            TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_BASIC, TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR
        ),
        spawnPoints(
            new Vector2(2, 1),
            new Vector2(8, 1),
            new Vector2(13, 1),
            new Vector2(23, 1)
        ),
        defaultPlayerSpawnPoints(),
        defaultBirdPosition(),
        new String[] {
            "..........................",
            "..........................",
            "..BBBB..SSSS..BBBB..SSSS..",
            "..B....S....B....S....B...",
            "WWWW..............WWWW....",
            "WWWW..............WWWW....",
            "..BBBB..BBBB..BBBB..BBBB..",
            "..........................",
            "....SS....BBBB....SS......",
            "........WWWWWW............",
            "........WWWWWW............",
            "...SS............SS.......",
            "..BBBB....SS....BBBB......",
            "..........................",
            "....BBBB..SS..BBBB........",
            "......WWWW......WWWW......",
            "......WWWW......WWWW......",
            "..B....S....B....S....B...",
            "......SS..........SS......",
            "........BBBBBB............",
            "..........................",
            "............BBBB..........",
            "...........SBBBBS.........",
            "..........SSBBBBSS........",
            "..........SSBXYBSS........",
            "..........SSBYYBSS........"
        }
    ),

    STAGE_FOUR (
        "Stage Four",
        4,
        enemyOrder(
            TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_FAST, TankType.ENEMY_ARMOR,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_ARMOR,
            TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_FAST, TankType.ENEMY_STEEL_BREAKER
        ),
        spawnPoints(
            new Vector2(2, 1),
            new Vector2(8, 1),
            new Vector2(13, 1),
            new Vector2(23, 1)
        ),
        defaultPlayerSpawnPoints(),
        defaultBirdPosition(),
        new String[] {
            "..........................",
            "..........................",
            "..GGGG..SSSS..GGGG..SSSS..",
            "..G....S....G....S....G...",
            "WWWW....BBBB....WWWW......",
            "WWWW....BBBB....WWWW......",
            "..BBBB..GGGG..BBBB..GGGG..",
            "....GGGG......GGGG........",
            "....SS....BBBB....SS......",
            "........WWWWWW............",
            "..GGGG..WWWWWW..GGGG......",
            "...SS............SS.......",
            "..BBBB....SS....BBBB......",
            "....GGGG......GGGG........",
            "....BBBB..SS..BBBB........",
            "......WWWW..GG..WWWW......",
            "......WWWW..GG..WWWW......",
            "..G....S....G....S....G...",
            "......SS....GG....SS......",
            "........BBBBBB............",
            "....GGGG..........GGGG....",
            "............BBBB..........",
            "..........SSBBBBSS........",
            ".........SSSBBBBSSS.......",
            ".........SSSBXYBSSS.......",
            ".........SSSBYYBSSS......."
        }
    ),

    STAGE_FIVE (
        "Stage Five",
        5,
        enemyOrder(
            TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_ARMOR, TankType.ENEMY_FAST, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_ARMOR, TankType.ENEMY_FAST, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_ARMOR, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_FAST, TankType.ENEMY_STEEL_BREAKER
        ),
        spawnPoints(
            new Vector2(2, 1),
            new Vector2(8, 1),
            new Vector2(13, 1),
            new Vector2(23, 1)
        ),
        defaultPlayerSpawnPoints(),
        defaultBirdPosition(),
        new String[] {
            "B...SSGGSS...............B",
            "....SSGGSS................",
            "..GGGG..GGGSS.......IIII..",
            "..GGGG..GGGSS.......IIII..",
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
            "SSSSSS......BBBB......B...",
            "SSSSSS......BXYB..........",
            "BSSSSS......BYYB.........B"
        }
    );

    private final String name;
    private final int levelid;
    private final List<TankType> enemyTankTypes;
    private final List<Vector2> enemySpamPoints;
    private final List<Vector2> playerSpawnPoints;
    private final Vector2 birdPosition;
    private final String[] mapLayout;

    private MapData(
        String name,
        int levelid,
        List<TankType> enemyTankTypes,
        List<Vector2> enemySpamPoints,
        List<Vector2> playerSpawnPoints,
        Vector2 birdPosition,
        String[] mapLayout
    ) {
        this.name = name;
        this.levelid = levelid;
        this.enemyTankTypes = enemyTankTypes;
        this.enemySpamPoints = enemySpamPoints;
        this.playerSpawnPoints = playerSpawnPoints;
        this.birdPosition = birdPosition;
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

    public List<Vector2> getEnemySpawnPoints() {
        return enemySpamPoints;
    }

    public List<Vector2> getPlayerSpawnPoints() {
        return playerSpawnPoints;
    }

    public int getEnemyCount() {
        return enemyTankTypes.size();
    }

    public List<TankType> getEnemyTankTypes() {
        return enemyTankTypes;
    }

    public TankType getEnemyTankType(int index) {
        return enemyTankTypes.get(index);
    }

    public int geyMapLayoutWidth() {
        return mapLayout[0].length();
    }

    public Vector2 getBirdPosition() {
        return birdPosition;
    }

    public int geyMapLayoutHeight() {
        return mapLayout.length;
    }

    private static List<TankType> enemyOrder(TankType... tankTypes) {
        return new ArrayList<>(List.of(tankTypes));
    }

    private static List<Vector2> spawnPoints(Vector2... spawnPoints) {
        return new ArrayList<>(List.of(spawnPoints));
    }

    private static List<Vector2> defaultPlayerSpawnPoints() {
        return spawnPoints(
            new Vector2(10, 25),
            new Vector2(20, 25)
        );
    }

    private static Vector2 defaultBirdPosition() {
        return new Vector2(13, 24);
    }
}
