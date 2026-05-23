package com.PortakalMini.Types;

public class Transform {
    // properties
    public Vector2 position = new Vector2();
    public double rotation = 0;
    public Vector2 scale = new Vector2(1, 1);

    // constructors
    public Transform(Vector2 position, double rotation, Vector2 scale) {
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
    }

    public Transform(Transform other) {
        this(
            new Vector2(other.position),
            other.rotation,
            new Vector2(other.scale)
        );
    }

    public Transform(Vector2 position) {
        this(position.x, position.y);
    }

    public Transform(double x, double y) {
        this(new Vector2(x, y), 0, new Vector2(1, 1));   
    }

    public Transform() {
        this(new Vector2(), 0, new Vector2(1, 1));
    }

    // methods
    public void translate(double x, double y) {
        position = position.add(new Vector2(x, y));
    }

    public void translate(Vector2 delta) {
        position = position.add(delta);
    }

    public void rotate(double angle) {
        rotation += angle;
    }

    public void scale(double factor) {
        scale = scale.scale(factor);
    }

    public void scale(Vector2 factor) {
        scale = scale.add(factor);
    }

    // getters && setters
    public Vector2 getPosition() {
        return position;
    }

    public double getRotation() {
        return rotation;
    }

    public Vector2 getScale() {
        return scale;
    }

    public void setPosition(Vector2 position) {
        this.position = position;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    public void setScale(Vector2 scale) {
        this.scale = scale;
    }

    public static Transform combine(Transform parent, Transform local) {
        Vector2 scaledLocalPosition = local.position.multiply(parent.scale);
        Vector2 rotatedLocalPosition = scaledLocalPosition.rotateDeg(parent.rotation);

        Vector2 worldPosition = parent.position.add(rotatedLocalPosition);
        double worldRotation = parent.rotation + local.rotation;
        Vector2 worldScale = parent.scale.multiply(local.scale);

        return new Transform(worldPosition, worldRotation, worldScale);
    }

    // toString
    @Override
    public String toString() {
        return "Transform(position=" + position + ", rotation=" + rotation + ", scale=" + scale + ")";
    }
}
