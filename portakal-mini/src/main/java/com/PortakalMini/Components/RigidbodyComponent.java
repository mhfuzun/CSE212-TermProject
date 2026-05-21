package com.PortakalMini.Components;

import com.PortakalMini.Types.*;

public class RigidbodyComponent extends Component {
    private RigidbodyBodyType bodyType;
    private boolean useGravity;
    private double gravityAcceleration;
    private int mass;
    private Vector2 velocity;
    private Vector2 acceleration;
    private Vector2 force;
    private ColliderComponent<?> colliderComponent;

    public RigidbodyComponent() {
        super();
        this.bodyType = RigidbodyBodyType.STATIC;
        this.useGravity = true;
        this.gravityAcceleration = 9.81;
        this.mass = 1;
        this.velocity = new Vector2();
        this.acceleration = new Vector2();
        this.force = new Vector2();
        this.colliderComponent = null;
    }

    public RigidbodyBodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(RigidbodyBodyType bodyType) {
        this.bodyType = bodyType == null ? RigidbodyBodyType.STATIC : bodyType;
    }

    public boolean isUseGravity() {
        return useGravity;
    }

    public void setUseGravity(boolean useGravity) {
        this.useGravity = useGravity;
    }

    public double getGravityAcceleration() {
        return gravityAcceleration;
    }

    public void setGravityAcceleration(double gravityAcceleration) {
        this.gravityAcceleration = gravityAcceleration;
    }

    public int getMass() {
        return mass;
    }

    public void setMass(int mass) {
        this.mass = Math.max(1, mass);
    }

    public Vector2 getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2 velocity) {
        this.velocity = velocity == null ? new Vector2() : velocity;
    }

    public Vector2 getAcceleration() {
        return acceleration;
    }

    public void setAcceleration(Vector2 acceleration) {
        this.acceleration = acceleration == null ? new Vector2() : acceleration;
    }

    public Vector2 getForce() {
        return force;
    }

    public void setForce(Vector2 force) {
        this.force = force == null ? new Vector2() : force;
    }

    public ColliderComponent<?> getColliderComponent() {
        return colliderComponent;
    }

    public void setColliderComponent(ColliderComponent<?> colliderComponent) {
        this.colliderComponent = colliderComponent;
    }
}
