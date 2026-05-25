package com.PortakalMini.Window;

import com.PortakalMini.PortakalMini;

public abstract class WindowController {
    private String title;
    private int width;
    private int height;
    private boolean running;
    private WindowOptionPane optionPane = new WindowOptionPane();

    public abstract void setEngine(PortakalMini engine);
    public abstract void create(String title, int width, int height);
    public abstract void start();

    public abstract GraphicsController getGraphicsController();
    public abstract InputController getInputController();

    public WindowOptionPane getOptionPane() {
        return optionPane;
    }

    protected void setOptionPane(WindowOptionPane optionPane) {
        this.optionPane = optionPane == null ? new WindowOptionPane() : optionPane;
    }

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

    public void setTitle(String title) {
        this.title = title;
    }
    public void setWidth(int width) {
        this.width = width;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public void setRunning(boolean running) {
        this.running = running;
    }

    
}
