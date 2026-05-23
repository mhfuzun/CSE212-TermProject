package com.PortakalMini.Types;

public class Vector2 {
    public double x;
    public double y;

    public Vector2() {
        this(0, 0);
    }

    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2(Vector2 other) {
        this(other.x, other.y);
    }

    public Vector2 add(Vector2 other) {
        return new Vector2(this.x + other.x, this.y + other.y);
    }

    public Vector2 sub(Vector2 other) {
        return new Vector2(this.x - other.x, this.y - other.y);
    }

    public Vector2 scale(double scalar) {
        return new Vector2(this.x * scalar, this.y * scalar);
    }

    public double length() {
        return (double) Math.sqrt(x * x + y * y);
    }

    public Vector2 normalized() {
        double len = length();

        if (len == 0) {
            return new Vector2(0, 0);
        }

        return new Vector2(x / len, y / len);
    }

    public Vector2 multiply(Vector2 other) {
        return new Vector2(this.x * other.x, this.y * other.y);
    }

    public Vector2 rotateDeg(double angleDeg) {
        double rad = Math.toRadians(angleDeg);

        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        return new Vector2(
            this.x * cos - this.y * sin,
            this.x * sin + this.y * cos
        );
    }

    @Override
    public String toString() {
        return "Vector2(" + x + ", " + y + ")";
    }
}
