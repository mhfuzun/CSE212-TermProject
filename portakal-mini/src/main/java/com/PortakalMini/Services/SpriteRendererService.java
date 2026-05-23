package com.PortakalMini.Services;

import java.util.Comparator;

import com.PortakalMini.Components.RendererComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Services.Render.RenderExecuter;

public class SpriteRendererService extends Service<RendererComponent> {
    private static class SpriteRendererComparator implements Comparator<RendererComponent> {
        @Override
        public int compare(RendererComponent o1, RendererComponent o2) {
            return Integer.compare(o1.getLayer(), o2.getLayer());
        }
    }

    public SpriteRendererService(Scene scene) {
        super(scene);
    }

    private boolean changesInLayerList = false;

    public void addRenderObject(RendererComponent sprite) {
        sprite.setService(this);
        setChangeLayerListAsTrue();
        add(sprite);
    }

    public void removeRenderObject(RendererComponent spriteRenderer) {
        remove(spriteRenderer);
    }

    public void setChangeLayerListAsTrue() {
        changesInLayerList = true;
    }

    public void sortRenderObjects() {
        sortComponents(new SpriteRendererComparator());
    }

    public void getRenderList(RenderExecuter renderExecuter) {
        applyPendingChanges();
        beginIteration();

        if (changesInLayerList) {
            sortRenderObjects();
            changesInLayerList = false;            
        }

        for (RendererComponent renderer : getComponents()) {
            if (isPendingRemove(renderer)) {
                continue;
            }

            if (renderer.getOwner() == null) {
                remove(renderer);
                continue;
            }

            if (!renderer.getOwner().isActive() || !renderer.isEnable() || !renderer.canRender()) {
                continue;
            }

            Transform transform = renderer.getOwner().getWorldTransform();
            renderExecuter.addJob(renderer.getRenderJob(transform));
        }

        finishIteration();
    }

    @Override
    protected void onComponentRemoved(RendererComponent component) {
        component.setService(null);
    }
}
