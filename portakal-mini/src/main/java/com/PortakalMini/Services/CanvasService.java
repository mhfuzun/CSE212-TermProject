package com.PortakalMini.Services;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasObject;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Services.Render.RenderExecuter;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasService extends Service<CanvasComponent> {
    private double pixelsPerUnit = 64.0f;

    public CanvasService(Scene scene) {
        super(scene);
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        beginIteration();

        for (CanvasComponent canvas : getComponents()) {
            canvas.update(deltaTime);
        }

        finishIteration();
    }

    public void getRenderList(RenderExecuter renderExecuter) {
        applyPendingChanges();
        beginIteration();

        for (CanvasComponent canvas : getComponents()) {
            if (isPendingRemove(canvas) || !canvas.isEnable() || canvas.getOwner() == null || !canvas.getOwner().isActive()) {
                continue;
            }

            for (CanvasObject canvasObject : canvas.getCanvasObjects()) {
                if (canvasObject.isActive()) {
                    renderExecuter.addJobs(canvasObject.getRenderJobs(new Transform()));
                }
            }
        }

        finishIteration();
    }

    public double getPixelsPerUnit() {
        return pixelsPerUnit;
    }

    public void setPixelsPerUnit(double pixelsPerUnit) {
        this.pixelsPerUnit = pixelsPerUnit;
    }

    protected void onComponentAdded(CanvasComponent component) {
        component.setCanvasService(this);
    }

    protected void onComponentRemoved(CanvasComponent component) {
        component.setCanvasService(null);
    }

    public Vector2 getWindowSize() {
        return getScene().getWindowSize();
    }
}
