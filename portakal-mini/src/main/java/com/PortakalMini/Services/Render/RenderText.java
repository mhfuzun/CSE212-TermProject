package com.PortakalMini.Services.Render;

import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Window.GraphicsController;

public class RenderText extends RenderJob {
    private final String text;
    private final int x;
    private final int y;
    private final CanvasTextFont font;

    public RenderText(int id, String text, int x, int y, CanvasTextFont font) {
        this(id, text, x, y, 0, font);
    }

    public RenderText(int id, String text, int x, int y, int layer, CanvasTextFont font) {
        super(id, layer, font.getColor());
        this.text = text;
        this.x = x;
        this.y = y;
        this.font = font;
    }

    @Override
    public void render(GraphicsController graphics, Camera2D camera2D) {
        graphics.setFont(font);
        graphics.drawText(text, x, y);
    }
}
