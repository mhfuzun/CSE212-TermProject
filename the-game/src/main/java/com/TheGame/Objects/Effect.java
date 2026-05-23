package com.TheGame.Objects;

import com.PortakalMini.Types.*;
import com.TheGame.GameAssets;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Animation.*;
import com.PortakalMini.Asset.Image.*;

import java.util.List;

// born starts, explosion
public class Effect extends PortakalScript {
    private Transform transform;
    
    private Sprite sprite;
    private EffectType type;
    private SpriteRendererComponent spriteRenderer;

    private AnimationComponent animationComponent;
    private AnimationClip explosionAnimationClip;

    private double duration;

    public Effect(EffectType type, Transform transform) {
        super();
        this.transform = transform;

        List<String> spriteNames = type.getSpriteNames();
        duration = type.getDuration();

        double timeElapse = duration / spriteNames.size();
        List<Sprite> sprites = GameAssets.gameAtlas.getSpritePackageWidthNames(spriteNames);

        explosionAnimationClip = new AnimationClip(
            "idle",
            List2Frames.convert(sprites, timeElapse),
            true
        );

        this.type = type;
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
