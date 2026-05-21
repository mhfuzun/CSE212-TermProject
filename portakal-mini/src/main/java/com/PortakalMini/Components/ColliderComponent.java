package com.PortakalMini.Components;

import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ColliderComponent<T extends Collisions> extends Component {
    private final List<Rectangle> rectangles;
    private final List<Rectangle2D.Double> preciseRectangles;
    private final List<T> scripts;
    private final boolean staticCollider;
    private final boolean justTrigger; // collision oluşturma, sadece trigger

    public ColliderComponent(boolean staticCollider, boolean justTrigger) {
        super();
        rectangles = new ArrayList<>();
        preciseRectangles = new ArrayList<>();
        scripts = new ArrayList<>();
        this.staticCollider = staticCollider;
        this.justTrigger = justTrigger;
    }

    public boolean isStatic() {
        return staticCollider;
    }

    public boolean isDynamic() {
        return !staticCollider;
    }

    public void addRectangle(Rectangle rectangle) {
        if (rectangle != null && !rectangles.contains(rectangle)) {
            rectangles.add(rectangle);
            addPreciseRectangle(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        }
    }

    public void addRectangle(double x, double y, double width, double height) {
        addPreciseRectangle(x, y, width, height);
    }

    public void removeRectangle(Rectangle rectangle) {
        rectangles.remove(rectangle);

        if (rectangle != null) {
            preciseRectangles.removeIf(
                preciseRectangle ->
                    preciseRectangle.x == rectangle.x
                    && preciseRectangle.y == rectangle.y
                    && preciseRectangle.width == rectangle.width
                    && preciseRectangle.height == rectangle.height
            );
        }
    }

    public List<Rectangle> getRectangles() {
        return Collections.unmodifiableList(rectangles);
    }

    public List<Rectangle2D.Double> getPreciseRectangles() {
        return Collections.unmodifiableList(preciseRectangles);
    }

    public void addScript(T script) {
        if (script != null && !scripts.contains(script)) {
            scripts.add(script);
        }
    }

    public void removeScript(T script) {
        scripts.remove(script);
    }

    public List<T> getScripts() {
        return Collections.unmodifiableList(scripts);
    }

    public boolean isJustTrigger() {
        return justTrigger;
    }

    public void triggerEnter(ColliderComponent<?> other) {
        for (T script : scripts) {
            script.onCollisionEnter(other);
        }
    }

    public void triggerExit(ColliderComponent<?> other) {
        for (T script : scripts) {
            script.onCollisionExit(other);
        }
    }

    public void triggerStay(ColliderComponent<?> other) {
        for (T script : scripts) {
            script.onCollisionStay(other);
        }
    }

    private void addPreciseRectangle(double x, double y, double width, double height) {
        if (width <= 0 || height <= 0) {
            return;
        }

        Rectangle2D.Double rectangle = new Rectangle2D.Double(x, y, width, height);

        for (Rectangle2D.Double existingRectangle : preciseRectangles) {
            if (existingRectangle.equals(rectangle)) {
                return;
            }
        }

        preciseRectangles.add(rectangle);
    }
}
