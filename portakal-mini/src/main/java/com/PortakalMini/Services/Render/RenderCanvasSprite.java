package com.PortakalMini.Services.Render;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;

public class RenderCanvasSprite extends RenderJob {
    private final Sprite sprite;
    private final Vector2 position;
    private final double scale;
    private final double rotation;
    private final Vector2 pivot;

    public RenderCanvasSprite(
        int id,
        Sprite sprite,
        Vector2 position,
        double scale,
        int layer,
        double rotation,
        Vector2 pivot
    ) {
        super(id, layer, null);
        this.sprite = sprite;
        this.position = new Vector2(position);
        this.scale = scale;
        this.rotation = rotation;
        this.pivot = new Vector2(pivot);
    }

    @Override
    public void render(GraphicsController graphics, Camera2D camera2D) {
        if (sprite == null || !sprite.isVisible() || scale <= 0) {
            return;
        }

        int drawX = (int)Math.round(position.x - sprite.getWidth() * scale * pivot.x);
        int drawY = (int)Math.round(position.y - sprite.getHeight() * scale * pivot.y);

        graphics.drawSprite(sprite, drawX, drawY, scale, rotation);
    }
}
