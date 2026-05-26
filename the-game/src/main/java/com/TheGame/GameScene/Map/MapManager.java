package com.TheGame.GameScene.Map;

import java.awt.Color;

import com.PortakalMini.Components.RectangleRendererComponent;
import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.TheGame.Canvas.CanvasManager;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameResult;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.GameCfg;
import com.TheGame.GameScene.Objects.Effect;
import com.TheGame.GameScene.Objects.EffectType;
import com.TheGame.GameScene.Objects.PowerUp;
import com.TheGame.GameScene.Objects.PowerUpType;
import com.TheGame.GameScene.Tank.EnemyTank;
import com.TheGame.GameScene.Tank.PlayerTank;
import com.TheGame.GameScene.Tank.PlayerType;
import com.TheGame.GameScene.Tank.Tank;
import com.TheGame.GameScene.Types.PlayerScoreType;
import com.TheGame.GameScene.Types.PlayerScoreTable;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;
import java.util.Iterator;

public class MapManager extends PortakalScript implements GameSceneService {
    private final AbstractMapConfiguration mapData;
    private final int playerCount;
    private final Random random;
    private final GameManager gameManager;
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
    private boolean stageFinished;

    private double ironShealdForBird_leftTime;

    private Map<PlayerTank, PlayerScoreTable> playerScoreTables;

    public MapManager(AbstractMapConfiguration data, int playerCount) {
        this(data, playerCount, null);
    }

    public MapManager(AbstractMapConfiguration data, int playerCount, GameManager gameManager) {
        super();

        this.mapData = data;
        this.playerCount = playerCount;
        this.random = new Random();
        this.gameManager = gameManager;
        this.remainingEnemyCount = mapData.getEnemyCount();

        nextEntityId = 300;
        nextEnemyId = 0;
        nextPowerUpId = 0;
        enemySpawnTimer = 0;
        powerUpSpawnTimer = GameCfg.POWER_UP_SPAWN_INTERVAL;
        stageFinished = false;
        blocks = new HashMap<>();
        players = new ArrayList<>();
        activeEnemies = new ArrayList<>();
        playerScoreTables = new HashMap<>();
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
            playerScoreTables.put(pTank, new PlayerScoreTable(pt));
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
            new Vector2(-5, mapHeightBlockCount)
        ));
        InstanceFromScript(401, "sideWall_1", new SideWall( // top
            tileTransform(0, 0), 
            new Vector2(mapWidthBlockCount, -5)
        ));
        InstanceFromScript(402, "sideWall_2", new SideWall( // right
            tileTransform(mapHeightBlockCount, mapWidthBlockCount), 
            new Vector2(5, -mapHeightBlockCount)
        ));
        InstanceFromScript(403, "sideWall_3", new SideWall( // bottom
            tileTransform(mapHeightBlockCount, mapWidthBlockCount), 
            new Vector2(-mapWidthBlockCount, 5)
        ));
        
        syncCanvasState();
    }

    private void createMapBackground(int mapWidthBlockCount, int mapHeightBlockCount) {
        double width = mapWidthBlockCount * GameCfg.MAP_TILE_PIXELS / GameCfg.MAP_PIXELS_PER_UNIT;
        double height = mapHeightBlockCount * GameCfg.MAP_TILE_PIXELS / GameCfg.MAP_PIXELS_PER_UNIT;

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
        double mapWidth = mapData.geyMapLayoutWidth() * GameCfg.MAP_TILE_PIXELS;
        double mapHeight = mapData.geyMapLayoutHeight() * GameCfg.MAP_TILE_PIXELS;
        double x = col * GameCfg.MAP_TILE_PIXELS - mapWidth / 2.0;
        double y = mapHeight / 2.0 - row * GameCfg.MAP_TILE_PIXELS;

        return new Transform(x / GameCfg.MAP_PIXELS_PER_UNIT, y / GameCfg.MAP_PIXELS_PER_UNIT);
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
    public void pause() {
        SoundManager.stopSound(SoundType.TRACK1);
        SoundManager.playSound(SoundType.PAUSE);
    }

    @Override
    public void resume() {
    }

    @Override
    public void Update(double deltaTime) {
        if (stageFinished) return;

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
        if (activeEnemies.size() >= GameCfg.MAX_ACTIVE_ENEMY_COUNT) return;

        enemySpawnTimer -= deltaTime;
        if (enemySpawnTimer <= 0) {
            createRandomPosEnemy(nextEnemyId++);
            enemySpawnTimer = GameCfg.ENEMY_SPAWN_INTERVAL;
        }
    }

    private void updatePowerUpSpawn(double deltaTime) {
        powerUpSpawnTimer -= deltaTime;
        if (powerUpSpawnTimer <= 0) {
            createRandomPowerUp();
            powerUpSpawnTimer = GameCfg.POWER_UP_SPAWN_INTERVAL;
        }
    }

    private void createRandomPowerUp() {
        Transform transform = randomFreeTileTransform();
        PowerUpType[] powerUpTypes = PowerUpType.values();
        PowerUpType type = powerUpTypes[random.nextInt(powerUpTypes.length)];

        createPowerUp(transform, type);
    }

    private void createPowerUp(Transform transform, PowerUpType type) {
        if (transform == null) return;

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
        if (activeEnemies.size() >= GameCfg.MAX_ACTIVE_ENEMY_COUNT) return;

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
        killEnemyTank(tank, null);
    }

    public void killEnemyTank(EnemyTank tank, PlayerTank killer) {
        Iterator<EnemyTank> it1 = activeEnemies.iterator();

        while (it1.hasNext()) {
            EnemyTank eTank = (EnemyTank)it1.next();
            if (eTank == tank) {
                it1.remove();

                enemyKilled(killer, eTank, eTank.getTransform());

                Destroy(eTank.Self());
                syncEnemyCount();
                checkStageClear();
            }
        }
    }

    public void killAllEnemyTanks() {
        killAllEnemyTanks(null);
    }

    public void killAllEnemyTanks(PlayerTank killer) {
        killAllEnemyTanks(killer, true);
    }

    private void killAllEnemyTanks(PlayerTank killer, boolean awardKills) {
        Iterator<EnemyTank> it1 = activeEnemies.iterator();

        while (it1.hasNext()) {
            EnemyTank eTank = (EnemyTank)it1.next();

            it1.remove();
            if (awardKills) {
                enemyKilled(killer, eTank, eTank.getTransform());
            }
            Destroy(eTank.Self());
        }

        syncEnemyCount();
        checkStageClear();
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

        if (players.isEmpty()) {
            if (canvasManager != null) {
                canvasManager.setGameOverVisible(true);
            }

            finishStage(false);
        }
    }

    private void respawnPlayerTank(PlayerTank tank) {
        int spawnIndex = Math.min(
            tank.getPlayerType().getPlayerId(),
            mapData.getPlayerSpawnPoints().size() - 1
        );

        tank.respawnAt(tileTransform(mapData.getPlayerSpawnPoints().get(spawnIndex)));
        tank.activateRespawnShield();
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
        useBombPoweUp(null);
    }

    public void useBombPoweUp(PlayerTank player) {
        for (EnemyTank eTank : activeEnemies) {
            createEffect(EffectType.EXPLOSION_LONG, new Transform(eTank.getTransform().position));
        }

        if (!activeEnemies.isEmpty()) SoundManager.playSound(SoundType.DIE);

        killAllEnemyTanks(player, false);
    }

    public void useClockPowerUp(double time) {
        for (EnemyTank eTank : activeEnemies) {
            eTank.freezeWithTime(time);
        }
    }

    public Vector2 getEnemyTargetPosition(EnemyTank enemyTank) {
        Vector2 birdPosition = tileTransform(mapData.getBirdPosition()).position;

        if (players.isEmpty() || random.nextDouble() < GameCfg.ENEMY_BIRD_TARGET_CHANCE) {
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

    private void checkStageClear() {
        if (remainingEnemyCount <= 0 && activeEnemies.isEmpty()) {
            finishStage(true);
        }
    }

    public void finishStage(boolean stageClear) {
        if (stageFinished) return;

        stageFinished = true;

        if (gameManager != null) {
            gameManager.finishGame(
                new GameResult(
                    mapData,
                    playerCount,
                    stageClear,
                    playerScoreTables
                )
            );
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

    public EffectType getEffectTypeForPowerUp(PowerUpType powerUpType) {
        return EffectType.getEffectType(powerUpType.getXpValue());
    }

    public EffectType getEffectTypeForEnemy(EnemyTank enemy) {
        return EffectType.getEffectType(enemy.getType().getXpValue());
    }

    public void powerUpTaked(PlayerTank player, PowerUpType powerUpType, Transform transform) {
        if (powerUpType.getXpValue() > 0) {
            createEffect(getEffectTypeForPowerUp(powerUpType), transform);
        }
        addScore(player, powerUpType.getPlayerScoreType());
    }

    public void enemyKilled(PlayerTank player, EnemyTank enemy, Transform transform) {
        createEffect(getEffectTypeForEnemy(enemy), transform);
        addScore(player, enemy.getType().getPlayerScoreType());
    }

    private void addScore(PlayerTank player, PlayerScoreType scoreType) {
        PlayerScoreTable scoreTable = playerScoreTables.get(player);
        if (scoreTable != null && scoreType != null) {
            scoreTable.addScore(scoreType);
        }
    }

    public void hackDestryoAll() {
        killAllEnemyTanks();
    }

    public void hackGiveShield() {
        for (PlayerTank player : players) {
            player.activateShield(PowerUpType.SHIELD.getPlayerEffectTime());
        }
    }

    private int hackPowerCounter = 0;
    public void hackCreateNextPowerUp(Vector2 pos) {
        PowerUpType[] powerUpTypes = PowerUpType.values();
        createPowerUp(new Transform(pos), powerUpTypes[hackPowerCounter]);
        hackPowerCounter++;
        if (hackPowerCounter >= powerUpTypes.length) hackPowerCounter = 0;
    }
}
