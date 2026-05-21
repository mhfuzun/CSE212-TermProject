package com.TheGame.Tank;

import java.awt.event.KeyEvent;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.AudioSourceComponent;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Asset.Image.*;

import com.TheGame.Objects.*;
import com.TheGame.SoundManager.*;

public class PlayerInputController extends PortakalScript {
    private PlayerTank tank;

    private AnimationComponent animationComponent;
    private AudioSourceComponent audioSourceComponent;

    private Vector2 direction;

    public PlayerInputController(PlayerTank tank, AnimationComponent animationComponent, AudioSourceComponent audioSourceComponent) {
        this.tank = tank;
        this.animationComponent = animationComponent;
        this.audioSourceComponent = audioSourceComponent;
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
        animationComponent.play("idle");
        direction = new Vector2(0, 1);
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character
        double speed = tank.getType().getSpeed();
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

        if (isKeyPressed(KeyEvent.VK_SPACE)) {
            tank.attack(direction);
        }
    }
}
