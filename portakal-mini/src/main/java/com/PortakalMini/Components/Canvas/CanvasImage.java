package com.PortakalMini.Components.Canvas;

import java.util.ArrayList;
import java.util.List;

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

    @Override
    public List<RenderJob> getRenderJobs(Transform parentTransform) {
        Transform transform = Transform.combine(parentTransform, getTransform());
        List<RenderJob> jobs = new ArrayList<>();
        jobs.addAll(
            super.getRenderJobs(transform)
        );
        jobs.add(
            new RenderCanvasSprite(
                0,
                sprite,
                transform.position.multiply(getWindowSize()),
                transform.getScale().x,
                getLayer(),
                transform.rotation,
                getPivot()
            )
        );

        return jobs;
    }
}
