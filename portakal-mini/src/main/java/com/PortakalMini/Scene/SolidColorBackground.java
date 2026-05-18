package com.PortakalMini.Scene;

import java.awt.Color;

import com.PortakalMini.Window.GraphicsController;

public class SolidColorBackground implements SceneBackground {
    private Color color;
    private boolean visible;

    @Override
    public void render(GraphicsController graphics) {
        graphics.setColor(color);
        graphics.fillRect(0, 0, graphics.getWidth(), graphics.getHeight());
    }

    @Override
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    @Override
    public boolean isVisible() {
        return visible;
    }

    public SolidColorBackground() {
        this(Color.BLACK);
    }

    public SolidColorBackground(Color color) {
        this.color = color;
        this.visible = true;
    }
    
    public void setColor(Color color) {
        this.color = color;
    }
}
