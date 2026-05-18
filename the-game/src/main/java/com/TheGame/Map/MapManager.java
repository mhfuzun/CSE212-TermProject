package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Asset.Image.*;

import java.util.List;
import java.util.ArrayList;

public class MapManager extends PortakalScript {
    private static final double PIXELS_PER_UNIT = 64.0;
    private static final double TILE_PIXELS = 24.0;

    private static final String[] STAGE_ONE = {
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
        "SSBBBB......GGGGGGGGGG....",
        "SSSSSS....BBB..BBB........",
        "SSSSSS....BBSS.SBB........",
        "SSSSSS....BBB..BBB........",
        "SSSSSS...................."
    };

    private final SpriteAtlas battleCityAtlas;
    private final List<Block> blocks;
    private int nextEntityId;

    public MapManager(SpriteAtlas battleCityAtlas) {
        super();
        this.battleCityAtlas = battleCityAtlas;
        blocks = new ArrayList<>();
        nextEntityId = 100;
    }

    public void createMap() {
        for (int row = 0; row < STAGE_ONE.length; row++) {
            String line = STAGE_ONE[row];
            for (int col = 0; col < line.length(); col++) {
                createBlock(line.charAt(col), row, col);
            }
        }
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
                return new Block(BlockType.BRICK, battleCityAtlas.getSpriteWidthName("brick"), transform);
            case 'S':
                return new Block(BlockType.STEEL, battleCityAtlas.getSpriteWidthName("steel"), transform);
            case 'G':
                return new Block(BlockType.GRASS, battleCityAtlas.getSpriteWidthName("grass"), transform);
            case 'I':
                return new Block(BlockType.IRON_PLANE, battleCityAtlas.getSpriteWidthName("ironPlane"), transform);
            case 'W':
                return new WaterBlock(
                    List.of(
                        battleCityAtlas.getSpriteWidthName("water_0_1"),
                        battleCityAtlas.getSpriteWidthName("water_0_2")
                    ),
                    transform
                );
            default:
                return null;
        }
    }

    private Transform tileTransform(int row, int col) {
        double mapWidth = STAGE_ONE[0].length() * TILE_PIXELS;
        double mapHeight = STAGE_ONE.length * TILE_PIXELS;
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
    }
}
