package com.PortakalMini.Services.Physics;

import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Components.RigidbodyBodyType;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

import java.awt.geom.Rectangle2D;

public class RigidbodyJob {
    private final RigidbodyComponent rigidbody;
    private final CollisionResult collisionResult;
    private final double resolutionFactor;

    public RigidbodyJob(RigidbodyComponent rigidbody, CollisionResult collisionResult) {
        this(rigidbody, collisionResult, 1.0);
    }

    public RigidbodyJob(
        RigidbodyComponent rigidbody,
        CollisionResult collisionResult,
        double resolutionFactor
    ) {
        this.rigidbody = rigidbody;
        this.collisionResult = collisionResult;
        this.resolutionFactor = Math.max(0, Math.min(1, resolutionFactor));
    }

    public RigidbodyComponent getRigidbody() {
        return rigidbody;
    }

    public CollisionResult getCollisionResult() {
        return collisionResult;
    }

    public void resolve() {
        if (!canResolve()) {
            return;
        }

        ColliderComponent<?> collider = getCollider();

        if (collider == null || collider.isJustTrigger() || !collisionResult.contains(collider)) {
            return;
        }

        ColliderComponent<?> other = collisionResult.getOther(collider);

        if (other == null || other.isJustTrigger()) {
            return;
        }

        double overlapX = collisionResult.getOverlapX() * resolutionFactor;
        double overlapY = collisionResult.getOverlapY() * resolutionFactor;

        if (overlapX <= 0 || overlapY <= 0) {
            return;
        }

        if (overlapX <= overlapY) {
            resolveX(collider, other, overlapX);
        } else {
            resolveY(collider, other, overlapY);
        }
    }

    private boolean canResolve() {
        return rigidbody != null
            && rigidbody.isEnable()
            && rigidbody.getBodyType() == RigidbodyBodyType.DYNAMIC
            && rigidbody.getOwner() != null
            && rigidbody.getOwner().isActive()
            && rigidbody.getOwner().getTransform() != null
            && collisionResult != null
            && collisionResult.isCollided();
    }

    private ColliderComponent<?> getCollider() {
        ColliderComponent<?> collider = rigidbody.getColliderComponent();

        if (collider != null && collisionResult.contains(collider)) {
            return collider;
        }

        CollisionPair pair = collisionResult.getPair();

        if (pair != null && pair.first().getOwner() == rigidbody.getOwner()) {
            rigidbody.setColliderComponent(pair.first());
            return pair.first();
        }

        if (pair != null && pair.second().getOwner() == rigidbody.getOwner()) {
            rigidbody.setColliderComponent(pair.second());
            return pair.second();
        }

        collider = rigidbody.getOwner().getComponent(ColliderComponent.class);
        rigidbody.setColliderComponent(collider);

        return collider;
    }

    private void resolveX(ColliderComponent<?> collider, ColliderComponent<?> other, double overlapX) {
        int direction = getPushDirectionX(collider, other);
        Transform transform = rigidbody.getOwner().getTransform();
        Vector2 velocity = rigidbody.getVelocity();

        transform.translate(direction * overlapX, 0);
        rigidbody.setVelocity(new Vector2(0, velocity.y));
    }

    private void resolveY(ColliderComponent<?> collider, ColliderComponent<?> other, double overlapY) {
        int direction = getPushDirectionY(collider, other);
        Transform transform = rigidbody.getOwner().getTransform();
        Vector2 velocity = rigidbody.getVelocity();

        transform.translate(0, direction * overlapY);
        rigidbody.setVelocity(new Vector2(velocity.x, 0));
    }

    private int getPushDirectionX(ColliderComponent<?> collider, ColliderComponent<?> other) {
        Bounds colliderBounds = getBounds(collider);
        Bounds otherBounds = getBounds(other);

        if (colliderBounds.centerX() == otherBounds.centerX() && rigidbody.getVelocity().x != 0) {
            return rigidbody.getVelocity().x > 0 ? -1 : 1;
        }

        return colliderBounds.centerX() < otherBounds.centerX() ? -1 : 1;
    }

    private int getPushDirectionY(ColliderComponent<?> collider, ColliderComponent<?> other) {
        Bounds colliderBounds = getBounds(collider);
        Bounds otherBounds = getBounds(other);

        if (colliderBounds.centerY() == otherBounds.centerY() && rigidbody.getVelocity().y != 0) {
            return rigidbody.getVelocity().y > 0 ? -1 : 1;
        }

        return colliderBounds.centerY() < otherBounds.centerY() ? -1 : 1;
    }

    private Bounds getBounds(ColliderComponent<?> collider) {
        Bounds bounds = null;

        for (Rectangle2D.Double rectangle : collider.getPreciseRectangles()) {
            Bounds rectangleBounds = toWorldBounds(collider, rectangle);

            if (bounds == null) {
                bounds = rectangleBounds;
            } else {
                bounds = bounds.union(rectangleBounds);
            }
        }

        if (bounds == null) {
            Transform transform = collider.getOwner().getTransform();
            return new Bounds(
                transform.getPosition().x,
                transform.getPosition().y,
                transform.getPosition().x,
                transform.getPosition().y
            );
        }

        return bounds;
    }

    private Bounds toWorldBounds(ColliderComponent<?> collider, Rectangle2D.Double rectangle) {
        Transform transform = collider.getOwner().getTransform();
        double scaledX = rectangle.x * transform.getScale().x;
        double scaledY = rectangle.y * transform.getScale().y;
        double scaledWidth = rectangle.width * transform.getScale().x;
        double scaledHeight = rectangle.height * transform.getScale().y;

        double minX = transform.getPosition().x + Math.min(scaledX, scaledX + scaledWidth);
        double minY = transform.getPosition().y + Math.min(scaledY, scaledY + scaledHeight);
        double maxX = transform.getPosition().x + Math.max(scaledX, scaledX + scaledWidth);
        double maxY = transform.getPosition().y + Math.max(scaledY, scaledY + scaledHeight);

        return new Bounds(minX, minY, maxX, maxY);
    }

    private record Bounds(double minX, double minY, double maxX, double maxY) {
        private Bounds union(Bounds other) {
            return new Bounds(
                Math.min(minX, other.minX),
                Math.min(minY, other.minY),
                Math.max(maxX, other.maxX),
                Math.max(maxY, other.maxY)
            );
        }

        private double centerX() {
            return (minX + maxX) / 2.0;
        }

        private double centerY() {
            return (minY + maxY) / 2.0;
        }
    }
}
