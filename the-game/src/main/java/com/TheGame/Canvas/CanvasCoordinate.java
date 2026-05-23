package com.TheGame.Canvas;

import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

final class CanvasCoordinate {
    static final double VIRTUAL_WIDTH = 1000.0;
    static final double VIRTUAL_HEIGHT = 800.0;

    private CanvasCoordinate() {
    }

    static Vector2 position(double x, double y) {
        return new Vector2(x / VIRTUAL_WIDTH, y / VIRTUAL_HEIGHT);
    }

    static Vector2 size(double width, double height) {
        return new Vector2(width / VIRTUAL_WIDTH, height / VIRTUAL_HEIGHT);
    }

    static Transform transform(double x, double y) {
        return new Transform(position(x, y));
    }
}
