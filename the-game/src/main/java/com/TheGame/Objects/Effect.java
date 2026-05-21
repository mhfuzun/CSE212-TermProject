package com.TheGame.Objects;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Animation.*;
import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Asset.Image.*;

import java.util.List;
import java.util.ArrayList;

// born starts, explosion
public class Effect extends PortakalScript {
    private Transform transform;
    
    private Sprite sprite;
    private EffectType type;
    private SpriteRendererComponent spriteRenderer;

    private AnimationComponent animationComponent;
    private AnimationClip explosionAnimationClip;

    private double duration;

    public Effect(SpriteAtlas atlas, Transform transform, EffectType type) {
        super();
        this.transform = transform;

        List<String> spriteNames = type.getSpriteNames();
        double duration = type.getDuration();

        double timeElapse = duration / spriteNames.size();
        List<Sprite> sprites = atlas.getSpritePackageWidthNames(spriteNames);

        explosionAnimationClip = new AnimationClip(
            "idle",
            List2Frames.convert(sprites, timeElapse),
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
        spriteRenderer.setLayer(3);
        spriteRenderer.setPivot(new Vector2(0.5, 0.5));

        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        animationComponent.addClip(explosionAnimationClip);
        animationComponent.play("idle");

        // play a sound!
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
