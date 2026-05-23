package com.TheGame.Map;

import java.awt.Color;

import com.PortakalMini.Components.RectangleRendererComponent;
import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.TheGame.Canvas.CanvasManager;
import com.TheGame.Objects.Effect;
import com.TheGame.Objects.EffectType;
import com.TheGame.Objects.PowerUp;
import com.TheGame.Objects.PowerUpType;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.TheGame.Tank.EnemyTank;
import com.TheGame.Tank.PlayerTank;
import com.TheGame.Tank.PlayerType;
import com.TheGame.Tank.Tank;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.Iterator;

public class MapManager extends PortakalScript {
    private static final double PIXELS_PER_UNIT = 64.0;
    private static final double TILE_PIXELS = 24.0;
    private static final int MAX_ACTIVE_ENEMY_COUNT = 4;
    private static final double ENEMY_SPAWN_INTERVAL = 4.0;
    private static final double POWER_UP_SPAWN_INTERVAL = 10.0;

    private final MapData mapData;
    private final int playerCount;
    private final Random random;
    private CanvasManager canvasManager;

    private Map<Vector2, Block> blocks;
    private List<PlayerTank> players;
    private List<EnemyTank> activeEnemies;
    private int nextEntityId;
    private int nextEnemyId;
    private int nextPowerUpId;
    private int remainingEnemyCount;
    private double enemySpawnTimer;
    private double powerUpSpawnTimer;

    private double ironShealdForBird_leftTime;

    public MapManager(MapData data, int playerCount) {
        super();

        this.mapData = data;
        this.playerCount = playerCount;
        this.random = new Random();
        this.remainingEnemyCount = mapData.getEnemyCount();

        nextEntityId = 300;
        nextEnemyId = 0;
        nextPowerUpId = 0;
        enemySpawnTimer = 0;
        powerUpSpawnTimer = POWER_UP_SPAWN_INTERVAL;
        blocks = new HashMap<>();
        players = new ArrayList<>();
        activeEnemies = new ArrayList<>();
    }

    public void createMap() {
        String[] mapLayout = mapData.getMapLayout();
        int mapWidthBlockCount = mapData.geyMapLayoutWidth();
        int mapHeightBlockCount = mapData.geyMapLayoutHeight();

        // map background
        createMapBackground(mapWidthBlockCount, mapHeightBlockCount);

        // create players
        int _playerCount = 0;
        for (PlayerType pt : PlayerType.values()) {
            if (_playerCount >= playerCount) {
                break;
            }

            PlayerTank pTank = new PlayerTank(pt);
            Entity e = InstanceFromScript(100+_playerCount, "player_"+_playerCount, pTank);
            e.setTransform(tileTransform(mapData.getPlayerSpawnPoints().get(_playerCount)));

            pTank.setMapManager(this);
            players.add(pTank);
            _playerCount++;
        }
        
        // terrain
        for (int row = 0; row < mapLayout.length; row++) {
            String line = mapLayout[row];
            for (int col = 0; col < line.length(); col++) {
                createBlock(line.charAt(col), row, col);
            }
        }

        // sidewalls
        InstanceFromScript(400, "sideWall_0", new SideWall( // left
            tileTransform(0, 0), 
            new Vector2(-1, mapHeightBlockCount)
        ));
        InstanceFromScript(401, "sideWall_1", new SideWall( // top
            tileTransform(0, 0), 
            new Vector2(mapWidthBlockCount, -1)
        ));
        InstanceFromScript(402, "sideWall_2", new SideWall( // right
            tileTransform(mapHeightBlockCount, mapWidthBlockCount), 
            new Vector2(1, -mapHeightBlockCount)
        ));
        InstanceFromScript(403, "sideWall_3", new SideWall( // bottom
            tileTransform(mapHeightBlockCount, mapWidthBlockCount), 
            new Vector2(-mapWidthBlockCount, 1)
        ));
        
        syncCanvasState();
    }

    private void createMapBackground(int mapWidthBlockCount, int mapHeightBlockCount) {
        double width = mapWidthBlockCount * TILE_PIXELS / PIXELS_PER_UNIT;
        double height = mapHeightBlockCount * TILE_PIXELS / PIXELS_PER_UNIT;

        Entity background = Instance(nextEntityId++, "map_background");
        background.setTransform(tileTransform(0, 0));
        background.addComponent(new RectangleRendererComponent(width, -height, Color.BLACK));
    }

    private void createBlock(char tile, int row, int col) {
        Block block = createBlockForTile(tile, new Vector2(col, row), tileTransform(row, col));
        if (block == null) return;

        block.setMapManager(this);
        
        Entity blockEntity = Instance(nextEntityId++, "map_block_" + row + "_" + col);
        blockEntity.addScript(block);
        blocks.put(new Vector2(col, row), block);
    }

    private Block createBlockForTile(char tile, Vector2 tilePos, Transform transform) {
        switch (tile) {
            case 'B':
                return new Block(BlockType.BRICK, tilePos, transform);
            case 'S':
                return new Block(BlockType.STEEL, tilePos, transform);
            case 'G':
                return new Block(BlockType.GRASS, tilePos, transform);
            case 'I':
                return new Block(BlockType.IRON_PLANE, tilePos, transform);
            case 'W':
                return new WaterBlock(tilePos, transform);
            case 'X':
                return new Bird(tilePos, transform);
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

    private boolean isTileInMap(Vector2 pos) {
        return isTileInMap((int)pos.y, (int)pos.x);
    }

    private boolean isTileInMap(int row, int col) {
        return row >= 0 && row < mapData.geyMapLayoutHeight() && col >= 0 && col < mapData.geyMapLayoutWidth();
    }


    @Override
    public void Start() {
        // Initialization logic for the map
        createMap();
        SoundManager.playSound(SoundType.TRACK1);
    }

    @Override
    public void Update(double deltaTime) {
        if (ironShealdForBird_leftTime > 0)
            ironShealdForBird_leftTime -= deltaTime;
        
        if (ironShealdForBird_leftTime < 0) {
            ironShealdForBird_leftTime = 0;
            turnIntoBrickTheIronShealdForBird();
        }

        updateEnemySpawn(deltaTime);
        updatePowerUpSpawn(deltaTime);
    }

    private void updateEnemySpawn(double deltaTime) {
        if (remainingEnemyCount <= 0) return;
        if (activeEnemies.size() >= MAX_ACTIVE_ENEMY_COUNT) return;

        enemySpawnTimer -= deltaTime;
        if (enemySpawnTimer <= 0) {
            createRandomPosEnemy(nextEnemyId++);
            enemySpawnTimer = ENEMY_SPAWN_INTERVAL;
        }
    }

    private void updatePowerUpSpawn(double deltaTime) {
        powerUpSpawnTimer -= deltaTime;
        if (powerUpSpawnTimer <= 0) {
            createRandomPowerUp();
            powerUpSpawnTimer = POWER_UP_SPAWN_INTERVAL;
        }
    }

    private void createRandomPowerUp() {
        Transform transform = randomFreeTileTransform();
        if (transform == null) return;

        PowerUpType[] powerUpTypes = PowerUpType.values();
        PowerUpType type = powerUpTypes[random.nextInt(powerUpTypes.length)];
        int powerUpId = nextPowerUpId++;

        InstanceFromScript(
            700 + powerUpId,
            "powerup_" + powerUpId,
            new PowerUp(type, transform)
        );
    }

    private Transform randomFreeTileTransform() {
        for (int attempt = 0; attempt < 50; attempt++) {
            int row = random.nextInt(mapData.geyMapLayoutHeight());
            int col = random.nextInt(mapData.geyMapLayoutWidth());

            if (isTileAvailableForPowerUp(row, col)) {
                return tileTransform(row, col);
            }
        }

        return null;
    }

    private boolean isTileAvailableForPowerUp(int row, int col) {
        if (!isTileInMap(row, col)) return false;

        Block block = getBlockAt(new Vector2(col, row));
        return block == null || !block.getType().isSolid();
    }

    public void createRandomPosEnemy(int enemyId) {
        if (remainingEnemyCount <= 0) return;
        if (activeEnemies.size() >= MAX_ACTIVE_ENEMY_COUNT) return;

        int spawnPointId = random.nextInt(mapData.getEnemySpawnPoints().size());
        EnemyTank eTank = new EnemyTank(mapData.getEnemyTankType(enemyId));
        eTank.setMapManager(this);
        Entity e = InstanceFromScript(200+enemyId, "enemy_"+enemyId, eTank);
        e.setTransform(tileTransform(mapData.getEnemySpawnPoints().get(spawnPointId)));

        activeEnemies.add(eTank);
        remainingEnemyCount--;
        syncEnemyCount();
    }

    public void removeBlock(Vector2 tilePos) {
        Iterator<Map.Entry<Vector2, Block>> it = blocks.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Vector2, Block> entry = it.next();
            if (sameTile(entry.getValue().getTilePos(), tilePos)) {
                it.remove();
                return;
            }
        }
    }

    public void killTank(Tank tank) {
        if (activeEnemies.contains(tank)) {
            killEnemyTank((EnemyTank)tank);
        }

        if (players.contains(tank)) {
            killPlayerTank((PlayerTank)tank);
        }
    }

    public void killEnemyTank(EnemyTank tank) {
        Iterator<EnemyTank> it1 = activeEnemies.iterator();

        while (it1.hasNext()) {
            EnemyTank eTank = (EnemyTank)it1.next();
            if (eTank == tank) {
                it1.remove();

                Destroy(eTank.Self());
                syncEnemyCount();
            }
        }
    }

    public void killAllEnemyTanks() {
        Iterator<EnemyTank> it1 = activeEnemies.iterator();

        while (it1.hasNext()) {
            EnemyTank eTank = (EnemyTank)it1.next();

            it1.remove();
            Destroy(eTank.Self());
        }

        syncEnemyCount();
    }

    public void killPlayerTank(PlayerTank tank) {
        if (!players.contains(tank)) {
            return;
        }

        int lifeLeft = tank.loseLife();
        updatePlayerLife(tank);

        if (lifeLeft > 0) {
            respawnPlayerTank(tank);
            return;
        }

        Iterator<PlayerTank> it1 = players.iterator();
        while (it1.hasNext()) {
            if (it1.next() == tank) it1.remove();
        }

        Destroy(tank.Self());

        if (players.isEmpty() && canvasManager != null) {
            canvasManager.setGameOverVisible(true);
        }
    }

    private void respawnPlayerTank(PlayerTank tank) {
        int spawnIndex = Math.min(
            tank.getPlayerType().getPlayerId(),
            mapData.getPlayerSpawnPoints().size() - 1
        );

        tank.respawnAt(tileTransform(mapData.getPlayerSpawnPoints().get(spawnIndex)));
    }

    public void createEffect(EffectType type, Transform transform) {
        InstanceFromScript(600, "explosion", 
            new Effect(
                type,
                transform
            )
        );
    }

    public void createIronShealdForBird(double time) {
        ironShealdForBird_leftTime = time;

        turnAroundTheBird('S');
    }

    private void turnIntoBrickTheIronShealdForBird() {
        turnAroundTheBird('B');
    }

    private void turnAroundTheBird(char tileType) {
        List<Vector2> aroundList = new ArrayList<>();
        Vector2 root = mapData.getBirdPosition().add(new Vector2(-1, -1));
        
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                if (i == 0 || i == 3 || j == 0 || j == 3) {
                    Vector2 pos = root.add(new Vector2(i, j));
                    
                    if (isTileInMap(pos)) aroundList.add(pos);
                }
        
        for (Vector2 pos : aroundList) {
            Block block = getBlockAt(pos);
            if (block != null) {
                block.DestroyFromMapManager();
            }
        }

        for (Vector2 pos : aroundList) {
            createBlock(tileType, (int)pos.y, (int)pos.x);
        }
    }

    public void useBombPoweUp() {
        for (EnemyTank eTank : activeEnemies) {
            createEffect(EffectType.EXPLOSION_LONG, new Transform(eTank.getTransform().position));
        }

        if (!activeEnemies.isEmpty()) SoundManager.playSound(SoundType.DIE);

        killAllEnemyTanks();
    }

    public void useClockPowerUp(double time) {
        for (EnemyTank eTank : activeEnemies) {
            eTank.freezeWithTime(time);
        }
    }

    public Vector2 getEnemyTargetPosition(EnemyTank enemyTank) {
        Vector2 birdPosition = tileTransform(mapData.getBirdPosition()).position;

        if (players.isEmpty() || random.nextDouble() < 0.35) {
            return new Vector2(birdPosition);
        }

        PlayerTank closestPlayer = null;
        double closestDistance = Double.MAX_VALUE;

        for (PlayerTank player : players) {
            double distance = player.getTransform().position.sub(enemyTank.getTransform().position).length();

            if (distance < closestDistance) {
                closestDistance = distance;
                closestPlayer = player;
            }
        }

        if (closestPlayer == null) {
            return new Vector2(birdPosition);
        }

        return new Vector2(closestPlayer.getTransform().position);
    }

    public void setCanvasManager(CanvasManager canvasManager) {
        this.canvasManager = canvasManager;
        syncCanvasState();
    }

    public void updatePlayerLife(PlayerTank tank) {
        if (canvasManager != null) {
            canvasManager.setPlayerLife(tank.getPlayerType(), tank.getLifeCount());
        }
    }

    private void syncCanvasState() {
        if (canvasManager == null) return;

        canvasManager.setStageNumber(mapData.getLevelid());
        syncEnemyCount();

        for (PlayerType playerType : PlayerType.values()) {
            canvasManager.setPlayerPanelActive(playerType, playerType.getPlayerId() < playerCount);
        }

        for (PlayerTank player : players) {
            updatePlayerLife(player);
        }
    }

    private void syncEnemyCount() {
        if (canvasManager != null) {
            canvasManager.setEnemyCount(remainingEnemyCount + activeEnemies.size());
        }
    }

    private Block getBlockAt(Vector2 tilePos) {
        for (Block block : blocks.values()) {
            if (sameTile(block.getTilePos(), tilePos)) {
                return block;
            }
        }

        return null;
    }

    private boolean sameTile(Vector2 a, Vector2 b) {
        return (int)a.x == (int)b.x && (int)a.y == (int)b.y;
    }
}
