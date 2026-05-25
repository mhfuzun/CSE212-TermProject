package com.TheGame.GameScene.Map;

import com.PortakalMini.Types.*;
import com.TheGame.GameScene.Types.Damage;
import com.TheGame.GameScene.Types.GameEntity;
import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Script.PortakalScript;

public class SideWall extends PortakalScript implements GameEntity {
    private final double BLOCK_SIZE = 0.125f;

    private final Transform transform;
    private final Vector2 directionAndSize;

    public SideWall(Transform transform, Vector2 directionAndSize) {
        super();

        this.transform = transform;
        this.directionAndSize = directionAndSize;
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        setTransform(transform);
        getTransform().scale(3);

        ColliderComponent<?> colliderComponent = addComponent(new ColliderComponent<>(true, false));
        colliderComponent.addRectangle(
            (directionAndSize.x < 0) ? (BLOCK_SIZE*directionAndSize.x) : 0.0f,
            (directionAndSize.y < 0) ? (-BLOCK_SIZE*directionAndSize.y) : 0.0f,
            Math.abs(BLOCK_SIZE*directionAndSize.x),
            Math.abs(BLOCK_SIZE*directionAndSize.y)
        );
    }

    @Override
    public void Update(double deltaTime) {
        // Block update logic
    }

    @Override
    public void getDamage(Damage damage) {
        
    }
}
