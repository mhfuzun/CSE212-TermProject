package com.TheGame.GameScene.Map;

import com.TheGame.GameAssets;
import com.TheGame.GameScene.Types.Damage;
import com.TheGame.GameScene.Types.DamageType;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.PortakalMini.Types.*;
import com.PortakalMini.Asset.Image.*;

public class Bird extends Block {
    private Sprite defeatedSprite;

    public Bird(Vector2 tilePos, Transform transform) {
        super(BlockType.BIRD, tilePos, transform);
        this.defeatedSprite = GameAssets.gameAtlas.getSpritePackageWidthNames(BlockType.BIRD.getSpriteNameList()).get(1);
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

    @Override
    public void getDamage(Damage damage) {
        if (damage.getType() == DamageType.BULLET) {
            SoundManager.playSound(SoundType.BASEDOWN);
            defeat();

            if (getMapManager() != null) {
                getMapManager().finishStage(false);
            }
        }
    }

}
