package com.TheGame;

import java.io.IOException;

import com.PortakalMini.*;
import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.SwingBackend.SwingWindowController;
import com.TheGame.GameManager.GameManager;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.Storage.GameStorage;

public class Main {
    public static SoundManager soundManager;
    private static GameManager gameManager;
    public static GameStorage gameStorage;

    private static int windowWidth = 1000;
    private static int windowHeight = 800;

    public static void main(String[] args) {
        System.out.println("The Game v0.1");

        PortakalMini portakal = new PortakalMini(new SwingWindowController());

        portakal.createWindow("Portakal Mini Demo", windowWidth, windowHeight);

        AssetManager assets = portakal.getAssetManager();

        SpriteAtlas battleCityAtlas = null;
        SpriteAtlas battleCityAtlas2 = null;
        SpriteAtlas gameBurgerBtn = null;
        SpriteAtlas mainScene_leftSprite = null;
        SpriteAtlas mainScene_rightSprite = null;

        try {
            battleCityAtlas = assets.loadAtlas("assets/Battle City - Miscellaneous - General Sprites.json");
            battleCityAtlas2 = assets.loadAtlas("assets/Battle City - Miscellaneous - Miscellaneous.json");
            gameBurgerBtn = assets.loadImage("assets/menu-button-of-three-horizontal-lines-svgrepo-com.png");
            mainScene_leftSprite = assets.loadImage("assets/left_side_png.png");
            mainScene_rightSprite = assets.loadImage("assets/right_side_png.png");
        } catch (IOException e) {
            System.err.println("Error loading atlas: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            if (
                battleCityAtlas == null
                || battleCityAtlas2 == null
                || gameBurgerBtn == null
                || mainScene_leftSprite == null
                || mainScene_rightSprite == null
            ) {
                System.exit(-1);
            }
        }

        SoundManager.loadSounds();
        GameAssets.setGameAtlas(battleCityAtlas);
        GameAssets.setGameAtlas2(battleCityAtlas2);
        GameAssets.setGameMenuBurgerBtn(gameBurgerBtn);
        GameAssets.setmainScene_leftSprite(mainScene_leftSprite);
        GameAssets.setmainScene_rightSprite(mainScene_rightSprite);
        
        gameStorage = new GameStorage("data/gameSaves.json");
        if (!gameStorage.exists()) {
            gameStorage.save();
        }
        gameStorage.load();
        gameStorage.exportScoresCsv();

        gameManager = new GameManager(portakal);
        gameManager.setWindowDimensions(new Vector2(windowWidth, windowHeight));

        portakal.start();
    }
}
