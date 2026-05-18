package com.PortakalMini.Window;

import java.awt.Color;

import com.PortakalMini.Asset.Image.Sprite;

public abstract class GraphicsController {

    public abstract void clear();

    public abstract void setClearColor(int r, int g, int b);
    public abstract void setColor(Color drawColor);
    public abstract void setColor(int r, int g, int b);
    public abstract void drawSprite(Sprite sprite, int x, int y, int scale);
    public abstract void drawSprite(Sprite sprite, int x, int y, int scale, double rotation);
    public abstract void drawRect(int x, int y, int width, int height);
    public abstract void fillRect(int x, int y, int width, int height);
    public abstract void drawText(String text, int x, int y);

    public abstract int getWidth();
    public abstract int getHeight();

    public abstract void dispose();
}
