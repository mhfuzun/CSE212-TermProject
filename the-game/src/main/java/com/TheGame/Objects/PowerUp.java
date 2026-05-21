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
    private final double PIXELS_PER_UNIT = 64.0f;

    private Transform transform;
    
    private Sprite sprite;
    private SpriteRendererComponent spriteRenderer;

    private double animationDuration;
    private AnimationComponent animationComponent;
    private AnimationClip explosionAnimationClip;
    private ColliderComponent colliderComponent;

    private PowerUpType type;
    private double duration;

    public PowerUp(Transform transform, SpriteAtlas atlas, PowerUpType type) {
        super();
        Sprite poweSprite = atlas.getSpriteWidthName(type.getSpriteName());
        
        this.sprite = poweSprite;
        this.transform = transform;

        animationDuration = 0.3;
        explosionAnimationClip = new AnimationClip(
            "idle",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(poweSprite, animationDuration),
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
        spriteRenderer.setLayer(3);

        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        animationComponent.addClip(explosionAnimationClip);
        animationComponent.play("idle");

        double colliderWidth = sprite.getWidth() / PIXELS_PER_UNIT;
        double colliderHeight = sprite.getHeight() / PIXELS_PER_UNIT;

        colliderComponent = addComponent(new ColliderComponent<>(true, true));
        colliderComponent.addRectangle(
            -colliderWidth / 2.0,
            -colliderHeight / 2.0,
            colliderWidth,
            colliderHeight
        );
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
