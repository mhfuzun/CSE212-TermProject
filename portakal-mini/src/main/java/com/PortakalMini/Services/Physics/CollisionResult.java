package com.PortakalMini.Services.Physics;

import com.PortakalMini.Components.ColliderComponent;

public class CollisionResult {
    private final boolean collided;
    private final double overlapX;
    private final double overlapY;
    private final CollisionPair pair;

    public CollisionResult(
            boolean collided,
            double overlapX,
            double overlapY,
            CollisionPair pair
    ) {
        this.collided = collided;
        this.overlapX = overlapX;
        this.overlapY = overlapY;
        this.pair = pair;
    }

    public boolean isCollided() {
        return collided;
    }

    public double getOverlapX() {
        return overlapX;
    }

    public double getOverlapY() {
        return overlapY;
    }

    public CollisionPair getPair() {
        return pair;
    }

    public boolean contains(ColliderComponent<?> collider) {
        return pair != null && pair.contains(collider);
    }

    public ColliderComponent<?> getOther(ColliderComponent<?> collider) {
        if (pair == null) {
            return null;
        }

        if (pair.first() == collider) {
            return pair.second();
        }

        if (pair.second() == collider) {
            return pair.first();
        }

        return null;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof CollisionResult other)) {
            return false;
        }

        return pair != null && pair.equals(other.pair);
    }

    @Override
    public int hashCode() {
        return pair == null ? System.identityHashCode(this) : pair.hashCode();
    }
}
