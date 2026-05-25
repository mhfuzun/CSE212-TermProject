package com.PortakalMini.Components;

import com.PortakalMini.Entity;

public abstract class Component {
    private boolean enable;
    private Entity entity; // component owner

    public Component() {
        this.entity = null;
        this.enable = true;
    }

    public Component(Entity entity) {
        this.entity = entity;
        this.enable = true;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Entity getOwner() {
        return entity;
    }

    public void setOwner(Entity entity) {
        this.entity = entity;
    }

    public void start() {
    }

    public void update(double deltaTime) {
        
    }
}
