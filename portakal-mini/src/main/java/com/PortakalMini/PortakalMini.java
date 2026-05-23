package com.PortakalMini;

import java.util.List;
import java.util.ArrayList;

import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Window.InputController;
import com.PortakalMini.Window.WindowController;


public class PortakalMini {
    private final WindowController windowController;
    private final AssetManager assetManager;
    
    private Scene currentScene;
    private List<Scene> scenes;

    private boolean running;

    public PortakalMini(WindowController windowController) {
        this.windowController = windowController;
        this.assetManager = new AssetManager();

        scenes = new ArrayList<Scene>();

        this.windowController.setEngine(this);
    }

    public void createWindow(String title, int width, int height) {
        windowController.create(title, width, height);
    }

    public AssetManager getAssetManager() {
        return assetManager;
    }

    public InputController getInput() {
        return windowController.getInputController();
    }

    public void start() {
        running = true;
        currentScene.Start();
        windowController.start();
    }

    public void stop() {
        running = false;
    }

    public void update(double deltaTime) {
        if (!running) return;
        if (currentScene == null) return;
        
        currentScene.Update(deltaTime);
    }

    public void render(GraphicsController graphics) {
        if (currentScene == null) {
            graphics.drawText("no scene!", 0, 0);
            return;
        }

        currentScene.render(graphics);
    }

    public void addScene(Scene scene) {
        scenes.add(scene);
        scene.setPortakal(this);
    }

    public void removeScene(Scene scene) {
        scenes.remove(scene);
        scene.setPortakal(null);
    }

    public void setCurrentScene(Scene scene) {
        currentScene = scene;
    }

    public Scene getCurrentScene() {
        return currentScene;
    }

    public Vector2 getWindowSize() {
        return new Vector2(windowController.getWidth(), windowController.getHeight());
    }
}
