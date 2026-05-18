package com.PortakalMini.Components;

import com.PortakalMini.Types.*;

import java.util.Vector;

import com.PortakalMini.Asset.Image.Sprite;

public class SpriteRendererComponent extends Component {
    private Sprite sprite;
    private boolean active;
    private Vector2 pivot;

    public int layer = 0;

    public SpriteRendererComponent() {
        super();
        this.active = true;
        this.pivot = new Vector2();
    }

    public SpriteRendererComponent(Sprite sprite) {
        super();
        this.sprite = sprite;
        this.active = true;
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
        this.layer = layer;
    }

    public Vector2 getPivot() {
        return pivot;
    }

    public void setPivot(Vector2 pivot) {
        this.pivot = pivot;
    }
}
