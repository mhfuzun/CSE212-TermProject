package com.PortakalMini.Components.Canvas;

import java.util.List;

import com.PortakalMini.Services.Render.RenderJob;
import com.PortakalMini.Services.Render.RenderText;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasText extends CanvasObject {
    private String text;
    private CanvasTextFont font;

    public CanvasText(Transform transform, Vector2 pivot, String text, CanvasTextFont font) {
        super(transform, pivot);

        this.text = text;
        this.font = font;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setFont(CanvasTextFont font) {
        this.font = font;
    }

    public String getText() {
        return text;
    }
    
    public CanvasTextFont getFont() {
        return font;
    }

    public List<RenderJob> getRenderJobs() {
        return List.of(
            new RenderText(
                0,
                text,
                (int)getTransform().position.multiply(getWindowSize()).x,
                (int)getTransform().position.multiply(getWindowSize()).y,
                getLayer(),
                font
            )
        );
    }
}
