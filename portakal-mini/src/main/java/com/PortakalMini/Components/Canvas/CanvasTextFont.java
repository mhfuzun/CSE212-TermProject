package com.PortakalMini.Components.Canvas;

import java.awt.Color;
import java.awt.Font;

public class CanvasTextFont extends Font {
    private Color color;

    public CanvasTextFont(String name, int style, int size) {
        this(name, style, size, Color.BLACK);
    }

    public CanvasTextFont(String name, int style, int size, Color color) {
        super(name, style, size);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }    
}
