package com.TheGame.GameScene.Map;

import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Types.Vector2;
import com.TheGame.GameScene.Tank.TankType;
import com.TheGame.Storage.MapLayoutData;

public class ConstructorMapConfiguration extends AbstractMapConfiguration {
    private final static MapData DEFAULT_MAP_DATA = MapData.STAGE_ONE;
    private final MapLayoutData mapLayoutData;
    private final Vector2 birdPosition;
    private final List<Vector2> enemySpawnPoints;
    private final List<Vector2> playerSpawnPoints;

    public ConstructorMapConfiguration(MapLayoutData mapLayoutData) {
        super(true);
        this.mapLayoutData = normalizeMapLayoutData(mapLayoutData);
        this.birdPosition = findOrCreateBirdPosition(this.mapLayoutData.mapLayout);
        this.enemySpawnPoints = createDefaultEnemySpawnPoints(
            this.mapLayoutData.mapWidth,
            this.mapLayoutData.mapHeight,
            this.birdPosition
        );
        this.playerSpawnPoints = createDefaultPlayerSpawnPoints(
            this.mapLayoutData.mapWidth,
            this.mapLayoutData.mapHeight,
            this.birdPosition
        );
    }

    @Override
    public String getName() {
        return mapLayoutData.name;
    }

    @Override
    public int getLevelid() {
        return 1;
    }

    @Override
    public String[] getMapLayout() {
        return mapLayoutData.mapLayout;
    }

    @Override
    public List<Vector2> getEnemySpamPoints() {
        return enemySpawnPoints;
    }

    @Override
    public List<Vector2> getEnemySpawnPoints() {
        return enemySpawnPoints;
    }

    @Override
    public List<Vector2> getPlayerSpawnPoints() {
        return playerSpawnPoints;
    }

    @Override
    public int getEnemyCount() {
        return DEFAULT_MAP_DATA.getEnemyCount();
    }

    @Override
    public List<TankType> getEnemyTankTypes() {
        return DEFAULT_MAP_DATA.getEnemyTankTypes();
    }

    @Override
    public TankType getEnemyTankType(int index) {
        return DEFAULT_MAP_DATA.getEnemyTankType(index);
    }

    @Override
    public Vector2 getBirdPosition() {
        return birdPosition;
    }

    @Override
    public int geyMapLayoutHeight() {
        return mapLayoutData.mapHeight;
    }

    @Override
    public int geyMapLayoutWidth() {
        return mapLayoutData.mapWidth;
    }

    private static MapLayoutData normalizeMapLayoutData(MapLayoutData source) {
        if (source == null || source.mapLayout == null || source.mapLayout.length == 0) {
            throw new IllegalArgumentException("Map layout can not be empty.");
        }

        int width = source.mapLayout[0].length();
        if (width <= 0) {
            throw new IllegalArgumentException("Map layout can not have empty rows.");
        }

        String[] layout = new String[source.mapLayout.length];
        for (int row = 0; row < source.mapLayout.length; row++) {
            String line = source.mapLayout[row];
            if (line == null || line.length() != width) {
                throw new IllegalArgumentException("All map rows must have the same width.");
            }

            layout[row] = line;
        }

        return new MapLayoutData(source.name, layout, width, layout.length);
    }

    private static Vector2 findOrCreateBirdPosition(String[] mapLayout) {
        for (int row = 0; row < mapLayout.length; row++) {
            int col = mapLayout[row].indexOf('X');

            if (col >= 0) {
                return new Vector2(col, row);
            }
        }

        int row = Math.max(0, mapLayout.length - 2);
        int col = mapLayout[0].length() / 2;
        char[] rowChars = mapLayout[row].toCharArray();
        rowChars[col] = 'X';
        mapLayout[row] = new String(rowChars);
        return new Vector2(col, row);
    }

    private static List<Vector2> createDefaultEnemySpawnPoints(int width, int height, Vector2 birdPosition) {
        List<Vector2> spawnPoints = new ArrayList<>();
        int spawnRow = clamp(1, 0, height - 1);

        spawnPoints.add(new Vector2(clamp(2, 0, width - 1), spawnRow));
        spawnPoints.add(new Vector2(clamp(width / 3, 0, width - 1), spawnRow));
        spawnPoints.add(new Vector2(clamp((int)birdPosition.x, 0, width - 1), spawnRow));
        spawnPoints.add(new Vector2(clamp((width * 2) / 3, 0, width - 1), spawnRow));
        spawnPoints.add(new Vector2(clamp(width - 3, 0, width - 1), spawnRow));

        return spawnPoints;
    }

    private static List<Vector2> createDefaultPlayerSpawnPoints(int width, int height, Vector2 birdPosition) {
        int row = Math.max(0, height - 1);
        List<Vector2> spawnPoints = new ArrayList<>();

        spawnPoints.add(new Vector2(clamp((int)birdPosition.x - 5, 0, width - 1), row));
        spawnPoints.add(new Vector2(clamp((int)birdPosition.x + 7, 0, width - 1), row));

        return spawnPoints;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
