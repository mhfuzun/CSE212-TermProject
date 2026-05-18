package com.TheGame.Objects;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Animation.*;
import com.PortakalMini.Asset.Image.*;

import java.util.List;
import java.util.ArrayList;

// born starts, explosion
public class PowerUp extends PortakalScript {
    private Transform transform;
    
    private Sprite sprite;
    private SpriteRendererComponent spriteRenderer;

    private double animationDuration;
    private AnimationComponent animationComponent;
    private AnimationClip explosionAnimationClip;

    private PowerUpType type;
    private double duration;

    public PowerUp(Transform transform, List<Sprite> sprites, PowerUpType type) {
        super();
        this.sprite = sprites.get(type.getSpriteID());
        this.transform = transform;

        explosionAnimationClip = new AnimationClip(
            "idle",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(sprites.get(type.getSpriteID()), animationDuration),
                new AnimationFrame(Sprite.empty(), animationDuration)
            )),
            true
        );

        this.type = type;
        this.duration = type.getDuration();
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        setTransform(transform);
        getTransform().scale(3);

        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);

        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        animationComponent.addClip(explosionAnimationClip);
        animationComponent.play("idle");
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
        duration -= deltaTime;
        if (duration <= 0) {
            Destroy(Self());
        }
    }

}
