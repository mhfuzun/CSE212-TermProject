package com.PortakalMini.Components.Canvas;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Services.Render.RenderCanvasSprite;
import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasImage extends CanvasObject {
    private Sprite sprite;

    public CanvasImage(Transform transform, Vector2 pivot, Sprite sprite) {
        super(transform, pivot);

        this.sprite = sprite;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public RenderJob getRenderJob() {
        return new RenderCanvasSprite(
            0,
            sprite,
            getTransform().position.multiply(getWindowSize()),
            (int)Math.round(getTransform().getScale().x),
            getLayer(),
            getTransform().rotation,
            getPivot()
        );
    }
}
