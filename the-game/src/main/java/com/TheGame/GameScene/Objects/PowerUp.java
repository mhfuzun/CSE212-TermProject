package com.TheGame.GameScene.Objects;

import com.PortakalMini.Types.*;
import com.TheGame.GameAssets;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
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
    private ColliderComponent colliderComponent;

    private PowerUpType type;
    private double duration;

    public PowerUp(PowerUpType type, Transform transform) {
        super();
        Sprite poweSprite = GameAssets.gameAtlas.getSpriteWidthName(type.getSpriteName());
        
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

        colliderComponent = addComponent(new ColliderComponent<>(true, true));
        colliderComponent.addRectangle(
            0.0f,
            0.0f,
            0.23f,
            0.22f
        );

        SoundManager.playSound(SoundType.POWERUP_CREATED);
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
        duration -= deltaTime;
        if (duration <= 0) {
            Destroy(Self());
        }
    }

    public PowerUpType getType() {
        return type;
    }
}
