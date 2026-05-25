package com.TheGame.GameScene.Tank;

import com.PortakalMini.Components.Animation.*;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Components.AnimationComponent;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class AnimationController {
    private AnimationClip idleClip;
    private AnimationClip moveForwardClip;
    private AnimationClip moveBackwardClip;
    private AnimationClip moveLeftClip;
    private AnimationClip moveRightClip;
    private AnimationClip bornAnimaiton;

    private AnimationComponent animationComponent;

    public AnimationController(AnimationComponent animationComponent) {
        this.idleClip = null;
        this.moveForwardClip = null;
        this.moveBackwardClip = null;
        this.moveLeftClip = null;
        this.moveRightClip = null;
        this.animationComponent = animationComponent;
    }

    public AnimationController() {
        this(null);
    }

    public void buildClips(SpriteAtlas battleCityAtlas, TankType type) {
        buildClips(battleCityAtlas, type, type.getSpriteRow());
    }

    public void buildClips(SpriteAtlas battleCityAtlas, TankType type, int tankRow) {
        String tankColor = type.getSpriteColor();
        double moveFrameDuration = 0.06f;
        double bronFrameDuration = 0.06f;
        
        idleClip = new AnimationClip(
            "idle",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_0"), 0.2)
            )),
            true
        );
        animationComponent.addClip(idleClip);

        moveForwardClip = new AnimationClip(
            "moveForward",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_0"), moveFrameDuration),
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_1"), moveFrameDuration)
            )),
            true
        );

        moveBackwardClip = new AnimationClip(
            "moveBackward",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_4"), moveFrameDuration),
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_5"), moveFrameDuration)
            )),
            true
        );

        moveLeftClip = new AnimationClip(
            "moveLeft",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_2"), moveFrameDuration),
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_3"), moveFrameDuration)
            )),
            true
        );

        moveRightClip = new AnimationClip(
            "moveRight",
            new ArrayList<AnimationFrame>(List.of(
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_6"), moveFrameDuration),
                new AnimationFrame(battleCityAtlas.getSpriteWidthName(tankColor + "_tank_" + tankRow + "_7"), moveFrameDuration)
            )),
            true
        );

        List<Sprite> bornSpriteList = new ArrayList<>();
        List<Sprite> bronSpriteListReversed = new ArrayList<>(
            battleCityAtlas.getSpritePackageWidthGridName("star", 1, 4)
        );
        Collections.reverse(bronSpriteListReversed);
        bornSpriteList.addAll(battleCityAtlas.getSpritePackageWidthGridName("star", 1, 4));
        bornSpriteList.addAll(bronSpriteListReversed);
        bornAnimaiton = new AnimationClip(
            "born", 
            List2Frames.convert(bornSpriteList, bronFrameDuration),
            true
        );

        animationComponent.addClip(moveForwardClip);
        animationComponent.addClip(moveBackwardClip);
        animationComponent.addClip(moveLeftClip);
        animationComponent.addClip(moveRightClip);
        animationComponent.addClip(bornAnimaiton);
    }
}
