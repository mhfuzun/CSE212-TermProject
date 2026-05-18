package com.PortakalMini.Asset.Image;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class SpriteRenderer {
    public void draw(Graphics2D g, Sprite sprite, int x, int y, int scale) {
        SpriteAtlas atlas = sprite.getAtlas();

        BufferedImage image = atlas.getImage();
        Rectangle r = atlas.getRegion(sprite.getSpriteID());

        g.drawImage(
            image,
            x,
            y,
            x + r.width * scale,
            y + r.height * scale,
            r.x,
            r.y,
            r.x + r.width,
            r.y + r.height,
            null
        );
    }
}
