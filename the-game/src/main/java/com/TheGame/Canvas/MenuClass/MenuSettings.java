package com.TheGame.Canvas.MenuClass;

public class MenuSettings {
    public double CANVAS_WIDTH = 1000.0;
    public double CANVAS_HEIGHT = 800.0;
    public double MENU_CENTER_X = 500.0;
    public double MENU_START_Y = 450.0;
    public double MENU_ITEM_GAP = 48.0;
    public int CURSOR_SCALE = 3;
    public String[] MENU_ITEMS;

    public MenuSettings(String[] menuItems) {
        MENU_ITEMS = menuItems;
    }

    public MenuSettings(double canvasWidth, double canvasHeight, String[] menuItems) {
        CANVAS_WIDTH = canvasWidth;
        CANVAS_HEIGHT = canvasHeight;
        MENU_ITEMS = menuItems;
    }

    public MenuSettings(double canvasWidth, double canvasHeight, double menuStartY, String[] menuItems) {
        CANVAS_WIDTH = canvasWidth;
        CANVAS_HEIGHT = canvasHeight;
        MENU_START_Y = menuStartY;
        MENU_ITEMS = menuItems;
    }
}
