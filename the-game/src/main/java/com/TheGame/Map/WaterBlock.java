package com.TheGame.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Asset.Image.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Animation.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class WaterBlock extends Block {
    public List<Sprite> water_sprites;

    private AnimationComponent animationComponent;
    private AnimationClip waterAnimationClip;


    public WaterBlock(List<Sprite> water_sprites, Transform transform) {
        super(BlockType.WATER, water_sprites.get(0), transform);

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
