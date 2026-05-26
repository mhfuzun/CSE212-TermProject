package com.TheGame.Constructor;

import java.awt.Color;
import java.awt.event.KeyEvent;

import com.PortakalMini.Entity;
import com.PortakalMini.Components.RectangleRendererComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;
import com.TheGame.GameCfg;
import com.TheGame.Main;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.GameScene.Map.BlockType;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.TheGame.Storage.MapLayoutData;

public class ConstructorManager extends PortakalScript implements GameSceneService {
    private static final char[] TILE_ORDER = {'.', 'B', 'S', 'G', 'I', 'W', 'X'};
    private static final Color MAP_BACKGROUND_COLOR = new Color(38.8f/256, 38.8f/256, 38.8f/256);

    private String name;
    private String[] map;
    private int mapWidth;
    private int mapHeight;
    private Block[][] blocks;

    private Entity cursorEntity;
    private int cursorRow;
    private int cursorCol;
    private int nextEntityId;

    public ConstructorManager(String name, int width, int height, boolean loadFromStorage) {
        this.name = normalizeName(name);
        this.cursorRow = 0;
        this.cursorCol = 0;
        this.nextEntityId = 1000;

        if (!loadFromStorage || !loadMapData()) {
            createEmptyMap(width, height);
        }
    }

    @Override
    public void Start() {
        createBackground();
        generateMap();
        createCursor();
    }

    @Override
    public void Update(double deltaTime) {
        if (isKeyPressed(KeyEvent.VK_W) || isKeyPressed(KeyEvent.VK_UP)) {
            moveCursor(-1, 0);
        }

        if (isKeyPressed(KeyEvent.VK_S) || isKeyPressed(KeyEvent.VK_DOWN)) {
            moveCursor(1, 0);
        }

        if (isKeyPressed(KeyEvent.VK_A) || isKeyPressed(KeyEvent.VK_LEFT)) {
            moveCursor(0, -1);
        }

        if (isKeyPressed(KeyEvent.VK_D) || isKeyPressed(KeyEvent.VK_RIGHT)) {
            moveCursor(0, 1);
        }

        if (isKeyPressed(KeyEvent.VK_SPACE)) {
            SoundManager.playSound(SoundType.COUNTUP);
            cycleCurrentTile();
        }
    }

    private void createBackground() {
        double width = mapWidth * GameCfg.MAP_TILE_PIXELS / GameCfg.MAP_PIXELS_PER_UNIT;
        double height = mapHeight * GameCfg.MAP_TILE_PIXELS / GameCfg.MAP_PIXELS_PER_UNIT;

        Entity background = Instance(nextEntityId++, "constructer_background");
        background.setTransform(tileTransform(0, 0));
        background.addComponent(new RectangleRendererComponent(width, -height, MAP_BACKGROUND_COLOR));
    }

    private void generateMap() {
        resetBlockMap();

        for (int row = 0; row < mapHeight; row++) {
            for (int col = 0; col < mapWidth; col++) {
                createBlock(map[row].charAt(col), row, col);
            }
        }
    }

    private void resetBlockMap() {
        for (int row = 0; row < mapHeight; row++) {
            for (int col = 0; col < mapWidth; col++) {
                destroyBlock(row, col);
            }
        }
    }

    private void moveCursor(int rowDelta, int colDelta) {
        cursorRow = Math.max(0, Math.min(mapHeight - 1, cursorRow + rowDelta));
        cursorCol = Math.max(0, Math.min(mapWidth - 1, cursorCol + colDelta));
        updateCursorPosition();
    }

    private void cycleCurrentTile() {
        setTile(cursorRow, cursorCol, getNextTile(map[cursorRow].charAt(cursorCol)));
    }

    private char getNextTile(char currentTile) {
        for (int i = 0; i < TILE_ORDER.length; i++) {
            if (TILE_ORDER[i] == currentTile) {
                return TILE_ORDER[(i + 1) % TILE_ORDER.length];
            }
        }

        return TILE_ORDER[0];
    }

    private void setTile(int row, int col, char tile) {
        char[] rowChars = map[row].toCharArray();
        rowChars[col] = tile;
        map[row] = new String(rowChars);

        destroyBlock(row, col);
        createBlock(tile, row, col);
    }

    private void createBlock(char tile, int row, int col) {
        Block block = createBlockForTile(tile, tileTransform(row, col));
        if (block == null) return;

        blocks[row][col] = block;
        Entity blockEntity = InstanceFromScript(nextEntityId++, name + "_block_" + row + "_" + col, block);
        blockEntity.setTransform(tileTransform(row, col));
    }

    private void destroyBlock(int row, int col) {
        Block block = blocks[row][col];
        if (block == null) return;

        Destroy(block.Self());
        blocks[row][col] = null;
    }

    private Block createBlockForTile(char tile, Transform transform) {
        switch (tile) {
            case 'B':
                return new Block(BlockType.BRICK, transform);
            case 'S':
                return new Block(BlockType.STEEL, transform);
            case 'G':
                return new Block(BlockType.GRASS, transform);
            case 'I':
                return new Block(BlockType.IRON_PLANE, transform);
            case 'W':
                return new Block(BlockType.WATER, transform);
            case 'X':
                return new Block(BlockType.BIRD, transform);
            default:
                return null;
        }
    }

    private void createCursor() {
        cursorEntity = Instance(nextEntityId++, name + "_cursor");
        cursorEntity.setTransform(tileTransform(cursorRow, cursorCol));
        cursorEntity.getTransform().scale(2);

        SpriteRendererComponent spriteRenderer = new SpriteRendererComponent();
        cursorEntity.addComponent(spriteRenderer);
        spriteRenderer.setSprite(GameAssets.gameAtlas2.getSpriteWidthName("tankLogo"));
        spriteRenderer.setLayer(20);
        spriteRenderer.setPivot(new Vector2(0.0f, 0.0f));
    }

    private void updateCursorPosition() {
        if (cursorEntity != null) {
            cursorEntity.setTransform(tileTransform(cursorRow, cursorCol));
            cursorEntity.getTransform().scale(2);
        }
    }

    private Transform tileTransform(int row, int col) {
        double mapWidthPixel = mapWidth * GameCfg.MAP_TILE_PIXELS;
        double mapHeightPixel = mapHeight * GameCfg.MAP_TILE_PIXELS;
        double x = col * GameCfg.MAP_TILE_PIXELS - mapWidthPixel / 2.0;
        double y = mapHeightPixel / 2.0 - row * GameCfg.MAP_TILE_PIXELS;

        return new Transform(x / GameCfg.MAP_PIXELS_PER_UNIT, y / GameCfg.MAP_PIXELS_PER_UNIT);
    }

    private MapLayoutData geMapLayoutData() {
        MapLayoutData mapLayoutData = new MapLayoutData();
        
        mapLayoutData.name = name;
        mapLayoutData.mapLayout = copyMapLayout(map);
        mapLayoutData.mapWidth = mapWidth;
        mapLayoutData.mapHeight = mapHeight;

        return mapLayoutData;
    }

    public void saveMap() {
        Main.gameStorage.putMap(name, geMapLayoutData());
        Main.gameStorage.save();
    }

    public void loadMap() {
        if (Self() != null && blocks != null) {
            resetBlockMap();
        }

        if (loadMapData() && Self() != null) {
            generateMap();
            if (cursorEntity != null) {
                updateCursorPosition();
            }
        }
    }

    private boolean loadMapData() {
        Main.gameStorage.load();
        MapLayoutData mapLayoutData = Main.gameStorage.findMap(name);
        if (mapLayoutData == null) return false;

        applyMapLayout(mapLayoutData);
        return true;
    }

    private void createEmptyMap(int width, int height) {
        mapWidth = Math.max(1, width);
        mapHeight = Math.max(1, height);
        map = new String[mapHeight];

        for (int row = 0; row < mapHeight; row++) {
            map[row] = ".".repeat(mapWidth);
        }

        blocks = new Block[mapHeight][mapWidth];
    }

    private void applyMapLayout(MapLayoutData mapLayoutData) {
        if (mapLayoutData == null || mapLayoutData.mapLayout == null || mapLayoutData.mapLayout.length == 0) {
            return;
        }

        int layoutHeight = mapLayoutData.mapLayout.length;
        int layoutWidth = mapLayoutData.mapLayout[0].length();

        for (String row : mapLayoutData.mapLayout) {
            if (row == null || row.length() != layoutWidth) {
                throw new IllegalArgumentException("All map rows must have the same width.");
            }
        }

        map = copyMapLayout(mapLayoutData.mapLayout);
        mapWidth = layoutWidth;
        mapHeight = layoutHeight;
        blocks = new Block[mapHeight][mapWidth];
        cursorRow = Math.max(0, Math.min(mapHeight - 1, cursorRow));
        cursorCol = Math.max(0, Math.min(mapWidth - 1, cursorCol));
    }

    private String normalizeName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            return "Untitled";
        }

        return rawName.trim();
    }

    private String[] copyMapLayout(String[] source) {
        String[] copy = new String[source.length];
        System.arraycopy(source, 0, copy, 0, source.length);
        return copy;
    }

    public MapLayoutData playMap() {
        return geMapLayoutData();
    }
}
