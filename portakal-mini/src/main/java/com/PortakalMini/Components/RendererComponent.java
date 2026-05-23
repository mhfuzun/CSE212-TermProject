package com.PortakalMini.Components;

import com.PortakalMini.Services.SpriteRendererService;
import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Types.Transform;

public abstract class RendererComponent extends Component implements Comparable<RendererComponent> {
    private int layer;
    private SpriteRendererService service;

    protected RendererComponent() {
        this(0);
    }

    protected RendererComponent(int layer) {
        super();
        this.layer = layer;
    }

    @Override
    public int compareTo(RendererComponent other) {
        return Integer.compare(layer, other.layer);
    }

    public int getLayer() {
        return layer;
    }

    public void setLayer(int layer) {
        this.layer = layer;

        if (service != null) {
            service.setChangeLayerListAsTrue();
        }
    }

    public void setService(SpriteRendererService service) {
        this.service = service;
    }

    public SpriteRendererService getService() {
        return service;
    }

    public boolean canRender() {
        return true;
    }

    public abstract RenderJob getRenderJob(Transform transform);
}
