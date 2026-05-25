package com.PortakalMini.Scene;

import com.PortakalMini.*;
import com.PortakalMini.Components.Component;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.RendererComponent;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Components.RigidbodyComponent;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Services.SpriteRendererService;
import com.PortakalMini.Services.CameraService;
import com.PortakalMini.Services.CanvasService;
import com.PortakalMini.Services.ScriptService;
import com.PortakalMini.Services.AnimationService;
import com.PortakalMini.Services.Physics.ColliderService;
import com.PortakalMini.Services.Physics.RigidbodyService;
import com.PortakalMini.Services.Render.RenderExecuter;
import com.PortakalMini.Services.Render.RenderRectangle;
import com.PortakalMini.Types.Vector2;

import java.awt.Color;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

public class Scene {
    private final String name;
    private PortakalMini portakal;

    private List<Entity> entities;
    private List<Entity> destroyQueue;

    private SpriteRendererService spriteRendererService;
    private CameraService cameraService;
    private ScriptService scriptService;
    private AnimationService animationService;
    private ColliderService colliderService;
    private RigidbodyService rigidbodyService;
    private CanvasService canvasService;

    private SceneBackground background;
    private Vector2 windowSizes = new Vector2();
    private boolean started;

    public Scene(String name) {
        this.name = name;
        this.started = false;

        background = new SolidColorBackground();

        entities = new ArrayList<Entity>();
        destroyQueue = new ArrayList<Entity>();
        
        spriteRendererService = new SpriteRendererService(this);
        cameraService = new CameraService(this);
        scriptService = new ScriptService(this);
        animationService = new AnimationService(this);
        colliderService = new ColliderService(this);
        rigidbodyService = new RigidbodyService(this);
        canvasService = new CanvasService(this);

        colliderService.setRigidbodyService(rigidbodyService);
    }

    public void Start() {
        if (started) {
            return;
        }

        started = true;
        spriteRendererService.Start();
        cameraService.Start();
        scriptService.Start();
        animationService.Start();
        rigidbodyService.Start();
        colliderService.Start();
    }

    public void Update(double deltaTime) {
        executeDestroyQueue();
        
        // frame update
        cameraService.Update(deltaTime);
        spriteRendererService.Update(deltaTime);
        animationService.Update(deltaTime);
        rigidbodyService.Update(deltaTime);
        colliderService.Update(deltaTime);
        rigidbodyService.completeCollisionJobs();
        scriptService.Update(deltaTime);
        canvasService.Update(deltaTime);
    }

    public void render(GraphicsController graphics) {
        List<CameraComponent> cameras = cameraService.getAllCameras();
        int viewportWidth = graphics.getWidth();
        int viewportHeight = graphics.getHeight();

        windowSizes = new Vector2(viewportWidth, viewportHeight);

        if (cameras.isEmpty())
            graphics.drawText("no camera!", 0, 0);

        background.render(graphics);

        CameraComponent canvasCamera = null;

        for (CameraComponent camera : cameras)
            if (camera.isEnable()) {
                canvasCamera = camera;

                RenderExecuter renderExecuter = new RenderExecuter();

                spriteRendererService.getRenderList(renderExecuter);

                // debug amaçlı collider render işlemi
                if (PortakalSettings.DEBUG) {
                    for (Rectangle2D.Double r : colliderService.getRenderItems()) {
                        renderExecuter.addJob(
                            new RenderRectangle(
                                0,
                                new Vector2(r.getX(), r.getY()), 
                                r.getWidth(), 
                                r.getHeight(), 
                                false,
                                Color.GREEN
                            )
                        );
                    }
                }

                graphics.beginVirtualSpace(camera.getVirtualWidth(), camera.getVirtualHeight());
                try {
                    renderExecuter.renderAll(graphics, camera, graphics.getWidth(), graphics.getHeight());
                } finally {
                    graphics.endVirtualSpace();
                }
            }

        if (canvasCamera != null) {
            graphics.beginVirtualSpace(canvasCamera.getVirtualWidth(), canvasCamera.getVirtualHeight());
            try {
                windowSizes = new Vector2(graphics.getWidth(), graphics.getHeight());

                RenderExecuter canvasRenderExecuter = new RenderExecuter();
                canvasService.getRenderList(canvasRenderExecuter);
                canvasRenderExecuter.renderAll(graphics, graphics.getWidth(), graphics.getHeight(), 1);
            } finally {
                windowSizes = new Vector2(viewportWidth, viewportHeight);
                graphics.endVirtualSpace();
            }
        } else {
            RenderExecuter canvasRenderExecuter = new RenderExecuter();
            canvasService.getRenderList(canvasRenderExecuter);
            canvasRenderExecuter.renderAll(graphics, viewportWidth, viewportHeight, 1);
        }
    }

    public String getName() {
        return name;
    }

    public boolean isStarted() {
        return started;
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

        if (!destroyQueue.contains(entity)) {
            destroyQueue.add(entity);
        }
    }

    private void executeDestroyQueue() {
        List<Entity> pendingDestroy = new ArrayList<>(destroyQueue);
        destroyQueue.clear();

        for (Entity entity : pendingDestroy) {
            entities.remove(entity);
            unregisterEntityComponents(entity);
            entity.setScene(null);
            entity.delete();
        }
    }

    public void registerComponent(Component component) {
        if (component instanceof RendererComponent renderer) {
            spriteRendererService.addRenderObject(renderer);
        } else if (component instanceof CameraComponent camera) {
            cameraService.addCamera(camera);
        } else if (component instanceof ScriptComponent script) {
            scriptService.addScript(script);
        } else if (component instanceof AnimationComponent animation) {
            animationService.addAnimation(animation);
        } else if (component instanceof RigidbodyComponent rigidbody) {
            rigidbodyService.addRigidbody(rigidbody);
        } else if (component instanceof ColliderComponent<?> collider) {
            colliderService.addCollider(collider);
        } else if (component instanceof CanvasComponent canvas) {
            canvasService.add(canvas);
        }
    }

    public void unregisterComponent(Component component) {
        if (component instanceof RendererComponent renderer) {
            spriteRendererService.removeRenderObject(renderer);
        } else if (component instanceof CameraComponent camera) {
            cameraService.removeCamera(camera);
        } else if (component instanceof ScriptComponent script) {
            scriptService.removeScript(script);
        } else if (component instanceof AnimationComponent animation) {
            animationService.removeAnimation(animation);
        } else if (component instanceof RigidbodyComponent rigidbody) {
            rigidbodyService.removeRigidbody(rigidbody);
        } else if (component instanceof ColliderComponent<?> collider) {
            colliderService.removeCollider(collider);
        } else if (component instanceof CanvasComponent canvas) {
            canvasService.remove(canvas);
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

    public Vector2 getWindowSize() {
        return windowSizes;
    }
}
