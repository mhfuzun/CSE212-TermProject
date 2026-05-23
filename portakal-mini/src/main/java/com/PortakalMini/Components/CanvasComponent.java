package com.PortakalMini.Components;

import com.PortakalMini.Components.Canvas.CanvasObject;
import com.PortakalMini.Services.CanvasService;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class CanvasComponent extends Component {
    private List<CanvasObject> canvasObjects;
    private CanvasService canvasService;
    private int layer;

    public CanvasComponent(int layer) {
        super();
        this.layer = layer;
        this.canvasObjects = new ArrayList<>();
    }

    public void addCanvasObject(CanvasObject canvasObject) {
        if (canvasObject != null && !canvasObjects.contains(canvasObject)) {
            canvasObjects.add(canvasObject);
            canvasObject.setCanvasComponent(this);
        }
    }

    public void removeCanvasObject(CanvasObject canvasObject) {
        canvasObject.setCanvasComponent(null);
        canvasObjects.remove(canvasObject);
    }

    public List<CanvasObject> getCanvasObjects() {
        return Collections.unmodifiableList(canvasObjects);
    }

    public int getLayer() {
        return layer;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setCanvasService(CanvasService canvasService) {
        this.canvasService = canvasService;
    }

    public CanvasService getCanvasService() {
        return canvasService;
    }
}
