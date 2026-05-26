package com.PortakalMini.Components.Canvas;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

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
    private List<CanvasObject> children;
    private CanvasActionListener actionListener;

    public CanvasObject(Transform transform, Vector2 pivot) {
        this(true, transform, pivot, null);
    }

    public CanvasObject(Transform transform, Vector2 pivot, CanvasActionListener actionListener) {
        this(true, transform, pivot, actionListener);
    }

    public CanvasObject(boolean active,Transform transform, Vector2 pivot, CanvasActionListener actionListener) {
        this.active = active;
        this.transform = transform;
        this.pivot = pivot;
        this.actionListener = actionListener;
        
        this.children = new ArrayList<>();
    }

    public List<RenderJob> getRenderJobs(Transform parentTransform) {
        List<RenderJob> jobs = new ArrayList<>();
        for (CanvasObject child : children) {
            if (child.isActive()) {
                jobs.addAll(child.getRenderJobs(parentTransform));
            }
        }
        return jobs;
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

        for (CanvasObject child : children) {
            child.setCanvasComponent(canvasComponent);
        }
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

    public CanvasActionListener getActionListener() {
        return actionListener;
    }

    public void setActionListener(CanvasActionListener actionListener) {
        this.actionListener = actionListener;
    }

    public void addChild(CanvasObject child) {
        if (child == null || children.contains(child)) {
            return;
        }

        children.add(child);
        child.setCanvasComponent(canvasComponent);
    }

    public void removeChild(CanvasObject child) {
        children.remove(child);
    }

    public List<CanvasObject> getChildren() {
        return Collections.unmodifiableList(children);
    }

    protected Vector2 getCanvasDimension() {
        if (canvasComponent == null) {
            return new Vector2(1000, 800);
        }

        return canvasComponent.getCanvasDimension();
    }
}
