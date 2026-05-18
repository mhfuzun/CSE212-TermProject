package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Block extends PortakalScript {
    private BlockType type;
    private Sprite sprite;
    private double health;
    private Transform transform;

    protected SpriteRendererComponent spriteRenderer;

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
        setTransform(transform);
        getTransform().scale(3);
    }

    @Override
    public void Update(double deltaTime) {
        // Block update logic
    }
}
