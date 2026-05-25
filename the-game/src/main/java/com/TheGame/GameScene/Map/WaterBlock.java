package com.TheGame.GameScene.Map;

import com.PortakalMini.Types.*;
import com.TheGame.GameAssets;
import com.PortakalMini.Asset.Image.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Animation.*;

import java.util.List;

public class WaterBlock extends Block {
    public List<Sprite> water_sprites;

    private AnimationComponent animationComponent;
    private AnimationClip waterAnimationClip;

    public WaterBlock(Vector2 tilePos, Transform transform) {
        super(BlockType.WATER, tilePos, transform);

        water_sprites = GameAssets.gameAtlas.getSpritePackageWidthNames(BlockType.WATER.getSpriteNameList());

        waterAnimationClip = new AnimationClip(
            "idle",
            List2Frames.convert(water_sprites, 0.2),
            true
        );
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        super.Start();
        
        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        animationComponent.addClip(waterAnimationClip);
        animationComponent.play("idle");
    }
}
