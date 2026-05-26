package com.TheGame.GameScene.Tank;

import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.AudioSourceComponent;
import com.PortakalMini.Components.RigidbodyComponent;

public class PlayerInputController extends PortakalScript {
    private PlayerTank tank;

    private AnimationComponent animationComponent;
    private AudioSourceComponent audioSourceComponent;

    private double speed;
    private Vector2 direction;
    private double attackCooldownTimer;

    public PlayerInputController(PlayerTank tank, AnimationComponent animationComponent, AudioSourceComponent audioSourceComponent) {
        this.tank = tank;
        this.animationComponent = animationComponent;
        this.audioSourceComponent = audioSourceComponent;

        this.speed = tank.getType().getSpeed();
        this.attackCooldownTimer = 0;
    }

    public void setAnimationComponent(AnimationComponent animationComponent) {
        this.animationComponent = animationComponent;
    }

    public AnimationComponent getAnimationComponent() {
        return animationComponent;
    }

    @Override
    public void Start() {
        // Initialization logic for the main character
        // animationComponent.play("idle");
        direction = new Vector2(0, 1);
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character

        if (!tank.isReadyToPlay()) return;

        if (attackCooldownTimer > 0) {
            attackCooldownTimer -= deltaTime;
        }
        
        Vector2 velocity = new Vector2();

        if (isKeyDown(tank.getPlayerType().getMoveRightKey())) {
            direction = new Vector2(1, 0);
            velocity = new Vector2(speed, 0);
            animationComponent.play("moveRight");
        } else if (isKeyDown(tank.getPlayerType().getMoveLeftKey())) {
            direction = new Vector2(-1, 0);
            velocity = new Vector2(-speed, 0);
            animationComponent.play("moveLeft");
        } else if (isKeyDown(tank.getPlayerType().getMoveForwardKey())) {
            direction = new Vector2(0, 1);
            velocity = new Vector2(0, speed);
            animationComponent.play("moveForward");
        } else if (isKeyDown(tank.getPlayerType().getMoveBackwardKey())) {
            direction = new Vector2(0, -1);
            velocity = new Vector2(0, -speed);
            animationComponent.play("moveBackward");
        } else {
            animationComponent.stop();
        }

        RigidbodyComponent rigidbody = tank.getRigidbodyComponent();

        // if (rigidbody != null) {
        //     rigidbody.setVelocity(velocity);
        // } else {
            getTransform().translate(velocity.scale(deltaTime));
        // }

        if (isKeyDown(tank.getPlayerType().getAttackKey()) && attackCooldownTimer <= 0) {
            if (tank.attack(direction, tank.getType().getBulletType())) {
                attackCooldownTimer = tank.getAttackCooldown();
            }
        }
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
