package com.PortakalMini.Services.Physics;

import com.PortakalMini.Components.RigidbodyBodyType;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Services.Service;
import com.PortakalMini.Types.Vector2;

import java.util.ArrayDeque;
import java.util.Queue;

public class RigidbodyService extends Service<RigidbodyComponent> {
    private final Queue<RigidbodyJob> collisionJobs;

    public RigidbodyService(Scene scene) {
        super(scene);
        collisionJobs = new ArrayDeque<>();
    }

    public void addRigidbody(RigidbodyComponent rigidbody) {
        add(rigidbody);
    }

    public void removeRigidbody(RigidbodyComponent rigidbody) {
        remove(rigidbody);
    }

    public void addCollisionJob(RigidbodyComponent rigidbody, CollisionResult collisionResult) {
        addCollisionJob(new RigidbodyJob(rigidbody, collisionResult));
    }

    public void addCollisionJob(
        RigidbodyComponent rigidbody,
        CollisionResult collisionResult,
        double resolutionFactor
    ) {
        addCollisionJob(new RigidbodyJob(rigidbody, collisionResult, resolutionFactor));
    }

    public void addCollisionJob(RigidbodyJob job) {
        if (job != null) {
            collisionJobs.add(job);
        }
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        beginIteration();

        try {
            for (RigidbodyComponent rigidbody : getComponents()) {
                if (!isPendingRemove(rigidbody)) {
                    updateRigidbody(rigidbody, deltaTime);
                }
            }
        } finally {
            finishIteration();
        }

        completeCollisionJobs();
    }

    @Override
    protected void onComponentRemoved(RigidbodyComponent rigidbody) {
        collisionJobs.removeIf(job -> job.getRigidbody() == rigidbody);
    }

    public void completeCollisionJobs() {
        while (!collisionJobs.isEmpty()) {
            collisionJobs.poll().resolve();
        }
    }

    private void updateRigidbody(RigidbodyComponent rigidbody, double deltaTime) {
        if (!canUpdate(rigidbody)) {
            return;
        }

        if (rigidbody.getBodyType() == RigidbodyBodyType.STATIC) {
            rigidbody.setVelocity(new Vector2());
            rigidbody.setAcceleration(new Vector2());
            rigidbody.setForce(new Vector2());
            return;
        }

        if (rigidbody.getBodyType() == RigidbodyBodyType.DYNAMIC) {
            updateVelocity(rigidbody, deltaTime);
        }

        Vector2 movement = rigidbody.getVelocity().scale(deltaTime);
        rigidbody.getOwner().getTransform().translate(movement);
        rigidbody.setForce(new Vector2());
    }

    private boolean canUpdate(RigidbodyComponent rigidbody) {
        return rigidbody != null
            && rigidbody.isEnable()
            && rigidbody.getOwner() != null
            && rigidbody.getOwner().isActive()
            && rigidbody.getOwner().getTransform() != null;
    }

    private void updateVelocity(RigidbodyComponent rigidbody, double deltaTime) {
        double mass = Math.max(1, rigidbody.getMass());
        Vector2 totalForce = rigidbody.getForce();

        if (rigidbody.isUseGravity()) {
            Vector2 gravity = new Vector2(0, -rigidbody.getGravityAcceleration());
            totalForce = totalForce.add(gravity.scale(mass));
        }

        Vector2 acceleration = totalForce.scale(1.0 / mass);
        rigidbody.setAcceleration(acceleration);
        rigidbody.setVelocity(rigidbody.getVelocity().add(acceleration.scale(deltaTime)));
    }
}
