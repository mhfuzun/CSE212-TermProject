package com.PortakalMini.Components.Canvas;

import java.util.List;
import java.util.ArrayList;

import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasGrid extends CanvasObject {
    private List<CanvasObject> children;
    private CanvasGridLayout layout;
    private Vector2 size;

    public CanvasGrid(Transform transform, Vector2 pivot, CanvasGridLayout layout) {
        this(transform, pivot, new Vector2(1, 1), layout);
    }

    public CanvasGrid(Transform transform, Vector2 pivot, Vector2 size, CanvasGridLayout layout) {
        super(transform, pivot);
        this.layout = layout;
        this.size = size == null ? new Vector2(1, 1) : new Vector2(size);

        this.children = new ArrayList<>();
    }

    public void addChild(CanvasObject child) {
        if (child == null || children.contains(child)) {
            return;
        }

        children.add(child);
        child.setCanvasComponent(getCanvasComponent());
        applyLayout();
    }

    public void removeChild(CanvasObject child) {
        children.remove(child);
    }

    public List<CanvasObject> getChildren() {
        return children;
    }

    public CanvasGridLayout getLayout() {
        return layout;
    }

    public void setLayout(CanvasGridLayout layout) {
        this.layout = layout;
        applyLayout();
    }

    @Override
    public Vector2 getSize() {
        return size;
    }

    @Override
    public void setSize(Vector2 size) {
        this.size = size == null ? new Vector2() : new Vector2(size);
        applyLayout();
    }

    @Override
    public void setCanvasComponent(com.PortakalMini.Components.CanvasComponent canvasComponent) {
        super.setCanvasComponent(canvasComponent);

        for (CanvasObject child : children) {
            child.setCanvasComponent(canvasComponent);
        }
    }

    public void applyLayout() {
        if (layout == null || children.isEmpty()) {
            return;
        }

        int rows = Math.max(1, layout.getRows());
        int cols = Math.max(1, layout.getCols());
        double padding = Math.max(0, layout.getPadding());
        double cellWidth = Math.max(0, (size.x - padding * (cols - 1)) / cols);
        double cellHeight = Math.max(0, (size.y - padding * (rows - 1)) / rows);
        Vector2 topLeft = getTopLeft();

        for (int i = 0; i < children.size(); i++) {
            CanvasObject child = children.get(i);
            int row = i / cols;
            int col = i % cols;

            if (row >= rows) {
                child.setActive(false);
                continue;
            }

            child.setActive(true);
            child.setSize(new Vector2(cellWidth, cellHeight));
            Vector2 childSize = child.getSize();
            Vector2 childPivot = child.getPivot();
            child.getTransform().setPosition(new Vector2(
                topLeft.x + col * (cellWidth + padding) + childSize.x * childPivot.x,
                topLeft.y + row * (cellHeight + padding) + childSize.y * childPivot.y
            ));
        }
    }

    @Override
    public List<RenderJob> getRenderJobs(Transform transform) {
        List<RenderJob> jobs = new ArrayList<>();
        applyLayout();

        for (CanvasObject child : children) {
            if (child.isActive()) {
                jobs.addAll(child.getRenderJobs(new Transform()));
            }
        }
        return jobs;
    }
}
