package com.PortakalMini.Components.Canvas;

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

    public abstract RenderJob getRenderJob();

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
}
