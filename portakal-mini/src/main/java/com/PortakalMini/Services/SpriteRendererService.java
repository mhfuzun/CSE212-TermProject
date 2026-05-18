package com.PortakalMini.Services;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;

public class SpriteRendererService extends Service<SpriteRendererComponent> {
    private int viewportWidth;
    private int viewportHeight;

    public void setViewportSize(int width, int height) {
        this.viewportWidth = width;
        this.viewportHeight = height;
    }

    public void addRenderObject(SpriteRendererComponent sprite) {
        add(sprite);
    }

    public void removeRenderObject(SpriteRendererComponent spriteRenderer) {
        remove(spriteRenderer);
    }

    public void render(GraphicsController graphics, CameraComponent camera) {
        applyPendingChanges();
        beginIteration();

        Camera2D camera2D = camera.getCamera2D();

        for (SpriteRendererComponent spriteRenderer : getComponents()) {
            if (isPendingRemove(spriteRenderer)) {
                continue;
            }

            if (spriteRenderer.getOwner() == null) {
                remove(spriteRenderer);
                continue;
            }

            Sprite sprite = spriteRenderer.getSprite();

            if (sprite == null || !sprite.isVisible()) {
                continue;
            }

            if (camera.candUrenderThis(spriteRenderer.layer) && spriteRenderer.isEnable()) {
                Transform transform = spriteRenderer.getOwner().getTransform();
                Vector2 screenPos = camera2D.worldToScreen(
                    transform.getPosition(),
                    viewportWidth,
                    viewportHeight
                );

                graphics.drawSprite(
                    sprite,
                    (int) screenPos.x,
                    (int) screenPos.y,
                    (int) transform.getScale().x,
                    transform.getRotation()
                );
            }
        }

        finishIteration();
    }
}
