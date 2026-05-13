package src.PortakalMini.Components;

import src.PortakalMini.Entitiy;

public abstract class Component {
    private boolean enable;
    private Entity entity;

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
}
