package com.PortakalMini.Services.Physics;

import com.PortakalMini.Components.ColliderComponent;

public record CollisionPair(ColliderComponent<?> first, ColliderComponent<?> second) {
    public CollisionPair {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Colliders cannot be null");
        }

        if (System.identityHashCode(first) > System.identityHashCode(second)) {
            ColliderComponent<?> temp = first;
            first = second;
            second = temp;
        }
    }

    public boolean contains(ColliderComponent<?> collider) {
        return first == collider || second == collider;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof CollisionPair other)) {
            return false;
        }

        return (first == other.first && second == other.second)
            || (first == other.second && second == other.first);
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(first) ^ System.identityHashCode(second);
    }
}
