package com.TheGame;

import java.awt.Color;
import java.io.IOException;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Line;
import javax.sound.sampled.Mixer;

import com.PortakalMini.*;
import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Scene.SolidColorBackground;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Window.SwingBackend.SwingWindowController;
import com.TheGame.Canvas.CanvasManager;
import com.TheGame.Map.*;
import com.TheGame.SoundManager.SoundManager;

public class Main {
    private static final MapData SELECTED_STAGE = MapData.STAGE_THREE;

    public static SoundManager soundManager;

    public static void main(String[] args) {
        System.out.println("The Game v0.1");

        int windowWidth = 1000;
        int windowHeight = 800;

        PortakalMini portakal = new PortakalMini(new SwingWindowController());

        portakal.createWindow("Portakal Mini Demo", windowWidth, windowHeight);

        AssetManager assets = portakal.getAssetManager();

        SpriteAtlas battleCityAtlas = null;

        try {
            battleCityAtlas = assets.loadAtlas("assets/Battle City - Miscellaneous - General Sprites.json");
        } catch (IOException e) {
            System.err.println("Error loading atlas: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            if (
                battleCityAtlas == null
            ) {
                System.exit(-1);
            }
        }

        SoundManager.loadSounds();

        // assets.printAllAssets();

        GameAssets.setGameAtlas(battleCityAtlas);

        Scene gameScene = new Scene();
        portakal.addScene(gameScene);
        portakal.setCurrentScene(gameScene);

        // menuScene, scoreScene

        Entity mapManagerEntity = gameScene.newEntity(0, "map_manager");
        MapManager mapManager = new MapManager(SELECTED_STAGE, 2);
        mapManagerEntity.addScript(mapManager);

        Entity mainCamera = gameScene.newEntity(1, "main_camera");
        mainCamera.setTransform(new Transform());
        CameraComponent cameraComponent = new CameraComponent();
        cameraComponent.setVirtualSize(windowWidth, windowHeight);
        mainCamera.addComponent(cameraComponent);

        Entity eCanvas = gameScene.newEntity(3, "canvas");
        CanvasManager canvasManger = new CanvasManager();
        eCanvas.addComponent(canvasManger.getCanvasComponent());
        canvasManger.startLayout();
        mapManager.setCanvasManager(canvasManger);

        gameScene.setBackground(new SolidColorBackground(new Color(38.8f/256, 38.8f/256, 38.8f/256)));

        portakal.start();
    }
}
