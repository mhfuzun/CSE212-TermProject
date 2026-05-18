package com.TheGame;

import java.io.IOException;

import com.PortakalMini.*;
import com.PortakalMini.Entity;
import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Window.SwingBackend.SwingWindowController;

import com.TheGame.MainChar.*;
import com.TheGame.Map.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("The Game v0.1");

        PortakalMini portakal = new PortakalMini(new SwingWindowController());

        portakal.createWindow("Portakal Mini Demo", 800, 600);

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

        Scene mainScene = new Scene();
        portakal.addScene(mainScene);
        portakal.setCurrentScene(mainScene);

        Entity mainCamera = mainScene.newEntity(0, "main_camera");
        mainCamera.setTransform(new Transform());
        mainCamera.addComponent(new CameraComponent());

        Entity mainCharEntity = mainScene.newEntity(1, "main_char");
        MainChar mainChar = new MainChar(battleCityAtlas);
        mainCharEntity.addScript(mainChar);

        Entity mapManagerEntity = mainScene.newEntity(2, "map_manager");
        MapManager mapManager = new MapManager(battleCityAtlas);
        mapManagerEntity.addScript(mapManager);

        portakal.start();
    }
}
