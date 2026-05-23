package com.PortakalMini.Components;

import com.PortakalMini.Types.*;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Services.Render.RenderSprite;

public class SpriteRendererComponent extends RendererComponent {
    private Sprite sprite;
    // private boolean active;
    // üst sol köşeye olan uzaklığın toplam width ve height ile oranı.
    // (0.5, 0.5) tam ortaya denk gelir.
    private Vector2 pivot; 

    public SpriteRendererComponent() {
        super();
        // this.active = true;
        // this.pivot = new Vector2(0.5f, 0.5f);
        this.pivot = new Vector2(0.0f, 0.0f);
    }

    public SpriteRendererComponent(Sprite sprite) {
        super();
        this.sprite = sprite;
        // this.active = true;
        this.pivot = new Vector2(0.5f, 0.5f);
    }

    // public boolean isActive() {
    //     return active;
    // }

    // public void setActive(boolean active) {
    //     this.active = active;
    // }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public Vector2 getPivot() {
        return pivot;
    }

    public void setPivot(Vector2 pivot) {
        this.pivot = pivot;
    }

    @Override
    public boolean canRender() {
        return sprite != null && sprite.isVisible();
    }

    @Override
    public RenderJob getRenderJob(Transform transform) {
        return new RenderSprite(
            0,
            sprite,
            transform.getPosition(),
            (int)transform.getScale().x,
            getLayer(),
            transform.getRotation(),
            pivot
        );
    }
}
