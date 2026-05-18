package com.TheGame.MainChar;

import java.awt.event.KeyEvent;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Asset.Image.*;
import com.PortakalMini.Components.Animation.*;

import com.TheGame.Objects.*;

public class CharInputController extends PortakalScript {
    private double speed = 1.0f;

    private AnimationComponent animationComponent;

    private Sprite bulletSprite;
    private Vector2 direction;

    public void setAnimationComponent(AnimationComponent animationComponent) {
        this.animationComponent = animationComponent;
    }

    public AnimationComponent getAnimationComponent() {
        return animationComponent;
    }

    public CharInputController(Sprite bulletSprite) {
        super();
        this.bulletSprite = bulletSprite;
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
        if (isKeyDown(KeyEvent.VK_D)) {
            direction = new Vector2(1, 0);
            animationComponent.play("moveRight");
            getTransform().translate(deltaTime * speed, 0);
        } else if (isKeyDown(KeyEvent.VK_A)) {
            direction = new Vector2(-1, 0);
            animationComponent.play("moveLeft");
            getTransform().translate(-deltaTime * speed, 0);
        } else if (isKeyDown(KeyEvent.VK_W)) {
            direction = new Vector2(0, 1);
            animationComponent.play("moveForward");
            getTransform().translate(0, deltaTime * speed);
        } else if (isKeyDown(KeyEvent.VK_S)) {
            direction = new Vector2(0, -1);
            animationComponent.play("moveBackward");
            getTransform().translate(0, -deltaTime * speed);
        } else {
            animationComponent.stop();
        }

        if (isKeyPressed(KeyEvent.VK_SPACE)) {
            InstanceFromScript(200, "bullet", new Bullet(getTransform(), bulletSprite, direction));
        }
    }
}
