package com.PortakalMini.Services.Physics;

import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Components.RigidbodyBodyType;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Services.Service;
import com.PortakalMini.Types.Transform;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ColliderService extends Service<ColliderComponent<?>> {
    private final List<ColliderComponent<?>> staticColliders;
    private final List<ColliderComponent<?>> dynamicColliders;
    private final Set<CollisionPair> activeCollisions;
    private RigidbodyService rigidbodyService;

    public ColliderService(Scene scene) {
        super(scene);
        staticColliders = new ArrayList<>();
        dynamicColliders = new ArrayList<>();
        activeCollisions = new HashSet<>();
        rigidbodyService = null;
    }

    // debug hedefli collider render işi
    public List<Rectangle2D.Double> getRenderItems() {
        List<Rectangle2D.Double> rectangles = new ArrayList<>();

        for (ColliderComponent<?> collider : getComponents()) {
            rectangles.addAll(toWorldRectangles(collider));
        }

        return rectangles;
    }

    public void addCollider(ColliderComponent<?> collider) {
        add(collider);
    }

    public void removeCollider(ColliderComponent<?> collider) {
        remove(collider);
    }

    public void setRigidbodyService(RigidbodyService rigidbodyService) {
        this.rigidbodyService = rigidbodyService;
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        syncColliderGroups();
        beginIteration();

        try {
            Set<CollisionPair> currentCollisions = new HashSet<>();
            List<ActiveCollider> activeStaticColliders = getActiveColliders(staticColliders);
            List<ActiveCollider> activeDynamicColliders = getActiveColliders(dynamicColliders);

            for (ActiveCollider dynamicCollider : activeDynamicColliders) {
                checkAgainstStaticColliders(dynamicCollider, activeStaticColliders, currentCollisions);
            }

            for (int i = 0; i < activeDynamicColliders.size(); i++) {
                ActiveCollider first = activeDynamicColliders.get(i);

                for (int j = i + 1; j < activeDynamicColliders.size(); j++) {
                    checkPair(first, activeDynamicColliders.get(j), currentCollisions);
                }
            }

            for (CollisionPair pair : activeCollisions) {
                if (!currentCollisions.contains(pair)) {
                    notifyExit(pair.first(), pair.second());
                }
            }

            activeCollisions.clear();
            activeCollisions.addAll(currentCollisions);
        } finally {
            finishIteration();
        }
    }

    @Override
    protected void onComponentAdded(ColliderComponent<?> collider) {
        addToColliderGroup(collider);
    }

    @Override
    protected void onComponentRemoved(ColliderComponent<?> collider) {
        staticColliders.remove(collider);
        dynamicColliders.remove(collider);
        removeActiveCollisions(collider);
    }

    public CollisionResult existsAnyCollision(ColliderComponent<?> first) {
        List<CollisionResult> collisions = getCollisions(first, true);

        if (collisions.isEmpty()) {
            return new CollisionResult(false, 0, 0, null);
        }

        return collisions.get(0);
    }

    public CollisionResult existsAnySolidCollision(ColliderComponent<?> first) {
        List<CollisionResult> collisions = getCollisions(first, false);

        if (collisions.isEmpty()) {
            return new CollisionResult(false, 0, 0, null);
        }

        return collisions.get(0);
    }

    public List<CollisionResult> getCollisions(ColliderComponent<?> first) {
        return getCollisions(first, true);
    }

    public List<CollisionResult> getSolidCollisions(ColliderComponent<?> first) {
        return getCollisions(first, false);
    }

    public CollisionResult checkCollision(ColliderComponent<?> first, ColliderComponent<?> second) {
        if (first == null || second == null) {
            return new CollisionResult(false, 0, 0, null);
        }

        CollisionPair pair = new CollisionPair(first, second);

        if (!canCheck(first) || !canCheck(second) || first.getOwner() == second.getOwner()) {
            return new CollisionResult(false, 0, 0, pair);
        }

        return calculateCollision(
            new ActiveCollider(first, toWorldRectangles(first)),
            new ActiveCollider(second, toWorldRectangles(second)),
            pair
        );
    }

    private List<CollisionResult> getCollisions(ColliderComponent<?> first, boolean includeTriggers) {
        List<CollisionResult> collisions = new ArrayList<>();

        if (!canCheck(first)) {
            return collisions;
        }

        ActiveCollider activeFirst = new ActiveCollider(first, toWorldRectangles(first));

        for (ColliderComponent<?> second : getComponents()) {
            if (second == first
                || !canCheck(second)
                || first.getOwner() == second.getOwner()
                || (!includeTriggers && isTriggerCollision(first, second))) {
                continue;
            }

            CollisionPair pair = new CollisionPair(first, second);
            CollisionResult result = calculateCollision(
                activeFirst,
                new ActiveCollider(second, toWorldRectangles(second)),
                pair
            );

            if (result.isCollided()) {
                collisions.add(result);
            }
        }

        return collisions;
    }

    private boolean isTriggerCollision(ColliderComponent<?> first, ColliderComponent<?> second) {
        return first.isJustTrigger() || second.isJustTrigger();
    }

    private void addToColliderGroup(ColliderComponent<?> collider) {
        if (collider.isStatic()) {
            addUnique(staticColliders, collider);
            dynamicColliders.remove(collider);
        } else {
            addUnique(dynamicColliders, collider);
            staticColliders.remove(collider);
        }
    }

    private void addUnique(List<ColliderComponent<?>> colliders, ColliderComponent<?> collider) {
        if (!colliders.contains(collider)) {
            colliders.add(collider);
        }
    }

    private void syncColliderGroups() {
        for (ColliderComponent<?> collider : getComponents()) {
            boolean inStatic = staticColliders.contains(collider);
            boolean inDynamic = dynamicColliders.contains(collider);

            if (collider.isStatic() && !inStatic) {
                addToColliderGroup(collider);
            } else if (!collider.isStatic() && !inDynamic) {
                addToColliderGroup(collider);
            }
        }
    }

    private void removeActiveCollisions(ColliderComponent<?> collider) {
        Set<CollisionPair> removedPairs = new HashSet<>();

        for (CollisionPair pair : activeCollisions) {
            if (pair.contains(collider)) {
                notifyExit(pair.first(), pair.second());
                removedPairs.add(pair);
            }
        }

        activeCollisions.removeAll(removedPairs);
    }

    private boolean canCheck(ColliderComponent<?> collider) {
        return collider != null
            && collider.isEnable()
            && collider.getOwner() != null
            && collider.getOwner().isActive()
            && collider.getOwner().getWorldTransform() != null
            && !collider.getPreciseRectangles().isEmpty()
            && !isPendingRemove(collider);
    }

    private List<ActiveCollider> getActiveColliders(List<ColliderComponent<?>> sourceColliders) {
        List<ActiveCollider> activeColliders = new ArrayList<>();

        for (ColliderComponent<?> collider : sourceColliders) {
            if (canCheck(collider)) {
                activeColliders.add(new ActiveCollider(collider, toWorldRectangles(collider)));
            }
        }

        return activeColliders;
    }

    private void checkAgainstStaticColliders(
        ActiveCollider dynamicCollider,
        List<ActiveCollider> staticColliders,
        Set<CollisionPair> currentCollisions
    ) {
        for (ActiveCollider staticCollider : staticColliders) {
            checkPair(dynamicCollider, staticCollider, currentCollisions);
        }
    }

    private void checkPair(
        ActiveCollider first,
        ActiveCollider second,
        Set<CollisionPair> currentCollisions
    ) {
        if (first.collider().getOwner() == second.collider().getOwner()
            || isPendingRemove(first.collider())
            || isPendingRemove(second.collider())) {
            return;
        }

        CollisionPair pair = new CollisionPair(first.collider(), second.collider());
        CollisionResult result = calculateCollision(first, second, pair);

        if (!result.isCollided()) {
            return;
        }

        currentCollisions.add(pair);
        queueRigidbodyJobs(result);

        if (!activeCollisions.contains(pair)) {
            notifyEnter(first.collider(), second.collider());
        } else {
            notifyStay(first.collider(), second.collider());
        }
    }

    private void queueRigidbodyJobs(CollisionResult result) {
        if (rigidbodyService == null || result.getPair() == null) {
            return;
        }

        CollisionPair pair = result.getPair();

        if (isTriggerCollision(pair.first(), pair.second())) {
            return;
        }

        RigidbodyComponent firstRigidbody = getDynamicRigidbody(pair.first());
        RigidbodyComponent secondRigidbody = getDynamicRigidbody(pair.second());

        if (firstRigidbody == null && secondRigidbody == null) {
            return;
        }

        double resolutionFactor = firstRigidbody != null && secondRigidbody != null ? 0.5 : 1.0;

        if (firstRigidbody != null) {
            rigidbodyService.addCollisionJob(firstRigidbody, result, resolutionFactor);
        }

        if (secondRigidbody != null) {
            rigidbodyService.addCollisionJob(secondRigidbody, result, resolutionFactor);
        }
    }

    private RigidbodyComponent getDynamicRigidbody(ColliderComponent<?> collider) {
        if (collider == null || collider.getOwner() == null) {
            return null;
        }

        RigidbodyComponent rigidbody = collider.getOwner().getComponent(RigidbodyComponent.class);

        if (rigidbody == null || rigidbody.getBodyType() != RigidbodyBodyType.DYNAMIC) {
            return null;
        }

        if (rigidbody.getColliderComponent() == null) {
            rigidbody.setColliderComponent(collider);
        }

        return rigidbody;
    }

    private CollisionResult calculateCollision(
        ActiveCollider first,
        ActiveCollider second,
        CollisionPair pair
    ) {
        double overlapX = 0;
        double overlapY = 0;
        double smallestArea = Double.POSITIVE_INFINITY;
        boolean collided = false;

        for (Rectangle2D.Double firstRect : first.rectangles()) {
            for (Rectangle2D.Double secondRect : second.rectangles()) {
                if (!firstRect.intersects(secondRect)) {
                    continue;
                }

                Rectangle2D intersection = firstRect.createIntersection(secondRect);
                double area = intersection.getWidth() * intersection.getHeight();

                if (!collided || area < smallestArea) {
                    overlapX = intersection.getWidth();
                    overlapY = intersection.getHeight();
                    smallestArea = area;
                    collided = true;
                }
            }
        }

        return new CollisionResult(collided, overlapX, overlapY, pair);
    }

    private List<Rectangle2D.Double> toWorldRectangles(ColliderComponent<?> collider) {
        List<Rectangle2D.Double> worldRectangles = new ArrayList<>();

        for (Rectangle2D.Double rectangle : collider.getPreciseRectangles()) {
            worldRectangles.add(toWorldRectangle(collider, rectangle));
        }

        return worldRectangles;
    }

    private Rectangle2D.Double toWorldRectangle(ColliderComponent<?> collider, Rectangle2D.Double rectangle) {
        Transform transform = collider.getOwner().getWorldTransform();
        double scaledX = rectangle.x * transform.getScale().x;
        double scaledY = rectangle.y * transform.getScale().y;
        double scaledWidth = rectangle.width * transform.getScale().x;
        double scaledHeight = rectangle.height * transform.getScale().y;

        double minX = transform.getPosition().x + Math.min(scaledX, scaledX + scaledWidth);
        double minY = transform.getPosition().y + Math.min(scaledY, scaledY - scaledHeight);
        double maxX = transform.getPosition().x + Math.max(scaledX, scaledX + scaledWidth);
        double maxY = transform.getPosition().y + Math.max(scaledY, scaledY - scaledHeight);

        return new Rectangle2D.Double(minX, minY, maxX - minX, maxY - minY);
    }

    private void notifyEnter(ColliderComponent<?> first, ColliderComponent<?> second) {
        first.triggerEnter(second);
        second.triggerEnter(first);
    }

    private void notifyExit(ColliderComponent<?> first, ColliderComponent<?> second) {
        first.triggerExit(second);
        second.triggerExit(first);
    }

    private void notifyStay(ColliderComponent<?> first, ColliderComponent<?> second) {
        first.triggerStay(second);
        second.triggerStay(first);
    }

    private record ActiveCollider(ColliderComponent<?> collider, List<Rectangle2D.Double> rectangles) {
    }
}
