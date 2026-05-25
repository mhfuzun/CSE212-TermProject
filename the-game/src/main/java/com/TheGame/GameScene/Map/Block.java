package com.TheGame.GameScene.Map;

import com.TheGame.GameAssets;
import com.TheGame.GameScene.Types.Damage;
import com.TheGame.GameScene.Types.DamageType;
import com.TheGame.GameScene.Types.GameEntity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Block extends PortakalScript implements GameEntity {
    protected MapManager mapManager;

    private BlockType type;
    private Sprite sprite;
    private double health;
    private Vector2 tilePos;
    private Transform transform;

    protected SpriteRendererComponent spriteRenderer;
    protected ColliderComponent<Collisions> colliderComponent;

    public Block(BlockType type, Vector2 tilePos, Transform transform) {
        super();
        this.type = type;
        this.tilePos = tilePos;
        this.transform = transform;
        
        this.sprite = GameAssets.gameAtlas.getSpriteWidthName(type.getSpriteName());
        this.health = type.getHealth();
    }

    public void setMapManager(MapManager mapManager) {
        this.mapManager = mapManager;
    }

    protected MapManager getMapManager() {
        return mapManager;
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);
        spriteRenderer.setLayer(type.getLayer());
        setTransform(transform);
        getTransform().scale(3);

        if (type.isSolid()) {
            colliderComponent = addComponent(new ColliderComponent<>(true, false));
            colliderComponent.addRectangle(
                0.0f,
                0.0f,
                0.125f * type.getBlockSize(),
                0.125f * type.getBlockSize()
            );
        }
    }

    @Override
    public void Update(double deltaTime) {
        // Block update logic
    }

    private void applyDamage(double damage) {
        health -= damage;
        if (health <= 0) {
            mapManager.removeBlock(tilePos);
            Destroy(Self());
        }
    }

    @Override
    public void getDamage(Damage damage) {
        if (damage.getType() == DamageType.BULLET) {
            if (type.isBreakable() && type != BlockType.BIRD)
                applyDamage(damage.getDamage());
        }
    }

    public BlockType getType() {
        return type;
    }

    public Vector2 getTilePos() {
        return tilePos;
    }

    public void DestroyFromMapManager() {
        if (mapManager != null) {
            mapManager.removeBlock(tilePos);
        }
        Destroy(Self());
    }
}
