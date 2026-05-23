package com.PortakalMini.Components;

import java.awt.Color;

import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Services.Render.RenderRectangle;
import com.PortakalMini.Types.Transform;

public class RectangleRendererComponent extends RendererComponent {
    private double width;
    private double height;
    private boolean fill;
    private Color color;

    public RectangleRendererComponent(double width, double height, Color color) {
        this(width, height, true, color, 0);
    }

    public RectangleRendererComponent(double width, double height, boolean fill, Color color, int layer) {
        super(layer);
        this.width = width;
        this.height = height;
        this.fill = fill;
        this.color = color;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setSize(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public boolean isFill() {
        return fill;
    }

    public void setFill(boolean fill) {
        this.fill = fill;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public boolean canRender() {
        return color != null;
    }

    @Override
    public RenderJob getRenderJob(Transform transform) {
        return new RenderRectangle(
            0,
            transform.getPosition(),
            width,
            height,
            fill,
            getLayer(),
            color
        );
    }
}
