package com.PortakalMini;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import com.PortakalMini.Components.Component;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Script.PortakalScript;

public class Entity {
    private final int ID;
    private String name;
    private boolean active;
    private boolean deleted;
    private Transform transform;
    private Scene scene;
    private Entity parent;

    private List<Component> components;
    private List<Entity> children;

    // constructors
    public Entity(int id, String name) {
        this.ID = id;
        this.name = name;
        this.active = true;
        this.deleted = false;
        this.transform = new Transform();
        this.scene = null;
        this.parent = null;

        this.components = new ArrayList<>();
        this.children = new ArrayList<>();
    }

    // getters && setters
    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Transform getTransform() {
        return transform;
    }

    public void setTransform(Transform transform) {
        this.transform = transform;
    }

    public List<Component> getComponents() {
        return Collections.unmodifiableList(components);
    }

    public List<PortakalScript> getScripts() {
        List<PortakalScript> scripts = new ArrayList<>();

        for (Component component : components) {
            if (component instanceof ScriptComponent) {
                scripts.add(((ScriptComponent<?>) component).getScript());
            }
        }

        return scripts;
    }

    public void setComponents(List<Component> components) {
        if (components == null) {
            throw new IllegalArgumentException("Components cannot be null");
        }

        for (Component component : new ArrayList<>(this.components)) {
            removeComponent(component);
        }

        for (Component component : components) {
            addComponent(component);
        }
    }

    // methods
    public <T extends PortakalScript> ScriptComponent<T> addScript(T script) {
        if (script == null) {
            throw new IllegalArgumentException("Script cannot be null");
        }

        ScriptComponent<T> scriptComponent = new ScriptComponent<>();
        scriptComponent.setScript(script);
        addComponent(scriptComponent);

        return scriptComponent;
    }

    public void addComponent(Component component) {
        if (deleted) {
            throw new IllegalStateException("Cannot add component to a deleted entity");
        }

        if (component == null) {
            throw new IllegalArgumentException("Component cannot be null");
        }

        if (components.contains(component)) {
            return;
        }

        Entity currentOwner = component.getOwner();
        if (currentOwner != null && currentOwner != this) {
            currentOwner.removeComponent(component);
        }

        components.add(component);
        component.setOwner(this);

        if (scene != null) {
            scene.registerComponent(component);
        }
    }

    public void removeComponent(Component component) {
        if (!components.remove(component)) {
            return;
        }

        if (scene != null) {
            scene.unregisterComponent(component);
        }

        component.setOwner(null);
    }

    public <T extends Component> T getComponent(Class<T> componentClass) {
        for (Component component : components) {
            if (componentClass.isInstance(component)) {
                return componentClass.cast(component);
            }
        }
        return null;
    }

    public List<Entity> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public void setChildren(List<Entity> children) {
        if (children == null) {
            throw new IllegalArgumentException("Children cannot be null");
        }

        for (Entity child : new ArrayList<>(this.children)) {
            removeChild(child);
        }

        for (Entity child : children) {
            addChild(child);
        }
    }

    public void addChild(Entity child) {
        if (deleted) {
            throw new IllegalStateException("Cannot add child to a deleted entity");
        }

        if (child == null) {
            throw new IllegalArgumentException("Child cannot be null");
        }

        if (child == this) {
            throw new IllegalArgumentException("Entity cannot be a child of itself");
        }

        if (child.isParentOf(this)) {
            throw new IllegalArgumentException("Circular entity hierarchy is not allowed");
        }

        if (children.contains(child)) {
            return;
        }

        if (child.parent != null) {
            child.parent.removeChild(child);
        }

        child.parent = this;
        children.add(child);

        if (scene != null && child.getScene() != scene) {
            scene.addEntity(child);
        }
    }

    public void removeChild(Entity child) {
        if (children.remove(child)) {
            child.parent = null;
        }
    }

    public Entity getParent() {
        return parent;
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;

        for (Component component : components) {
            component.setOwner(this);
        }
    }

    public void delete() {
        if (deleted) {
            return;
        }

        if (scene != null) {
            scene.deleteEntity(this);
            return;
        }

        destroy();
    }

    private void destroy() {
        if (deleted) {
            return;
        }

        deleted = true;
        active = false;

        for (Entity child : new ArrayList<>(children)) {
            child.delete();
        }
        children.clear();

        for (Component component : new ArrayList<>(components)) {
            removeComponent(component);
        }

        if (parent != null) {
            parent.children.remove(this);
            parent = null;
        }

        scene = null;
    }

    private boolean isParentOf(Entity entity) {
        Entity current = entity.parent;

        while (current != null) {
            if (current == this) {
                return true;
            }

            current = current.parent;
        }

        return false;
    }

    public Transform getWorldTransform() {
        if (parent == null) {
            return getTransform();
        }

        Transform parentWorld = parent.getWorldTransform();
        return Transform.combine(parentWorld, transform);
    }
}
