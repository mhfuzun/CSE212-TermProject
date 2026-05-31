package com.TheGame.GameScene.Map;

import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Types.Vector2;
import com.TheGame.GameScene.Tank.TankType;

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
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..................................",
            "..................................",
            "...SS.......SS.......SS......SS...",
            "..................................",
            "..................................",
            "..................................",
            ".BBB....B...BBBBB.BBBBB.B....BBBB.",
            ".B..B..B.B....B.....B...B....B....",
            ".BBB..B...B...B.....B...B....BBB..",
            ".B..B.BBBBB...B.....B...B....B....",
            ".BBB..B...B...B.....B...BBBB.BBBB.",
            "..................................",
            "........BB..BBB.BBBBB.B...B.......",
            ".......B..B..B....B...B...B.......",
            "......B......B....B....BBB........",
            "......B......B....B.....B.........",
            ".......B..B..B....B.....B.........",
            "GG......BB..BBB...B.....B.......GG",
            "GG..............................GG",
            "GGGG..........................GGGG",
            "GGGG..........................GGGG",
            "SSGGGG......................GGGGSS",
            "SSGGGG.........BBBB.........GGGGSS",
            "SSSSGGGG.......BXYB.......GGGGSSSS",
            "SSSSGGGG.......BYYB.......GGGGSSSS",
        }
    ),

    STAGE_TWO (
        "Stage Two",
        2,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_FAST,
            TankType.ENEMY_BASIC, TankType.ENEMY_FAST, TankType.ENEMY_BASIC, TankType.ENEMY_FAST
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..................................",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BBSSBB..BB..BB..BB..",
            "..BB..BB..BB..BBSSBB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..........BB..BB..BB..",
            "..BB..BB..BB..........BB..BB..BB..",
            "..............BB..BB..............",
            "..............BB..BB..............",
            "BB..BBBBBB............BBBBBB....BB",
            "SS..BBBBBB............BBBBBB....SS",
            "..............BB..BB..............",
            "..............BBBBBB..............",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..BB..BB..BB..BB..BB..",
            "..BB..BB..BB..........BB..BB..BB..",
            "..BB..BB..BB..........BB..BB..BB..",
            "..BB..BB.......BBBB.......BB..BB..",
            "..BB..BB.......BXYB.......BB..BB..",
            "...............BYYB..............."
        }
    ),

    STAGE_THREE (
        "Stage Three",
        3,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..................................",
            "..BB......BB..........BB......BB..",
            "..BB......BB....SS....BB......BB..",
            "..................................",
            "....BBBB..................BBBB....",
            "....B..B..................B..B....",
            "....BBBB......GGGGGG......BBBB....",
            "..............GGGGGG..............",
            "..BB..BB..................BB..BB..",
            "..BB..BB....BB......BB....BB..BB..",
            "............BB......BB............",
            "....SS........................SS..",
            "....SS..........WWWW..........SS..",
            "............BB......BB............",
            "..BB..BB....BB......BB....BB..BB..",
            "..BB..BB..................BB..BB..",
            "..............GGGGGG..............",
            "....BBBB......GGGGGG......BBBB....",
            "....B..B..................B..B....",
            "....BBBB..................BBBB....",
            "..........BB..........BB..........",
            "..........BB..........BB..........",
            "...............BBBB...............",
            "...............BXYB...............",
            "...............BYYB..............."
        }
    ),

    STAGE_FOUR (
        "Stage Four",
        4,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_STEEL_BREAKER
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..SS..........................SS..",
            "..SS....BB..BB......BB..BB....SS..",
            "........BB..BB......BB..BB........",
            "....GGGG..................GGGG....",
            "....GGGG..BBBB....BBBB..GGGG......",
            "..BB......B..B....B..B......BB....",
            "..BB......BBBB....BBBB......BB....",
            "..........SS........SS............",
            "BBBB............WW............BBBB",
            "B..B............WW............B..B",
            "BBBB..BB..................BB..BBBB",
            "......BB....BBBB..BBBB....BB......",
            "......BB....B........B....BB......",
            "..SS........B..SSSS..B........SS..",
            "..SS........B..SSSS..B........SS..",
            "......BB....B........B....BB......",
            "......BB....BBBB..BBBB....BB......",
            "BBBB..BB..................BB..BBBB",
            "B..B............GG............B..B",
            "BBBB............GG............BBBB",
            "..........BB..........BB..........",
            "..SS......BB..........BB......SS..",
            "...............BBBB...............",
            "...............BXYB...............",
            "...............BYYB..............."
        }
    ),

    STAGE_FIVE (
        "Stage Five",
        5,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_ARMOR,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..BB..BB..................BB..BB..",
            "..BB..BB....SSSS..SSSS....BB..BB..",
            "..........BB..........BB..........",
            "GGGG......BB..WWWW..BB......GGGG..",
            "GGGG..........WWWW..........GGGG..",
            "..SS....BBBB........BBBB....SS....",
            "..SS....B..B........B..B....SS....",
            "........BBBB..SSSS..BBBB..........",
            "BBBB......................BBBB....",
            "B..B....BB..........BB....B..B....",
            "BBBB....BB....II....BB....BBBB....",
            "..............II..................",
            "....WWWW..................WWWW....",
            "....WWWW....BBBBBBBB....WWWW......",
            "..BB........B......B........BB....",
            "..BB........B..SS..B........BB....",
            "..........BBB......BBB............",
            "..GGGG......................GGGG..",
            "..GGGG..BB..........BB......GGGG..",
            "........BB..........BB............",
            "....SS......BBBBBBBB......SS......",
            "....SS..........BB..........SS....",
            "...............BBBB...............",
            "...............BXYB...............",
            "...............BYYB..............."
        }
    ),

    STAGE_SIX (
        "Stage Six",
        6,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "SS........BB..........BB........SS",
            "SS..BBBB..BB..GGGG..BB..BBBB..SS..",
            "..SS..BB..GG..WW..WW..GG..BB..SS..",
            "......BB......WW..WW......BB......",
            "BBBB..BB..SS..........SS..BB..BBBB",
            "B..B......SS....II....SS......B..B",
            "BBBB..GG......BB..BB......GG..BBBB",
            "......GG..BB..BB..BB..BB..GG......",
            "..SS......BB..........BB......SS..",
            "..SS..BBBB....SS..SS....BBBB..SS..",
            "........B......S..S......B........",
            "WWWW....B................B....WWWW",
            "WWWW....BBBB..BBBB..BBBBBB....WWWW",
            "..............BB..BB..............",
            "..GGGG..BB............BB..GGGG....",
            "..GGGG..BB..SS....SS..BB..GGGG....",
            "BBBB........SS....SS........BBBB..",
            "B..B....BB............BB....B..B..",
            "BBBB....BBBB..WW..BBBBBB....BBBB..",
            ".............BBWWWWBB.............",
            "....SS......BB....BB......SS......",
            "..SSSS..........BB..........SSSS..",
            "...............BBBB...............",
            "...............BXYB...............",
            "...............BYYB..............."
        }
    ),

    STAGE_SEVEN (
        "Stage Seven",
        7,
        enemyOrder(
            TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_ARMOR,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_STEEL_BREAKER
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "SSSS..........................SSSS",
            "S..S..BB..BB..........BB..BB..S..S",
            "SSSS..BB..BB..WWWWWW..BB..BB..SSSS",
            "......GG......WWWWWW......GG......",
            "..BBBBGG..SS..........SS..GGBBBB..",
            "..B..B....SS..BBBBBB..SS....B..B..",
            "..BBBB........B....B........BBBB..",
            "........BBBB..B.SS.B..BBBB........",
            "WWWW....B..B..B.SS.B..B..B....WWWW",
            "WWWW....BBBB..B....B..BBBB....WWWW",
            "..SS..........BBBBBB..........SS..",
            "..SS..BBBB..............BBBB..SS..",
            "......B..B..SSSS..SSSS..B..B......",
            "GGGG..BBBB..S........S..BBBB..GGGG",
            "GGGG........S..WWWW..S........GGGG",
            "......BBBB..S..WWWW..S..BBBB......",
            "..SS..B..B..SSSS..SSSS..B..B..SS..",
            "..SS..BBBB..............BBBB..SS..",
            "..........BB..GGGGGG..BB..........",
            "BBBB......BB..GGGGGG..BB......BBBB",
            "B..B..SS..........BB..........B..B",
            "BBBB..SS..BBBB....BBBB..SS....BBBB",
            "....SSSS......BBBB......SSSS......",
            "...............BBBB...............",
            "...............BXYB...............",
            "...............BYYB..............."
        }
    ),

    STAGE_EIGHT (
        "Stage Eight",
        8,
        enemyOrder(
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_BASIC, TankType.ENEMY_BASIC,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_FAST, TankType.ENEMY_FAST,
            TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR, TankType.ENEMY_ARMOR,
            TankType.ENEMY_ARMOR,
            TankType.ENEMY_STEEL_BREAKER, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_ARMOR, TankType.ENEMY_STEEL_BREAKER,
            TankType.ENEMY_STEEL_BREAKER
        ),
        autoEnemySpawnPoints(),
        autoPlayerSpawnPoints(),
        autoBirdPosition(),
        new String[] {
            "..................................",
            "..................................",
            "...BSBG..B.B..BBBBBB..B.B..GBSB...",
            "....BG....B.BBBB..BBBB.B....GB....",
            "BBBBG.......B.BBBBBB.B.......GBBBB",
            "..................................",
            ".......SS...GGGGGGGGGG...SS.......",
            "BBB..SS....BBBBBBBBBBBB....SS..BBB",
            "..BB..........................BB..",
            "..............IIIIII..............",
            "WWWWWBBWWWWWWWWWBBWWWWWWWWWBBWWWWW",
            "WWWWWBBWWWWWWWWWBBWWWWWWWWWBBWWWWW",
            "WWWWWBBWWWWWWWWWBBWWWWWWWWWBBWWWWW",
            "WWWWWBBWWWWWWWWWBBWWWWWWWWWBBWWWWW",
            "...BB..B..B....IIII....B.B...BB...",
            "SS........BB..GGGGGG..BB........SS",
            ".....B...BBBBGGGGGGGGBBBB...B.....",
            ".....BB..BBBBBGGGGGGBBBBB..BB.....",
            "BBB....BB....BBBSSBBB....BB....BBB",
            "BBB....BB..S.BBBBBBBB.S..BB....BBB",
            ".........B...B.B..B.B...B.........",
            "..........BBB...BB...BBB..........",
            ".............BB....BB.............",
            ".B.B.B.BBS.....BBBB.....SBB.B.B.B.",
            ".BBBBBBBBB.....BXYB.....BBBBBBBBB.",
            ".B.B.B.BBS.....BYYB.....SBB.B.B.B."
        }
    ),
    ;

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
        this.mapLayout = mapLayout;

        validateMapLayout(mapLayout);

        this.birdPosition = birdPosition != null ? birdPosition : findBirdPosition(mapLayout);
        this.enemySpamPoints = enemySpamPoints != null
            ? enemySpamPoints
            : createDefaultEnemySpawnPoints(geyMapLayoutWidth(), this.birdPosition);
        this.playerSpawnPoints = playerSpawnPoints != null
            ? playerSpawnPoints
            : createDefaultPlayerSpawnPoints(geyMapLayoutWidth(), geyMapLayoutHeight(), this.birdPosition);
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

    private static List<Vector2> autoEnemySpawnPoints() {
        return null;
    }

    private static List<Vector2> autoPlayerSpawnPoints() {
        return null;
    }

    private static Vector2 autoBirdPosition() {
        return null;
    }

    private static List<Vector2> createDefaultEnemySpawnPoints(int width, Vector2 birdPosition) {
        return spawnPoints(
            new Vector2(2, 1),
            new Vector2(Math.max(2, width / 3), 1),
            new Vector2(Math.max(2, Math.min(width - 3, (int)birdPosition.x)), 1),
            new Vector2(Math.max(2, (width * 2) / 3), 1),
            new Vector2(Math.max(2, width - 3), 1)
        );
    }

    private static List<Vector2> createDefaultPlayerSpawnPoints(int width, int height, Vector2 birdPosition) {
        int row = Math.max(0, height - 1);
        int playerOneX = Math.max(0, Math.min(width - 1, (int)birdPosition.x - 5));
        int playerTwoX = Math.max(0, Math.min(width - 1, (int)birdPosition.x + 7));

        return spawnPoints(
            new Vector2(playerOneX, row),
            new Vector2(playerTwoX, row)
        );
    }

    private static Vector2 findBirdPosition(String[] mapLayout) {
        for (int row = 0; row < mapLayout.length; row++) {
            int col = mapLayout[row].indexOf('X');

            if (col >= 0) {
                return new Vector2(col, row);
            }
        }

        int height = mapLayout.length;
        int width = mapLayout[0].length();
        return new Vector2(width / 2, Math.max(0, height - 2));
    }

    private static void validateMapLayout(String[] mapLayout) {
        if (mapLayout == null || mapLayout.length == 0) {
            throw new IllegalArgumentException("Map layout can not be empty.");
        }

        int width = mapLayout[0].length();

        for (String row : mapLayout) {
            if (row.length() != width) {
                throw new IllegalArgumentException("All map rows must have the same width.");
            }
        }
    }
}
