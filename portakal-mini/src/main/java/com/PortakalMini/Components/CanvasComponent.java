package com.PortakalMini.Components;

import com.PortakalMini.Components.Canvas.CanvasObject;
import com.PortakalMini.Components.Canvas.MouseEventListener;
import com.PortakalMini.Services.CanvasService;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.InputController;

import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class CanvasComponent extends Component {
    private List<CanvasObject> canvasObjects;
    private CanvasService canvasService;
    
    private Vector2 canvasDimension;
    private int layer;

    private static final java.awt.Canvas MOUSE_EVENT_SOURCE = new java.awt.Canvas();

    public CanvasComponent(int layer) {
        this(layer, new Vector2(1000, 800));
    }

    public CanvasComponent(int layer, Vector2 canvasDimension) {
        super();
        this.layer = layer;
        this.canvasDimension = canvasDimension == null ? new Vector2(1000, 800) : new Vector2(canvasDimension);
        this.canvasObjects = new ArrayList<>();
    }

    @Override
    public void update(double deltaTime) {
        if (!isEnable()) return;

        for (CanvasObject canvasObject : canvasObjects) {
            checkMouseEvent(canvasObject);
        }
    }

    public void checkMouseEvent(CanvasObject canvasObject) {
        if (canvasObject == null || !canvasObject.isActive())
            return;

        for (CanvasObject child : canvasObject.getChildren()) {
            checkMouseEvent(child);
        }

        if (!(canvasObject instanceof MouseEventListener mouseListener) || canvasService == null)
            return;

        InputController inputController = canvasService.getScene().getPortakal().getInput();
        Vector2 mousePosition = getCanvasMousePosition(inputController);

        if (!canvasObject.containsPoint(mousePosition)) {
            return;
        }

        mouseListener.mouseHoverEvent(buildMouseEvent(inputController, MouseEvent.MOUSE_MOVED));

        if (inputController.isMouseButtonPressed(MouseEvent.BUTTON1)) {
            mouseListener.buttonPressEvent(buildMouseEvent(inputController, MouseEvent.MOUSE_PRESSED));
        }

        if (inputController.isMouseButtonDown(MouseEvent.BUTTON1)) {
            mouseListener.buttonDownEvent(buildMouseEvent(inputController, MouseEvent.MOUSE_DRAGGED));
        }

        if (inputController.isMouseButtonReleased(MouseEvent.BUTTON1)) {
            mouseListener.buttonReleaseEvent(buildMouseEvent(inputController, MouseEvent.MOUSE_RELEASED));
        }
    }

    private Vector2 getCanvasMousePosition(InputController inputController) {
        Vector2 windowSize = canvasService.getScene().getPortakal().getWindowSize();
        double scale = Math.min(
            windowSize.x / canvasDimension.x,
            windowSize.y / canvasDimension.y
        );

        if (scale <= 0) {
            scale = 1;
        }

        double offsetX = (windowSize.x - canvasDimension.x * scale) / 2.0;
        double offsetY = (windowSize.y - canvasDimension.y * scale) / 2.0;
        double canvasX = (inputController.getMouseX() - offsetX) / scale;
        double canvasY = (inputController.getMouseY() - offsetY) / scale;

        return new Vector2(canvasX / canvasDimension.x, canvasY / canvasDimension.y);
    }

    private MouseEvent buildMouseEvent(InputController inputController, int eventId) {
        Vector2 windowSize = canvasService.getScene().getPortakal().getWindowSize();
        double scale = Math.min(
            windowSize.x / canvasDimension.x,
            windowSize.y / canvasDimension.y
        );

        if (scale <= 0) {
            scale = 1;
        }

        double offsetX = (windowSize.x - canvasDimension.x * scale) / 2.0;
        double offsetY = (windowSize.y - canvasDimension.y * scale) / 2.0;

        int canvasX = (int)Math.round((inputController.getMouseX() - offsetX) / scale);
        int canvasY = (int)Math.round((inputController.getMouseY() - offsetY) / scale);

        return new MouseEvent(
            MOUSE_EVENT_SOURCE,
            eventId,
            System.currentTimeMillis(),
            0,
            canvasX,
            canvasY,
            1,
            false,
            MouseEvent.BUTTON1
        );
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

    public Vector2 getCanvasDimension() {
        return canvasDimension;
    }

    public void setCanvasDimension(Vector2 canvasDimension) {
        this.canvasDimension = canvasDimension;
    }

    public void setCanvasService(CanvasService canvasService) {
        this.canvasService = canvasService;
    }

    public CanvasService getCanvasService() {
        return canvasService;
    }
}
