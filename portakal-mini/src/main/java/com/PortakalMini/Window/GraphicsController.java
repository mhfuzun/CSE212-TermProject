package com.PortakalMini.Window;

import java.awt.Color;
import java.awt.Font;

import java.awt.geom.Rectangle2D;
import com.PortakalMini.Asset.Image.Sprite;

public abstract class GraphicsController {

    public abstract void clear();

    public abstract void setClearColor(int r, int g, int b);
    public abstract void setColor(Color drawColor);
    public abstract void setColor(int r, int g, int b);
    public abstract void setFont(Font font);
    public abstract void beginVirtualSpace(int virtualWidth, int virtualHeight);
    public abstract void endVirtualSpace();
    public abstract void drawSprite(Sprite sprite, int x, int y, int scale);
    public abstract void drawSprite(Sprite sprite, int x, int y, int scale, double rotation);
    public void drawSprite(Sprite sprite, int x, int y, double scale) {
        drawSprite(sprite, x, y, scale, 0);
    }
    public void drawSprite(Sprite sprite, int x, int y, double scale, double rotation) {
        drawSprite(sprite, x, y, (int)Math.round(scale), rotation);
    }
    public abstract void drawRect(Rectangle2D rectangle);
    public abstract void drawRect(int x, int y, int width, int height);
    public abstract void fillRect(int x, int y, int width, int height);
    public abstract void drawText(String text, int x, int y);

    public abstract int getWidth();
    public abstract int getHeight();

    public abstract void dispose();
}
