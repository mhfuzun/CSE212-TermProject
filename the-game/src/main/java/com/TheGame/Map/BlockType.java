package com.TheGame.Map;

import java.util.List;
import java.util.ArrayList;

public enum BlockType {
    BRICK           ("brick", 1, true),
    STEEL           ("steel", 1, true),
    GRASS           ("grass", 3, false),
    IRON_PLANE      ("ironPlane", 1, false),
    WATER           (new ArrayList<String>(List.of("water_0_1", "water_0_2")), 1, true),
    BIRD            (new ArrayList<String>(List.of("bird", "defatedBird")), 1, true),
    ;

    private final String spriteName;
    private final List<String> spriteNameList;
    private final int layer;
    private final boolean isSolid;

    private BlockType(String spriteName, int layer, boolean isSolid) {
        this.spriteName = spriteName;
        this.spriteNameList = null;
        this.layer = layer;
        this.isSolid = isSolid;
    }

    private BlockType(List<String> spriteNameList, int layer, boolean isSolid) {
        this.spriteName = null;
        this.spriteNameList = spriteNameList;
        this.layer = layer;
        this.isSolid = isSolid;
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
}
