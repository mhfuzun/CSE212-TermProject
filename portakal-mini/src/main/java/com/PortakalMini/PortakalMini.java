package com.PortakalMini;

import java.util.Map;
import java.util.HashMap;

import com.PortakalMini.Asset.AssetManager;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Window.InputController;
import com.PortakalMini.Window.WindowOptionPane;
import com.PortakalMini.Window.WindowController;


public class PortakalMini {
    private final WindowController windowController;
    private final AssetManager assetManager;
    private Scene currentScene;
    private Map<String, Scene> scenes;
    
    public static WindowOptionPane optionPane = new WindowOptionPane();

    private boolean running;

    public PortakalMini(WindowController windowController) {
        this.windowController = windowController;
        this.assetManager = new AssetManager();

        scenes = new HashMap<>();

        this.windowController.setEngine(this);
        PortakalMini.optionPane = this.windowController.getOptionPane();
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
        if (scenes.containsKey(scene.getName())) {
            throw new IllegalArgumentException("Scene with name " + scene.getName() + " already exists");
        }
        
        scenes.put(scene.getName(), scene);
        scene.setPortakal(this);
    }

    public void removeScene(Scene scene) {
        scenes.remove(scene.getName());
        scene.setPortakal(null);
    }

    public void setScene(String name, Scene scene) {
        if (!scenes.containsKey(name)) {
            throw new IllegalArgumentException("Scene with name " + name + " did NOT exist!");
        }
        
        scenes.put(name, scene);
        scene.setPortakal(this);
    }

    public Scene getScene(String name) {
        if (!scenes.containsKey(name)) {
            throw new IllegalArgumentException("Scene with name " + name + " did NOT exist!");
        }

        return scenes.get(name);
    }

    public void setCurrentScene(String name) {
        setCurrentScene(getScene(name));
    }

    public void setCurrentScene(Scene scene) {
        currentScene = scene;

        if (running && currentScene != null) {
            currentScene.Start();
        }
    }

    public Scene getCurrentScene() {
        return currentScene;
    }

    public Vector2 getWindowSize() {
        return new Vector2(windowController.getWidth(), windowController.getHeight());
    }

    public void setWindowSize(int width, int height) {
        windowController.setWidth(width);
        windowController.setHeight(height);
    }
}
