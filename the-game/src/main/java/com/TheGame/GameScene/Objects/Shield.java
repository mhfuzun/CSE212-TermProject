package com.TheGame.GameScene.Objects;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Components.Animation.AnimationClip;
import com.PortakalMini.Components.Animation.List2Frames;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;

public class Shield extends PortakalScript {
    private final double shiledDefaultFrameRate = 0.1f;

    private SpriteRendererComponent spriteRenderer;
    private AnimationComponent animationComponent;
    private boolean active;

    @Override
    public void Start() {
        // transform
        setTransform(new Transform());
        // getTransform().scale(3);

        // sprite renderer
        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setLayer(4);
        spriteRenderer.setSprite(Sprite.empty());
        spriteRenderer.setPivot(new Vector2(0.5f, 0.5f));
        spriteRenderer.setEnable(active);

        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        animationComponent.addClip(new AnimationClip(
            "default", 
            List2Frames.convert(
                GameAssets.gameAtlas.getSpritePackageWidthGridName("shield", 1, 2), 
                shiledDefaultFrameRate
            ), 
            true));

        animationComponent.play("default");
    }

    @Override
    public void Update(double deltaTime) {

    }

    public void activate() {
        active = true;

        if (spriteRenderer != null) {
            spriteRenderer.setEnable(true);
        }
    }

    public void disactivate() {
        active = false;

        if (spriteRenderer != null) {
            spriteRenderer.setEnable(false);
        }
    }

    public boolean isActive() {
        return active;
    }
}
