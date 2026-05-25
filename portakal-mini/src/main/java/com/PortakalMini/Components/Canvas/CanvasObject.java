package com.PortakalMini.Components.Canvas;

import java.util.Collections;
import java.util.List;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public abstract class CanvasObject {
    private CanvasComponent canvasComponent;
    private boolean active = true;
    private Transform transform;
    private Vector2 pivot;
    private int layer = 0;

    public CanvasObject(Transform transform, Vector2 pivot) {
        this(true, transform, pivot);
    }

    public CanvasObject(boolean active,Transform transform, Vector2 pivot) {
        this.active = active;
        this.transform = transform;
        this.pivot = pivot;
    }

    public abstract List<RenderJob> getRenderJobs();

    public List<CanvasObject> getChildren() {
        return Collections.emptyList();
    }

    public Vector2 getSize() {
        return new Vector2();
    }

    public void setSize(Vector2 size) {
    }

    public boolean containsPoint(Vector2 canvasPoint) {
        Vector2 size = getSize();
        if (size.x <= 0 || size.y <= 0) {
            return false;
        }

        Vector2 topLeft = getTopLeft();
        return canvasPoint.x >= topLeft.x
            && canvasPoint.x <= topLeft.x + size.x
            && canvasPoint.y >= topLeft.y
            && canvasPoint.y <= topLeft.y + size.y;
    }

    public Vector2 getTopLeft() {
        Vector2 size = getSize();
        return new Vector2(
            transform.position.x - size.x * pivot.x,
            transform.position.y - size.y * pivot.y
        );
    }

    public CanvasComponent getCanvasComponent() {
        return canvasComponent;
    }

    public void setCanvasComponent(CanvasComponent canvasComponent) {
        this.canvasComponent = canvasComponent;
    }

    public Transform getTransform() {
        return transform;
    }

    public void setTransform(Transform transform) {
        this.transform = transform;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Vector2 getPivot() {
        return pivot;
    }

    public void setPivot(Vector2 pivot) {
        this.pivot = pivot;
    }

    public int getLayer() {
        return layer;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public Vector2 getWindowSize() {
        return canvasComponent.getCanvasService().getWindowSize();
    }

    protected Vector2 getCanvasDimension() {
        if (canvasComponent == null) {
            return new Vector2(1000, 800);
        }

        return canvasComponent.getCanvasDimension();
    }
}
