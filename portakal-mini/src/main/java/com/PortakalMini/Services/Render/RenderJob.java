package com.PortakalMini.Services.Render;

import java.awt.Color;

import com.PortakalMini.Window.GraphicsController;

public abstract class RenderJob {
    private final int id;
    private final int layer;
    private final Color color;

    public RenderJob(int id, int layer, Color color) {
        this.id = id;
        this.layer = layer;
        this.color = color;
    }

    public int getId() {
        return id;
    }

    public int getLayer() {
        return layer;
    }

    public Color getColor() {
        return color;
    }

    public abstract void render(GraphicsController graphics, Camera2D camera2D);
}
