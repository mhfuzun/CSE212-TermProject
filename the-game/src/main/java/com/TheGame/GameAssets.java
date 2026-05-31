package com.TheGame;

import com.PortakalMini.Asset.Image.SpriteAtlas;

import com.TheGame.SoundManager.SoundManager;

public class GameAssets {
    public static SoundManager soundManager;
    public static SpriteAtlas gameAtlas;
    public static SpriteAtlas gameAtlas2;
    public static SpriteAtlas burgerBtn;
    public static SpriteAtlas mainScene_leftSprite;
    public static SpriteAtlas mainScene_rightSprite;

    public static void setSoundManager(SoundManager _soundManager) {
        soundManager = _soundManager;
    }

    public static void setGameAtlas(SpriteAtlas atlas) {
        gameAtlas = atlas;
    }

    public static void setGameAtlas2(SpriteAtlas atlas) {
        gameAtlas2 = atlas;
    }

    public static void setGameMenuBurgerBtn(SpriteAtlas atlas) {
        burgerBtn = atlas;
    }

    public static void setmainScene_leftSprite(SpriteAtlas atlas) {
        mainScene_leftSprite = atlas;
    }

    public static void setmainScene_rightSprite(SpriteAtlas atlas) {
        mainScene_rightSprite = atlas;
    }
}
