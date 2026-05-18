package com.TheGame.Objects;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Bird extends PortakalScript {
    private Transform transform;
    
    private Sprite idleSprite;
    private Sprite defeatedSprite;
    private SpriteRendererComponent spriteRenderer;

    public Bird(Transform transform, Sprite idleSprite, Sprite defeatedSprite) {
        super();
        this.transform = transform;
        this.idleSprite = idleSprite;
        this.defeatedSprite = defeatedSprite;
    }

    public void defeat() {
        spriteRenderer.setSprite(defeatedSprite);
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        setTransform(transform);
        getTransform().scale(3);

        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(idleSprite);
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
    }

}
