package com.TheGame.Objects;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Bullet extends PortakalScript {
    private static final double SPAWN_OFFSET = 0.25;

    private String owner;
    private Transform transform;
    private double speed = 5.0f;
    private Vector2 direction;
    
    private Sprite sprite;
    private SpriteRendererComponent spriteRenderer;

    public Bullet(Transform transform, Sprite sprite, Vector2 direction) {
        super();
        this.sprite = sprite;
        this.direction = new Vector2(direction).normalized();
        this.transform = new Transform(
            transform.getPosition().add(this.direction.scale(SPAWN_OFFSET)),
            transform.getRotation(),
            new Vector2(1, 1)
        );
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);
        spriteRenderer.setLayer(0);
        spriteRenderer.setPivot(new Vector2(0.5f, 0.5f));
        setTransform(transform);
        getTransform().scale(3);
        getTransform().setRotation(Math.toDegrees(Math.atan2(-direction.y, direction.x)) + 90);
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
        Vector2 velocity = direction.scale(speed);
        Vector2 deltaMove = velocity.scale(deltaTime);

        getTransform().translate(deltaMove);
    }

}
