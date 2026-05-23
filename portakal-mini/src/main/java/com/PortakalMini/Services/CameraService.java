package com.PortakalMini.Services;

import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Scene.Scene;

import java.util.List;

public class CameraService extends Service<CameraComponent> {

    public CameraService(Scene scene) {
        super(scene);
    }

    public void addCamera(CameraComponent camera) {
        add(camera);
    }

    public void removeCamera(CameraComponent camera) {
        remove(camera);
    }

    public CameraComponent getPrimaryCamera() {
        List<CameraComponent> cameras = getComponents();

        if (cameras.isEmpty()) {
            return null;
        }

        return cameras.get(cameras.size() - 1);
    }

    public List<CameraComponent> getAllCameras() {
        return getComponents();
    }

    @Override
    protected void onComponentAdded(CameraComponent camera) {
        sortComponents((c1, c2) -> Integer.compare(c1.getPriority(), c2.getPriority()));
    }
}
