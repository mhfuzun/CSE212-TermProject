package com.TheGame.Constructor;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

import com.TheGame.GameAssets;
import com.TheGame.GameScene.Map.BlockType;

public class Block extends PortakalScript {
    private final BlockType type;
    private final Transform transform;
    private final Sprite sprite;

    public Block(BlockType type, Transform transform) {
        super();
        this.type = type;
        this.transform = transform;
        this.sprite = GameAssets.gameAtlas.getSpriteWidthName(type.getSpriteName());
    }

    @Override
    public void Start() {
        setTransform(transform);
        getTransform().scale(3);

        SpriteRendererComponent spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);
        spriteRenderer.setLayer(type.getLayer());
        spriteRenderer.setPivot(new Vector2(0.0f, 0.0f));
    }

    @Override
    public void Update(double deltaTime) {
    }
}
