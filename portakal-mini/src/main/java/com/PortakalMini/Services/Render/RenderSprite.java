package com.PortakalMini.Services.Render;

import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Window.GraphicsController;

public class RenderSprite extends RenderJob {
    private final Sprite sprite;
    private final Vector2 position;
    private final double rotation;
    private final int scale;
    private final Vector2 pivot;

    public RenderSprite(
        int id, 
        Sprite sprite, 
        Vector2 position,
        int scale, 
        int layer, 
        double rotation,
        Vector2 pivot
    ) {
        super(id, layer, null);
        this.sprite = new Sprite(sprite);
        this.position = new Vector2(position);
        this.rotation = rotation;
        this.scale = scale;
        this.pivot = pivot;
    }

    @Override
    public void render(GraphicsController graphics, Camera2D camera2D) {
        Vector2 screenPos = camera2D.worldToScreen(this.position);
        screenPos.x -= sprite.getWidth() * this.scale * pivot.x;
        screenPos.y -= sprite.getHeight() * this.scale * pivot.y;
        
        graphics.drawSprite(
            sprite, 
            (int) screenPos.x, 
            (int) screenPos.y, 
            scale, 
            rotation
        );
    }

}
