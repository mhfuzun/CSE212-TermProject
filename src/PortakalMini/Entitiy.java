package src.PortakalMini;

import src.PortakalMini.Types.Transform;

public class Entitiy {
    private final int ID;
    private String name;
    private boolean active;
    private Transform transform;

    public Entitiy(int id, String name) {
        this.ID = id;
        this.name = name;
        this.active = true;
        this.transform = new Transform();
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

    public void setActive(boolean active) {
        this.active = active;
    }

    public Transform getTransform() {
        return transform;
    }

    public void setTransform(Transform transform) {
        this.transform = transform;
    }
}
