package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Asset.Image.*;
import com.TheGame.Objects.Effect;
import com.TheGame.Objects.EffectType;
import com.TheGame.Objects.PowerUp;
import com.TheGame.Objects.PowerUpType;
import com.TheGame.Tank.EnemyTank;
import com.TheGame.Tank.PlayerTank;
import com.TheGame.Tank.PlayerType;
import com.TheGame.Tank.TankType;

import java.util.List;
import java.util.ArrayList;

public class MapManager extends PortakalScript {
    private static final double PIXELS_PER_UNIT = 64.0;
    private static final double TILE_PIXELS = 24.0;

    private final SpriteAtlas battleCityAtlas;
    private final List<Block> blocks;
    private int nextEntityId;
    private final MapData mapData;
    private final int playerCount;

    public MapManager(SpriteAtlas battleCityAtlas, MapData data, int playerCount) {
        super();
        this.battleCityAtlas = battleCityAtlas;
        blocks = new ArrayList<>();
        nextEntityId = 300;
        this.mapData = data;
        this.playerCount = playerCount;
    }

    public void createMap() {
        String[] mapLayout = mapData.getMapLayout();

        for (int i = 0; i < playerCount; i++) {
            Entity e = InstanceFromScript(100+i, "Player_"+i, new PlayerTank(battleCityAtlas, PlayerType.PLAYER1));
            e.setTransform(tileTransform(mapData.getPlayerSpawnPoints().get(i)));
        }

        // for (int i = 0; i < mapData.getEnemyCount(); i++) {
        //     Entity e = InstanceFromScript(200+i, "Enemy_"+i, new EnemyTank(battleCityAtlas, TankType.ENEMY1));
        //     e.setTransform(tileTransform(mapData.getEnemySpamPoints().get(i)));
        // }

        for (int row = 0; row < mapLayout.length; row++) {
            String line = mapLayout[row];
            for (int col = 0; col < line.length(); col++) {
                createBlock(line.charAt(col), row, col);
            }
        }

        InstanceFromScript(500, "powerup", 
            new PowerUp(
                new Transform(0,-1.0f), 
                battleCityAtlas,
                PowerUpType.SHIELD
            )
        );

        InstanceFromScript(600, "explosion", 
            new Effect(
                battleCityAtlas, 
                getTransform(), 
                EffectType.EXPLOSION
            )
        );
    }

    private void createBlock(char tile, int row, int col) {
        Block block = createBlockForTile(tile, tileTransform(row, col));

        if (block == null) {
            return;
        }

        Entity blockEntity = Instance(nextEntityId++, "map_block_" + row + "_" + col);
        blockEntity.addScript(block);
        blocks.add(block);
    }

    private Block createBlockForTile(char tile, Transform transform) {
        switch (tile) {
            case 'B':
                return new Block(BlockType.BRICK, battleCityAtlas.getSpriteWidthName(BlockType.BRICK.getSpriteName()), transform);
            case 'S':
                return new Block(BlockType.STEEL, battleCityAtlas.getSpriteWidthName(BlockType.STEEL.getSpriteName()), transform);
            case 'G':
                return new Block(BlockType.GRASS, battleCityAtlas.getSpriteWidthName(BlockType.GRASS.getSpriteName()), transform);
            case 'I':
                return new Block(BlockType.IRON_PLANE, battleCityAtlas.getSpriteWidthName(BlockType.IRON_PLANE.getSpriteName()), transform);
            case 'W':
                return new WaterBlock(battleCityAtlas.getSpritePackageWidthNames(BlockType.WATER.getSpriteNameList()), transform);
            case 'X':
                return new Bird(
                    battleCityAtlas.getSpriteWidthName(BlockType.BIRD.getSpriteNameList().get(0)),
                    battleCityAtlas.getSpriteWidthName(BlockType.BIRD.getSpriteNameList().get(1)), 
                    transform);
            default:
                return null;
        }
    }

    private Transform tileTransform(Vector2 v) {
        return tileTransform((int) v.y, (int) v.x);
    }

    private Transform tileTransform(int row, int col) {
        double mapWidth = mapData.geyMapLayoutWidth() * TILE_PIXELS;
        double mapHeight = mapData.geyMapLayoutHeight() * TILE_PIXELS;
        double x = col * TILE_PIXELS - mapWidth / 2.0;
        double y = mapHeight / 2.0 - row * TILE_PIXELS;

        return new Transform(x / PIXELS_PER_UNIT, y / PIXELS_PER_UNIT);
    }

    @Override
    public void Start() {
        // Initialization logic for the map
        createMap();
    }

    @Override
    public void Update(double deltaTime) {
        // Map update logic
        /*
            * create enemy in period, decrease enemyCount
            * create power up random position and time and type
            * 
         */
    }
}
