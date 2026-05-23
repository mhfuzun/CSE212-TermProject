package com.PortakalMini.Services.Render;

import java.awt.Color;

import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;

public class RenderRectangle extends RenderJob {
    private final Vector2 position;
    private final double width;
    private final double height;
    private final boolean fill;

    public RenderRectangle(int id, Vector2 position, double width, double height, boolean fill, int layer, Color color) {
        super(id, layer, color);
        this.position = new Vector2(position);
        this.width = width;
        this.height = height;
        this.fill = fill;
    }

    public RenderRectangle(int id, Vector2 position, double width, double height, boolean fill, Color color) {
        this(id, position, width, height, fill, 0, color);
    }

    @Override
    public void render(GraphicsController graphics, Camera2D camera2D) {
        Vector2 screenA = camera2D.worldToScreen(position);
        Vector2 screenB = camera2D.worldToScreen(position.add(new Vector2(width, height)));

        int sx = (int) Math.round(Math.min(screenA.x, screenB.x));
        int sy = (int) Math.round(Math.min(screenA.y, screenB.y));

        int sw = (int) Math.round(Math.abs(screenB.x - screenA.x));
        int sh = (int) Math.round(Math.abs(screenB.y - screenA.y));

        if (fill) {
            graphics.fillRect(sx, sy, sw, sh);
        } else {
            graphics.drawRect(sx, sy, sw, sh);
        }
    }
}
