package com.TheGame.Canvas;

import java.awt.Color;

import com.PortakalMini.Components.Canvas.CanvasObject;
import com.PortakalMini.Services.Render.Camera2D;
import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;

public class CanvasPanelBox extends CanvasObject {
    private Vector2 size;
    private boolean fill;
    private Color color;

    public CanvasPanelBox(Transform transform, Vector2 pivot, Vector2 size, boolean fill, Color color) {
        super(transform, pivot);
        this.size = size;
        this.fill = fill;
        this.color = color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setFill(boolean fill) {
        this.fill = fill;
    }

    @Override
    public RenderJob getRenderJob() {
        Vector2 windowSize = getWindowSize();
        Vector2 drawPosition = getTransform().position.multiply(windowSize);
        Vector2 drawSize = size.multiply(windowSize);
        Vector2 pivot = getPivot();

        int x = (int)Math.round(drawPosition.x - drawSize.x * pivot.x);
        int y = (int)Math.round(drawPosition.y - drawSize.y * pivot.y);
        int width = (int)Math.round(drawSize.x);
        int height = (int)Math.round(drawSize.y);

        return new RenderJob(0, getLayer(), color) {
            @Override
            public void render(GraphicsController graphics, Camera2D camera2D) {
                if (fill) {
                    graphics.fillRect(x, y, width, height);
                } else {
                    graphics.drawRect(x, y, width, height);
                }
            }
        };
    }
}
