package com.PortakalMini.Components;

import com.PortakalMini.Services.Camera2D;

public class CameraComponent extends Component {
    // 1 world unit kaç pixel?
    private double pixelsPerUnit = 64.0;

    // Kamera zoom'u. 1.0 normal, 2.0 yakın, 0.5 uzak.
    private double zoom = 1.0;

    // Sabit sanal çözünürlük kullanmak için.
    private int virtualWidth = 800;
    private int virtualHeight = 450;

    // Kamera hangi layer'ları görebilir?
    private int layerMask = ~0;

    // Aynı sahnede birden fazla kamera varsa seçim için.
    private int priority = 0;

    public CameraComponent() {
        super();
    }

    public double getPixelsPerUnit() {
        return pixelsPerUnit * zoom;
    }

    public int getVirtualWidth() {
        return virtualWidth;
    }

    public int getVirtualHeight() {
        return virtualHeight;
    }

    public int getLayerMask() {
        return layerMask;
    }

    public int getPriority() {
        return priority;
    }

    public boolean candUrenderThis(int layer) {
        int layerBit = 1 << layer;
        return (layerMask & layerBit) != 0;
    }

    public Camera2D getCamera2D() {
        return new Camera2D(
            getOwner().getTransform().position, 
            getOwner().getTransform().rotation, 
            getPixelsPerUnit());
    }
}
