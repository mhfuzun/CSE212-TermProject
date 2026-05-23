package com.PortakalMini.Asset.Image;

public final class Sprite {
    private static final Sprite EMPTY = new Sprite(false, null, 0, 0, 0);

    private final boolean visible;
    private final SpriteAtlas atlas;
    private final int spriteID;
    private final double width;
    private final double height;

    public static Sprite empty() {
        return EMPTY;
    }

    private Sprite() {
        this(false, null, 0, 0, 0);
    }

    public Sprite(Sprite sprite) {
        this(sprite.visible, sprite.atlas, sprite.spriteID, sprite.width, sprite.height);
    }

    public Sprite(SpriteAtlas atlas, int spriteID, double width, double height) {
        this(true, atlas, spriteID, width, height);
    }

    public Sprite(boolean visible, SpriteAtlas atlas, int spriteID, double width, double height) {
        // if (atlas == null) throw NullPointerException("Atlas can not be NULL!");
        // if (spriteID > 0) throw IllegalArgumentException("spriteID can not be negative!");

        this.visible = visible;
        this.atlas = atlas;
        this.spriteID = spriteID;
        this.width = width;
        this.height = height;
    }

    public boolean isVisible() {
        return visible;
    }

    public SpriteAtlas getAtlas() {
        return atlas;
    }

    public int getSpriteID() {
        return spriteID;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
