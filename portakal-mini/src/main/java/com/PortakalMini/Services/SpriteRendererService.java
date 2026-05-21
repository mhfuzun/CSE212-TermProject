package com.PortakalMini.Services;

import java.util.Comparator;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Components.SpriteRendererComponent;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.GraphicsController;

public class SpriteRendererService extends Service<SpriteRendererComponent> {
    private static class SpriteRendererComparator implements Comparator<SpriteRendererComponent> {
        @Override
        public int compare(SpriteRendererComponent o1, SpriteRendererComponent o2) {
            return Integer.compare(o1.getLayer(), o2.getLayer());
        }
    }

    private int viewportWidth;
    private int viewportHeight;

    private boolean changesInLayerList = false;

    public void setViewportSize(int width, int height) {
        this.viewportWidth = width;
        this.viewportHeight = height;
    }

    public void addRenderObject(SpriteRendererComponent sprite) {
        sprite.setService(this);
        setChangeLayerListAsTrue();
        add(sprite);
    }

    public void removeRenderObject(SpriteRendererComponent spriteRenderer) {
        remove(spriteRenderer);
    }

    public void setChangeLayerListAsTrue() {
        changesInLayerList = true;
    }

    public void sortRenderObjects() {
        sortComponents(new SpriteRendererComparator());
    }

    public void render(GraphicsController graphics, CameraComponent camera) {
        applyPendingChanges();
        beginIteration();

        if (changesInLayerList) {
            sortRenderObjects();
            changesInLayerList = false;            
        }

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
                int drawScale = (int) transform.getScale().x;
                Vector2 pivot = spriteRenderer.getPivot();

                screenPos.x -= sprite.getWidth() * drawScale * pivot.x;
                screenPos.y -= sprite.getHeight() * drawScale * pivot.y;

                graphics.drawSprite(
                    sprite,
                    (int) screenPos.x,
                    (int) screenPos.y,
                    drawScale,
                    transform.getRotation()
                );
            }
        }

        finishIteration();
    }
}
