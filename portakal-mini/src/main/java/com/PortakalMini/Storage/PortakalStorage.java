package com.PortakalMini.Storage;

public abstract class PortakalStorage {
    public String path;

    protected PortakalStorage() {
    }

    public PortakalStorage(String path) {
        this.path = path;
    }

    public void save() {
        save(path);
    }

    public void load() {
        load(path);
    }

    public boolean exists() {
        return PortakalStoreManager.exists(path);
    }

    public void save(String path) {
        PortakalStoreManager.save(this, path);
    }

    public void load(String path) {
        PortakalStoreManager.loadInto(this, path);
    }
}
