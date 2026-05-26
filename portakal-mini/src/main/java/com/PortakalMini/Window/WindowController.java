package com.PortakalMini.Window;

import com.PortakalMini.PortakalMini;

public abstract class WindowController {
    private WindowOptionPane optionPane = new WindowOptionPane();

    public abstract void setEngine(PortakalMini engine);
    public abstract PortakalMini getEngine();
    public abstract void create(String title, int width, int height);
    public abstract void start();

    public abstract GraphicsController getGraphicsController();
    public abstract InputController getInputController();

    public abstract void paintImmediately(int x, int y, int width, int height);

    public abstract String getTitle();
    public abstract int getWidth();
    public abstract int getHeight();
    public abstract boolean isRunning();

    public abstract void setTitle(String title);
    public abstract void setWidth(int width);
    public abstract void setHeight(int height);

    public WindowOptionPane getOptionPane() {
        return optionPane;
    }

    protected void setOptionPane(WindowOptionPane optionPane) {
        this.optionPane = optionPane == null ? new WindowOptionPane() : optionPane;
    }
}
