package com.PortakalMini.Scene;

import com.PortakalMini.*;
import com.PortakalMini.Components.Component;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Services.SpriteRendererService;
import com.PortakalMini.Services.CameraService;
import com.PortakalMini.Services.ScriptService;
import com.PortakalMini.Services.AnimationService;
import com.PortakalMini.Services.CollisionService;
import com.PortakalMini.Services.Physics.RigidbodyService;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Scene {
    private PortakalMini portakal;

    private List<Entity> entities;
    private List<Entity> destroyQueue;

    private SpriteRendererService spriteRendererService;
    private CameraService cameraService;
    private ScriptService scriptService;
    private AnimationService animationService;
    private CollisionService collisionService;
    private RigidbodyService rigidbodyService;

    private SceneBackground background;

    public Scene() {
        background = new SolidColorBackground();

        entities = new ArrayList<Entity>();
        destroyQueue = new ArrayList<Entity>();
        
        spriteRendererService = new SpriteRendererService();
        cameraService = new CameraService();
        scriptService = new ScriptService();
        animationService = new AnimationService();
        collisionService = new CollisionService();
        rigidbodyService = new RigidbodyService();
        collisionService.setRigidbodyService(rigidbodyService);
    }

    public void Start() {
        spriteRendererService.Start();
        cameraService.Start();
        scriptService.Start();
        animationService.Start();
        rigidbodyService.Start();
        collisionService.Start();
    }

    public void Update(double deltaTime) {
        executeDestroyQueue();
        
        // frame update
        cameraService.Update(deltaTime);
        spriteRendererService.Update(deltaTime);
        animationService.Update(deltaTime);
        rigidbodyService.Update(deltaTime);
        collisionService.Update(deltaTime);
        rigidbodyService.completeCollisionJobs();
        scriptService.Update(deltaTime);
    }

    public void render(GraphicsController graphics) {
        List<CameraComponent> cameras = cameraService.getAllCameras();
        spriteRendererService.setViewportSize(graphics.getWidth(), graphics.getHeight());

        if (cameras.isEmpty())
            graphics.drawText("no camera!", 0, 0);

        background.render(graphics);

        for (CameraComponent camera : cameras)
            if (camera.isEnable()) {
                spriteRendererService.render(graphics, camera);
            }
    }

    public Entity newEntity(int id, String name) {
        Entity entity = new Entity(id, name);
        addEntity(entity);
        return entity;
    }

    public void addEntity(Entity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }

        if (entities.contains(entity)) {
            return;
        }

        Scene currentScene = entity.getScene();
        if (currentScene != null && currentScene != this) {
            currentScene.removeEntity(entity);
        }

        entities.add(entity);
        entity.setScene(this);
        registerEntityComponents(entity);
    }

    public void removeEntity(Entity entity) {
        if (!entities.remove(entity)) {
            return;
        }

        unregisterEntityComponents(entity);
        entity.setScene(null);
    }

    public void deleteEntity(Entity entity) {
        if (entity == null) {
            return;
        }

        if (entity.getScene() != this) {
            return;
        }

        destroyQueue.add(entity);
    }

    private void executeDestroyQueue() {
        Iterator<Entity> it = destroyQueue.iterator();

        while (it.hasNext()) {
            Entity entity = it.next();

            entities.remove(entity);
            unregisterEntityComponents(entity);
            entity.setScene(null);
            entity.delete();
        }

        destroyQueue.clear();
    }

    public void registerComponent(Component component) {
        if (component instanceof SpriteRendererComponent spriteRenderer) {
            spriteRendererService.addRenderObject(spriteRenderer);
        } else if (component instanceof CameraComponent camera) {
            cameraService.addCamera(camera);
        } else if (component instanceof ScriptComponent script) {
            scriptService.addScript(script);
        } else if (component instanceof AnimationComponent animation) {
            animationService.addAnimation(animation);
        } else if (component instanceof RigidbodyComponent rigidbody) {
            rigidbodyService.addRigidbody(rigidbody);
        } else if (component instanceof ColliderComponent<?> collider) {
            collisionService.addCollider(collider);
        }
    }

    public void unregisterComponent(Component component) {
        if (component instanceof SpriteRendererComponent spriteRenderer) {
            spriteRendererService.removeRenderObject(spriteRenderer);
        } else if (component instanceof CameraComponent camera) {
            cameraService.removeCamera(camera);
        } else if (component instanceof ScriptComponent script) {
            scriptService.removeScript(script);
        } else if (component instanceof AnimationComponent animation) {
            animationService.removeAnimation(animation);
        } else if (component instanceof RigidbodyComponent rigidbody) {
            rigidbodyService.removeRigidbody(rigidbody);
        } else if (component instanceof ColliderComponent<?> collider) {
            collisionService.removeCollider(collider);
        }
    }

    private void registerEntityComponents(Entity entity) {
        for (Component component : entity.getComponents()) {
            registerComponent(component);
        }
    }

    private void unregisterEntityComponents(Entity entity) {
        for (Component component : entity.getComponents()) {
            unregisterComponent(component);
        }
    }

    public void setBackground(SceneBackground background) {
        this.background = background;
    }

    public SceneBackground getBackground() {
        return background;
    }

    public void setPortakal(PortakalMini portakal) {
        this.portakal = portakal;
    }

    public PortakalMini getPortakal() {
        return portakal;
    }
}
