package com.PortakalMini.Components.Canvas;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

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

    @Override
    public Vector2 getSize() {
        return size;
    }

    @Override
    public void setSize(Vector2 size) {
        this.size = size == null ? new Vector2() : new Vector2(size);
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setFill(boolean fill) {
        this.fill = fill;
    }

    @Override
    public List<RenderJob> getRenderJobs(Transform parentTransform) {
        Transform transform = Transform.combine(parentTransform, getTransform());
        List<RenderJob> jobs = new ArrayList<>();

        jobs.addAll(
            super.getRenderJobs(transform)
        );

        Vector2 windowSize = getWindowSize();
        Vector2 drawPosition = transform.position.multiply(windowSize);
        Vector2 drawSize = size.multiply(windowSize);
        Vector2 pivot = getPivot();

        int x = (int)Math.round(drawPosition.x - drawSize.x * pivot.x);
        int y = (int)Math.round(drawPosition.y - drawSize.y * pivot.y);
        int width = (int)Math.round(drawSize.x);
        int height = (int)Math.round(drawSize.y);

        jobs.add(new RenderJob(0, getLayer(), color) {
            @Override
            public void render(GraphicsController graphics, Camera2D camera2D) {
                if (fill) {
                    graphics.fillRect(x, y, width, height);
                } else {
                    graphics.drawRect(x, y, width, height);
                }
            }
        });

        return jobs;
    }
}
