package com.PortakalMini.Components;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ColliderComponent<T extends Collisions> extends Component {
    private final List<Rectangle> rectangles;
    private final List<T> scripts;
    private boolean staticCollider;

    public ColliderComponent() {
        super();
        rectangles = new ArrayList<>();
        scripts = new ArrayList<>();
        staticCollider = false;
    }

    public boolean isStatic() {
        return staticCollider;
    }

    public boolean isDynamic() {
        return !staticCollider;
    }

    public void setStatic(boolean staticCollider) {
        this.staticCollider = staticCollider;
    }

    public void addRectangle(Rectangle rectangle) {
        if (rectangle != null && !rectangles.contains(rectangle)) {
            rectangles.add(rectangle);
        }
    }

    public void removeRectangle(Rectangle rectangle) {
        rectangles.remove(rectangle);
    }

    public List<Rectangle> getRectangles() {
        return Collections.unmodifiableList(rectangles);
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
}
