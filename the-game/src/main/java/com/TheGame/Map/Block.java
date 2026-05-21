package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Block extends PortakalScript {
    private static final double PIXELS_PER_UNIT = 64.0;

    private BlockType type;
    private Sprite sprite;
    private double health;
    private Transform transform;

    protected SpriteRendererComponent spriteRenderer;
    protected ColliderComponent<Collisions> colliderComponent;

    public Block(BlockType type, Sprite sprite, Transform transform) {
        super();
        this.type = type;
        this.health = 100;
        this.sprite = sprite;
        this.transform = transform;
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);
        spriteRenderer.setLayer(type.getLayer());
        setTransform(transform);
        getTransform().scale(3);
        if (type.isSolid()) addColliderComponent();
    }

    @Override
    public void Update(double deltaTime) {
        // Block update logic
    }

    private void addColliderComponent() {
        double colliderWidth = (sprite.getWidth()-3) / PIXELS_PER_UNIT;
        double colliderHeight = (sprite.getHeight()-3) / PIXELS_PER_UNIT;

        colliderComponent = addComponent(new ColliderComponent<>(true, false));
        colliderComponent.addRectangle(
            -colliderWidth / 2.0,
            -colliderHeight / 2.0,
            colliderWidth,
            colliderHeight
        );
    }
}
