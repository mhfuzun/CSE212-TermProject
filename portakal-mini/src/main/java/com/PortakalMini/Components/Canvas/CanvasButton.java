package com.PortakalMini.Components.Canvas;

import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;

import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasButton extends CanvasObject implements MouseEventListener {
    private static final double DEFAULT_WIDTH = 0.18;
    private static final double DEFAULT_HEIGHT = 0.05;

    private CanvasImage image;
    private CanvasText text;
    private CanvasButtonMouseEvents mouseListener;
    private Vector2 size;
    private String actionCommand;

    public CanvasButton(
        Transform transform, 
        Vector2 pivot,
        CanvasImage image,
        CanvasText text,
        CanvasButtonMouseEvents mouseListener
    ) {
        super(transform, pivot);
        this.image = image;
        this.text = text;
        this.mouseListener = mouseListener;
        this.size = new Vector2(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        this.actionCommand = "";
        syncChildren();
    }

    public CanvasButton(
        Transform transform,
        Vector2 pivot,
        Vector2 size,
        CanvasImage image,
        CanvasText text,
        CanvasButtonMouseEvents mouseListener
    ) {
        this(transform, pivot, image, text, mouseListener);
        setSize(size);
    }

    public CanvasImage getImage() {
        return image;
    }

    public void setImage(CanvasImage image) {
        this.image = image;
        syncChildren();
    }

    public CanvasText getText() {
        return text;
    }

    public void setText(String text) {
        this.text.setText(text);
        syncChildren();
    }

    public void setText(CanvasText text) {
        this.text = text;
        syncChildren();
    }

    public CanvasButtonMouseEvents getMouseListener() {
        return mouseListener;
    }

    public void setMouseListener(CanvasButtonMouseEvents mouseListener) {
        this.mouseListener = mouseListener;
    }

    public String getActionCommand() {
        return actionCommand;
    }

    public void setActionCommand(String actionCommand) {
        this.actionCommand = actionCommand == null ? "" : actionCommand;
    }

    @Override
    public Vector2 getSize() {
        return size;
    }

    @Override
    public void setSize(Vector2 size) {
        if (size == null) {
            this.size = new Vector2(DEFAULT_WIDTH, DEFAULT_HEIGHT);
            return;
        }

        this.size = new Vector2(Math.max(0, size.x), Math.max(0, size.y));
    }

    @Override
    public void setCanvasComponent(com.PortakalMini.Components.CanvasComponent canvasComponent) {
        super.setCanvasComponent(canvasComponent);
        syncChildren();
    }

    @Override
    public void setLayer(int layer) {
        super.setLayer(layer);

        if (image != null) {
            image.setLayer(layer);
        }

        if (text != null) {
            text.setLayer(layer + 1);
        }
    }

    @Override
    public List<RenderJob> getRenderJobs(Transform parentTransform) {
        Transform transform = Transform.combine(parentTransform, getTransform());
        List<RenderJob> jobs = new ArrayList<>();
        jobs.addAll(super.getRenderJobs(transform));
        layoutContent();

        if (image != null) {
            jobs.addAll(image.getRenderJobs(transform));
        }

        if (text != null) {
            jobs.addAll(text.getRenderJobs(transform));
        }

        return jobs;
    }

    @Override
    public void mouseHoverEvent(MouseEvent e) {
        if (mouseListener != null) {
            mouseListener.mouseHoverEvent(this, e);
        }
    }

    @Override
    public void buttonPressEvent(MouseEvent e) {
        if (mouseListener != null) {
            mouseListener.buttonPressEvent(this, e);
        }
    }

    @Override
    public void buttonDownEvent(MouseEvent e) {
        if (mouseListener != null) {
            mouseListener.buttonDownEvent(this, e);
        }
    }

    @Override
    public void buttonReleaseEvent(MouseEvent e) {
        if (mouseListener != null) {
            mouseListener.buttonReleaseEvent(this, e);
        }
    }

    private void syncChildren() {
        if (image != null) {
            image.setCanvasComponent(getCanvasComponent());
        }

        if (text != null) {
            text.setCanvasComponent(getCanvasComponent());
        }
    }

    private void layoutContent() {
        Vector2 topLeft = getTopLeft();
        Vector2 canvasDimension = getCanvasDimension();
        Vector2 buttonPosition = getTransform().getPosition();

        if (image != null) {
            image.setPivot(new Vector2(0.5f, 0.5f));
            Vector2 imagePosition = new Vector2(
                topLeft.x + size.x / 2.0,
                topLeft.y + size.y / 2.0
            );
            image.getTransform().setPosition(imagePosition.sub(buttonPosition));
        }

        if (text != null) {
            int fontSize = text.getFont() == null ? 16 : text.getFont().getSize();
            double textWidth = estimateTextWidth(text.getText(), fontSize) / canvasDimension.x;
            double baselineOffset = fontSize * 0.35 / canvasDimension.y;

            Vector2 textPosition = new Vector2(
                topLeft.x + (size.x - textWidth) / 2.0,
                topLeft.y + size.y / 2.0 + baselineOffset
            );
            text.getTransform().setPosition(textPosition.sub(buttonPosition));
        }
    }

    private double estimateTextWidth(String text, int fontSize) {
        if (text == null) {
            return 0;
        }

        return text.length() * fontSize * 0.58;
    }
}
