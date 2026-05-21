package com.TheGame;

import java.io.IOException;

import com.PortakalMini.*;
import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Window.SwingBackend.SwingWindowController;
import com.TheGame.Map.*;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.Tank.*;

public class Main {
    public static SoundManager soundManager;

    public static void main(String[] args) {
        System.out.println("The Game v0.1");

        PortakalMini portakal = new PortakalMini(new SwingWindowController());

        portakal.createWindow("Portakal Mini Demo", 1000, 800);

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

        assets.printAllAssets();

        Scene gameScene = new Scene();
        portakal.addScene(gameScene);
        portakal.setCurrentScene(gameScene);

        // menuScene, scoreScene

        Entity mapManagerEntity = gameScene.newEntity(2, "map_manager");
        MapManager mapManager = new MapManager(battleCityAtlas, MapData.STAGE_ONE, 1);
        mapManagerEntity.addScript(mapManager);

        Entity mainCamera = gameScene.newEntity(0, "main_camera");
        mainCamera.setTransform(new Transform());
        mainCamera.addComponent(new CameraComponent());

        portakal.start();
    }
}
