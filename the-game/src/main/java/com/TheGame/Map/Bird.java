package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Bird extends Block {
    private Sprite idleSprite;
    private Sprite defeatedSprite;

    public Bird(Sprite idleSprite, Sprite defeatedSprite, Transform transform) {
        super(BlockType.BIRD, idleSprite, transform);
        this.idleSprite = idleSprite;
        this.defeatedSprite = defeatedSprite;
    }

    public void defeat() {
        spriteRenderer.setSprite(defeatedSprite);
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        super.Start();
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
    }

}
