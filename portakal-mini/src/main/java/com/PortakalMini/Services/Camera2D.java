package com.PortakalMini.Services;

import com.PortakalMini.Types.Vector2;

public class Camera2D {
    private Vector2 position;
    private double rotation;
    private double pixelsPerUnit;

    public Camera2D(Vector2 position, double rotation, double pixelsPerUnit) {
        this.position = position;
        this.rotation = rotation;
        this.pixelsPerUnit = pixelsPerUnit;
    }

    public Vector2 worldToScreen(Vector2 world, int viewportWidth, int viewportHeight) {
        double dx = world.x - position.x;
        double dy = world.y - position.y;

        double angle = -rotation;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        double rx = dx * cos - dy * sin;
        double ry = dx * sin + dy * cos;

        double screenX = viewportWidth / 2.0 + rx * pixelsPerUnit;
        double screenY = viewportHeight / 2.0 - ry * pixelsPerUnit;

        return new Vector2(screenX, screenY);
    }

    public Vector2 screenToWorld(Vector2 screen, int viewportWidth, int viewportHeight) {
        double rx = (screen.x - viewportWidth / 2.0) / pixelsPerUnit;
        double ry = -(screen.y - viewportHeight / 2.0) / pixelsPerUnit;

        double cos = Math.cos(rotation);
        double sin = Math.sin(rotation);

        double wx = rx * cos - ry * sin + position.x;
        double wy = rx * sin + ry * cos + position.y;

        return new Vector2(wx, wy);
    }
}
