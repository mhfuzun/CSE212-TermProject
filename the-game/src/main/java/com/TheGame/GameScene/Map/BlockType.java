package com.TheGame.GameScene.Map;

import java.util.List;
import java.util.ArrayList;

public enum BlockType {
    BRICK           ("brick", 1, true, 1, true, 1),
    STEEL           ("steel", 1, true, 1, true, 1),
    GRASS           ("grass", 3, false, 1, false, 0),
    IRON_PLANE      ("ironPlane", 1, false, 1, false, 0),
    WATER           (new ArrayList<String>(List.of("water_0_1", "water_0_2")), 1, true, 1, false, 0),
    BIRD            (new ArrayList<String>(List.of("bird", "defatedBird")), 1, true, 2, true, 0),
    ;

    private final String spriteName;
    private final List<String> spriteNameList;
    private final int layer;
    private final boolean isSolid;
    private final int blockSize; // örnek: bird 2x2
    private final boolean breakable;
    private final int health;

    private BlockType(String spriteName, int layer, boolean isSolid, int blockSize, boolean breakable, int health) {
        this.spriteName = spriteName;
        this.spriteNameList = null;
        this.layer = layer;
        this.isSolid = isSolid;
        this.blockSize = blockSize;
        this.breakable = breakable;
        this.health = health;
    }

    private BlockType(List<String> spriteNameList, int layer, boolean isSolid, int blockSize, boolean breakable, int health) {
        if (spriteNameList.isEmpty()) throw new IllegalArgumentException("The sprite name list CAN NOT be empty!");

        this.spriteName = spriteNameList.get(0);
        this.spriteNameList = spriteNameList;
        this.layer = layer;
        this.isSolid = isSolid;
        this.blockSize = blockSize;
        this.breakable = breakable;
        this.health = health;
    }

    public int getBlockSize() {
        return blockSize;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public List<String> getSpriteNameList() {
        return spriteNameList;
    }

    public int getLayer() {
        return layer;
    }

    public boolean isSolid() {
        return isSolid;
    }

    public boolean isBreakable() {
        return breakable;
    }

    public int getHealth() {
        return health;
    }
}
