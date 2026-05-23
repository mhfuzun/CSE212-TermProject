package com.TheGame;

import com.PortakalMini.Asset.Image.SpriteAtlas;

import com.TheGame.SoundManager.SoundManager;

public class GameAssets {
    public static SoundManager soundManager;
    public static SpriteAtlas gameAtlas;

    public static void setSoundManager(SoundManager _soundManager) {
        soundManager = _soundManager;
    }

    public static void setGameAtlas(SpriteAtlas _gameAtlas) {
        gameAtlas = _gameAtlas;
    }
}
