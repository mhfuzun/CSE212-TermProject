package com.PortakalMini.Components;

public interface Collisions {
    void onCollisionEnter(ColliderComponent<?> other);
    void onCollisionStay(ColliderComponent<?> other);
    void onCollisionExit(ColliderComponent<?> other);
}
