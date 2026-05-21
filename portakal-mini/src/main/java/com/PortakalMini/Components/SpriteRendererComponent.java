package com.PortakalMini.Components;

import com.PortakalMini.Types.*;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Services.SpriteRendererService;

public class SpriteRendererComponent extends Component implements Comparable<SpriteRendererComponent> {
    private Sprite sprite;
    private boolean active;
    // üst sol köşeye olan uzaklığın toplam width ve height ile oranı.
    // (0.5, 0.5) tam ortaya denk gelir.
    private Vector2 pivot; 

    public int layer = 0;
    private SpriteRendererService service;

    public SpriteRendererComponent() {
        super();
        this.active = true;
        // this.pivot = new Vector2(0.5f, 0.5f);
        this.pivot = new Vector2(0.0f, 0.0f);
    }

    public SpriteRendererComponent(Sprite sprite) {
        super();
        this.sprite = sprite;
        this.active = true;
        this.pivot = new Vector2(0.5f, 0.5f);
    }

    @Override
    public int compareTo(SpriteRendererComponent other) {
        return Integer.compare(layer, other.layer);
    }

    public void setService(SpriteRendererService service) {
        this.service = service;
    }

    public SpriteRendererService getService() {
        return service;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public int getLayer() {
        return layer;
    }

    public void setLayer(int layer) {
        if (service == null) throw new IllegalStateException("SpriteRendererService is null");
        service.setChangeLayerListAsTrue();
        this.layer = layer;
    }

    public Vector2 getPivot() {
        return pivot;
    }

    public void setPivot(Vector2 pivot) {
        this.pivot = pivot;
    }
}
