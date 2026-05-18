package com.PortakalMini.Window;

import com.PortakalMini.PortakalMini;

public abstract class WindowController {
    private String title;
    private int width;
    private int height;
    private boolean running;

    public abstract void setEngine(PortakalMini engine);
    public abstract void create(String title, int width, int height);
    public abstract void start();

    public abstract GraphicsController getGraphicsController();
    public abstract InputController getInputController();

    public String getTitle() {
        return title;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
    
    public boolean getRunning() {
        return running;
    }    
}
