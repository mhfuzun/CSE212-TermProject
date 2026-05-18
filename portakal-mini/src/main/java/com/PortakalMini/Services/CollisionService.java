package com.PortakalMini.Services;

import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Components.Collisions;
import com.PortakalMini.Types.Transform;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollisionService extends Service<ColliderComponent<?>> {
    private final Set<CollisionPair> activeCollisions;
    private final List<ColliderComponent<?>> staticColliders;
    private final List<ColliderComponent<?>> dynamicColliders;

    public CollisionService() {
        super();
        activeCollisions = new HashSet<>();
        staticColliders = new ArrayList<>();
        dynamicColliders = new ArrayList<>();
    }

    public void addCollider(ColliderComponent<?> collider) {
        add(collider);
    }

    public void removeCollider(ColliderComponent<?> collider) {
        remove(collider);
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        syncColliderGroups();
        beginIteration();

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

        finishIteration();
    }

    @Override
    protected void onComponentAdded(ColliderComponent<?> collider) {
        addToColliderGroup(collider);
    }

    @Override
    protected void onComponentRemoved(ColliderComponent<?> collider) {
        staticColliders.remove(collider);
        dynamicColliders.remove(collider);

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
            && !collider.getRectangles().isEmpty();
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

    private List<ActiveCollider> getActiveColliders(List<ColliderComponent<?>> sourceColliders) {
        List<ActiveCollider> activeColliders = new ArrayList<>();

        for (ColliderComponent<?> collider : sourceColliders) {
            if (canCheck(collider) && !isPendingRemove(collider)) {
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
        if (first.collider().getOwner() == second.collider().getOwner()) {
            return;
        }

        if (!intersects(first, second)) {
            return;
        }

        CollisionPair pair = new CollisionPair(first.collider(), second.collider());
        currentCollisions.add(pair);

        if (!activeCollisions.contains(pair)) {
            notifyEnter(first.collider(), second.collider());
        }
    }

    private boolean intersects(ActiveCollider first, ActiveCollider second) {
        for (Rectangle firstRect : first.rectangles()) {
            for (Rectangle secondRect : second.rectangles()) {
                if (firstRect.intersects(secondRect)) {
                    return true;
                }
            }
        }

        return false;
    }

    private List<Rectangle> toWorldRectangles(ColliderComponent<?> collider) {
        List<Rectangle> worldRectangles = new ArrayList<>();

        for (Rectangle rectangle : collider.getRectangles()) {
            worldRectangles.add(toWorldRectangle(collider, rectangle));
        }

        return worldRectangles;
    }

    private Rectangle toWorldRectangle(ColliderComponent<?> collider, Rectangle rectangle) {
        Transform transform = collider.getOwner().getTransform();
        int x = (int) Math.round(transform.getPosition().x + rectangle.x * transform.getScale().x);
        int y = (int) Math.round(transform.getPosition().y + rectangle.y * transform.getScale().y);
        int width = Math.max(1, (int) Math.round(rectangle.width * transform.getScale().x));
        int height = Math.max(1, (int) Math.round(rectangle.height * transform.getScale().y));

        return new Rectangle(x, y, width, height);
    }

    private void notifyEnter(ColliderComponent<?> first, ColliderComponent<?> second) {
        for (Collisions script : first.getScripts()) {
            script.onCollisionEnter(second);
        }

        for (Collisions script : second.getScripts()) {
            script.onCollisionEnter(first);
        }
    }

    private void notifyExit(ColliderComponent<?> first, ColliderComponent<?> second) {
        for (Collisions script : first.getScripts()) {
            script.onCollisionExit(second);
        }

        for (Collisions script : second.getScripts()) {
            script.onCollisionExit(first);
        }
    }

    private record CollisionPair(ColliderComponent<?> first, ColliderComponent<?> second) {
        private CollisionPair {
            if (System.identityHashCode(first) > System.identityHashCode(second)) {
                ColliderComponent<?> temp = first;
                first = second;
                second = temp;
            }
        }

        private boolean contains(ColliderComponent<?> collider) {
            return first == collider || second == collider;
        }
    }

    private record ActiveCollider(ColliderComponent<?> collider, List<Rectangle> rectangles) {
    }
}
