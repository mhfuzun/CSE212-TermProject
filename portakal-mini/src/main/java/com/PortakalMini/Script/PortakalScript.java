package com.PortakalMini.Script;

import com.PortakalMini.Entity;
import com.PortakalMini.Window.InputController;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Components.Component;
import com.PortakalMini.Components.ScriptComponent;


public abstract class PortakalScript {
    private Entity owner;
    private InputController inputController;

    public PortakalScript() {
        this.owner = null;
        this.inputController = null;
    }

    public abstract void Start();
    public abstract void Update(double deltaTime);

    public void setOwner(Entity owner) {
        this.owner = owner;

        if (owner == null || owner.getScene() == null || owner.getScene().getPortakal() == null) {
            this.inputController = null;
            return;
        }

        this.inputController = owner.getScene().getPortakal().getInput();
    }

    public Entity Self() {
        return owner;
    }

    // helpers
    /////////////////////////////////////////////////
    public boolean isKeyDown(int keycode) {
        if (inputController == null) throw new NullPointerException("InputController is null");
        return inputController.isKeyDown(keycode);
    }

    public boolean isKeyPressed(int keycode) {
        if (inputController == null) throw new NullPointerException("InputController is null");
        return inputController.isKeyPressed(keycode);
    }

    public boolean isKeyReleased(int keycode) {
        if (inputController == null) throw new NullPointerException("InputController is null");
        return inputController.isKeyReleased(keycode);
    }

    /////////////////////////////////////////////////
    public void setTransform(Transform transform) {
        if (owner == null) throw new NullPointerException("Owner is null");
        owner.setTransform(transform);
    }

    public Transform getTransform() {
        if (owner == null) throw new NullPointerException("Owner is null");
        return owner.getTransform();
    }

    public <T extends PortakalScript> ScriptComponent<T> addScript(T script) {
        if (owner == null) throw new NullPointerException("Owner is null");
        return owner.addScript(script);
    }

    public <T extends Component> T addComponent(T component) {
        if (owner == null) {
            throw new IllegalStateException("Owner is null");
        }

        owner.addComponent(component);
        return component;
    }

    public void removeComponent(Component component) {
        owner.removeComponent(component);
    }

    public <T extends Component> T getComponent(Class<T> componentClass) {
        return owner.getComponent(componentClass);
    }

    public <T extends PortakalScript> Entity InstanceFromScript(int id, String name, T script) {
        if (owner == null) throw new NullPointerException("Owner is null");
        Entity entity = owner.getScene().newEntity(id, name);
        entity.addScript(script);
        return entity;
    }

    public Entity Instance(int id, String name) {
        if (owner == null) throw new NullPointerException("Owner is null");
        return owner.getScene().newEntity(id, name);
    }

    public void Destroy(Entity entity) {
        if (entity != null) {
            entity.delete();
        }
    }
}
