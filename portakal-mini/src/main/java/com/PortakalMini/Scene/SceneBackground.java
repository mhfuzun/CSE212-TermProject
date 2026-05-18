package com.PortakalMini.Scene;

import com.PortakalMini.Window.GraphicsController;

public interface SceneBackground {
    public void render(GraphicsController graphics);
    public void setVisible(boolean visible);
    public boolean isVisible();
}
