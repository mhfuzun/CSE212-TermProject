package com.PortakalMini.Asset.Image;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public final class SpriteAtlas {
    public static class SpriteRegion {
        private final Rectangle r;
        private final String name;

        public SpriteRegion(Rectangle r, String name) {
            this.r = r;
            this.name = name;
        }

        public Rectangle getRegion() {
            return r;
        }

        public String getName() {
            return name;
        }
    }

    private final int id;
    private final BufferedImage image;
    private final List<SpriteRegion> sprites;

    public SpriteAtlas(int id, BufferedImage image) {
        this.id = id;
        this.image = image;
        this.sprites = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public BufferedImage getImage() {
        return image;
    }

    public int addSprite(Rectangle region, String name) {
        if (region == null) {
            throw new IllegalArgumentException("Region cannot be null");
        }

        sprites.add(new SpriteRegion(new Rectangle(region), name));
        return sprites.size() - 1;
    }

    public Rectangle getRegion(int spriteID) {
        if (spriteID < 0 || spriteID >= sprites.size()) {
            throw new IllegalArgumentException("Invalid sprite ID: " + spriteID);
        }

        Rectangle region = sprites.get(spriteID).getRegion();

        if (region == null) {
            throw new IllegalArgumentException("Sprite not found: " + spriteID);
        }

        return region;
    }

    public Sprite getSpriteWidthName(String name) {
        for (int i = 0; i < sprites.size(); i++) {
            if (sprites.get(i).getName().equals(name)) {
                return new Sprite(this, i, sprites.get(i).r.getWidth(), sprites.get(i).r.getHeight());
            }
        }

        throw new IllegalArgumentException("Sprite not found: " + name);
    }

    public List<Sprite> getSpritePackageWidthNames(List<String> names) {
        List<Sprite> sprites = new ArrayList<>();

        for (String name : names) {
            sprites.add(getSpriteWidthName(name));
        }

        return sprites;
    }

    public List<Sprite> getSpritePackageWidthGridName(String gridName, int row, int col) {
        List<Sprite> sprites = new ArrayList<>();

        for (int i=0; i<row; i++) {
            for (int j=0; j<col; j++) {
                sprites.add(getSpriteWidthName(gridName + "_" + i + "_" + j));
            }
        }

        return sprites;
    }

    public Sprite getSprite(int spriteID) {
        return new Sprite(
            this,
            spriteID,
            sprites.get(spriteID).r.getWidth(),
            sprites.get(spriteID).r.getHeight()
        );
    }
    
    public void printAllSprites() {
        for (SpriteRegion region : sprites) {
            System.out.println("- " + region.getName());
        }
    }
}
