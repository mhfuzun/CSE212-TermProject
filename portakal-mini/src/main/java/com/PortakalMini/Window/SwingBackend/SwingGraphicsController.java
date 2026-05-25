package com.PortakalMini.Window.SwingBackend;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Window.GraphicsController;

import java.awt.geom.Rectangle2D;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public final class SwingGraphicsController extends GraphicsController {

    private Graphics2D graphics;
    private Graphics2D rootGraphics;
    private Graphics2D virtualGraphics;

    private int width;
    private int height;
    private int rootWidth;
    private int rootHeight;

    private Color clearColor = Color.WHITE;
    private Color drawColor = Color.BLACK;

    private Font font = new Font("Arial", Font.PLAIN, 16);

    public void setGraphics(Graphics2D graphics, int width, int height) {
        this.rootGraphics = graphics;
        this.graphics = graphics;
        this.width = width;
        this.height = height;
        this.rootWidth = width;
        this.rootHeight = height;
        this.virtualGraphics = null;

        configureGraphics();
    }

    private void configureGraphics() {
        if (graphics == null) {
            return;
        }

        graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        );

        graphics.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_OFF
        );

        graphics.setColor(drawColor);
        graphics.setFont(font);
    }

    private Graphics2D requireGraphics() {
        if (graphics == null) {
            throw new IllegalStateException(
                    "Graphics2D is not set. setGraphics() must be called inside paintComponent()."
            );
        }

        return graphics;
    }

    @Override
    public void clear() {
        Graphics2D g = requireGraphics();

        Color oldColor = g.getColor();

        g.setColor(clearColor);
        g.fillRect(0, 0, width, height);

        g.setColor(oldColor);
    }

    @Override
    public void setClearColor(int r, int g, int b) {
        this.clearColor = new Color(r, g, b);
    }

    @Override
    public void setColor(Color drawColor) {
        this.drawColor = drawColor;

        if (graphics != null) {
            graphics.setColor(drawColor);
        }
    }

    @Override
    public void setColor(int r, int g, int b) {
        this.drawColor = new Color(r, g, b);

        if (graphics != null) {
            graphics.setColor(drawColor);
        }
    }

    @Override
    public void setFont(Font font) {
        if (font == null) {
            throw new IllegalArgumentException("Font cannot be null");
        }

        this.font = font;

        if (graphics != null) {
            graphics.setFont(font);
        }
    }

    @Override
    public void beginVirtualSpace(int virtualWidth, int virtualHeight) {
        if (virtualWidth <= 0 || virtualHeight <= 0) {
            throw new IllegalArgumentException("Virtual size must be greater than zero.");
        }

        if (virtualGraphics != null) {
            throw new IllegalStateException("Virtual space is already active.");
        }

        Graphics2D g = requireGraphics();

        double scale = Math.min(
            rootWidth / (double) virtualWidth,
            rootHeight / (double) virtualHeight
        );

        int scaledWidth = Math.max(1, (int)Math.floor(virtualWidth * scale));
        int scaledHeight = Math.max(1, (int)Math.floor(virtualHeight * scale));
        int offsetX = (rootWidth - scaledWidth) / 2;
        int offsetY = (rootHeight - scaledHeight) / 2;

        virtualGraphics = (Graphics2D) g.create();
        virtualGraphics.translate(offsetX, offsetY);
        virtualGraphics.scale(scale, scale);
        virtualGraphics.setClip(0, 0, virtualWidth, virtualHeight);

        graphics = virtualGraphics;
        width = virtualWidth;
        height = virtualHeight;

        configureGraphics();
    }

    @Override
    public void endVirtualSpace() {
        if (virtualGraphics == null) {
            return;
        }

        virtualGraphics.dispose();
        virtualGraphics = null;

        graphics = rootGraphics;
        width = rootWidth;
        height = rootHeight;

        configureGraphics();
    }

    @Override
    public void drawSprite(Sprite sprite, int x, int y, int scale) {
        drawSprite(sprite, x, y, (double)scale, 0);
    }

    @Override
    public void drawSprite(Sprite sprite, int x, int y, int scale, double rotation) {
        drawSprite(sprite, x, y, (double)scale, rotation);
    }

    @Override
    public void drawSprite(Sprite sprite, int x, int y, double scale) {
        drawSprite(sprite, x, y, scale, 0);
    }

    @Override
    public void drawSprite(Sprite sprite, int x, int y, double scale, double rotation) {
        if (sprite == null) {
            return;
        }

        if (scale <= 0) {
            throw new IllegalArgumentException("Scale must be greater than zero.");
        }

        Graphics2D g = requireGraphics();

        SpriteAtlas atlas = sprite.getAtlas();
        BufferedImage image = atlas.getImage();
        Rectangle region = atlas.getRegion(sprite.getSpriteID());

        int sx1 = region.x;
        int sy1 = region.y;
        int sx2 = region.x + region.width;
        int sy2 = region.y + region.height;

        int drawWidth = Math.max(1, (int)Math.round(region.width * scale));
        int drawHeight = Math.max(1, (int)Math.round(region.height * scale));

        Graphics2D rotatedGraphics = (Graphics2D) g.create();
        rotatedGraphics.translate(x + drawWidth / 2.0, y + drawHeight / 2.0);
        rotatedGraphics.rotate(Math.toRadians(rotation));

        int dx1 = -drawWidth / 2;
        int dy1 = -drawHeight / 2;
        int dx2 = dx1 + drawWidth;
        int dy2 = dy1 + drawHeight;

        rotatedGraphics.drawImage(
                image,
                dx1,
                dy1,
                dx2,
                dy2,
                sx1,
                sy1,
                sx2,
                sy2,
                null
        );

        rotatedGraphics.dispose();
    }

    @Override
    public void drawRect(Rectangle2D rectangle) {
        drawRect((int) rectangle.getX(), (int) rectangle.getY(), (int) rectangle.getWidth(), (int) rectangle.getHeight());
    }

    @Override
    public void drawRect(int x, int y, int width, int height) {
        Graphics2D g = requireGraphics();
        g.setColor(drawColor);
        g.drawRect(x, y, width, height);
    }

    @Override
    public void fillRect(int x, int y, int width, int height) {
        Graphics2D g = requireGraphics();
        g.setColor(drawColor);
        g.fillRect(x, y, width, height);
    }

    @Override
    public void drawText(String text, int x, int y) {
        if (text == null) {
            return;
        }

        Graphics2D g = requireGraphics();
        g.setColor(drawColor);
        g.setFont(font);
        g.drawString(text, x, y);
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void dispose() {
        if (virtualGraphics != null) {
            virtualGraphics.dispose();
            virtualGraphics = null;
        }

        graphics = null;
        rootGraphics = null;
    }
}
