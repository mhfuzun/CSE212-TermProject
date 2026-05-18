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
public class Effect extends PortakalScript {
    private Transform transform;
    
    private Sprite sprite;
    private SpriteRendererComponent spriteRenderer;

    private AnimationComponent animationComponent;
    private AnimationClip explosionAnimationClip;

    private double duration;

    public Effect(Transform transform, List<Sprite> sprites, double duration) {
        super();
        this.sprite = sprites.get(0);
        this.transform = transform;

        explosionAnimationClip = new AnimationClip(
            "idle",
            List2Frames.convert(sprites, 0.1f),
            true
        );

        this.duration = duration;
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
