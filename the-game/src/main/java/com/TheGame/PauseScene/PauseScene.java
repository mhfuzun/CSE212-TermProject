package com.TheGame.PauseScene;

import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Script.PortakalScript;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameSceneService;

public abstract class PauseScene extends PortakalScript implements CanvasButtonMouseEvents, GameSceneService {
    protected double CANVAS_WIDTH = 1000.0;
    protected double CANVAS_HEIGHT = 800.0;
    protected double MENU_START_Y = 200.0;

    protected PauseData pauseData;
    protected GameManager gameManager;

    private String[] MENU_ITEMS;

    private GameMenu menu;
    private CanvasComponent canvas;

    public PauseScene(GameManager gameManager, PauseData pauseData, String[] menuItems) {
        super();
        this.gameManager = gameManager;
        this.pauseData = pauseData;
        MENU_ITEMS = menuItems;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));

        menu = new GameMenu(canvas, new MenuSettings(
            CANVAS_WIDTH,
            CANVAS_HEIGHT,
            MENU_START_Y,
            MENU_ITEMS
        ), this);

        menu.build();
    }

    @Override
    public void Update(double deltaTime) {
        if (isKeyPressed(KeyEvent.VK_W) || isKeyPressed(KeyEvent.VK_UP)) {
            menu.moveSelection(-1);
        }

        if (isKeyPressed(KeyEvent.VK_S) || isKeyPressed(KeyEvent.VK_DOWN)) {
            menu.moveSelection(1);
        }

        if (isKeyPressed(KeyEvent.VK_SPACE) || isKeyPressed(KeyEvent.VK_ENTER)) {
            clickEvent(menu.selectCurrentItem());
        }
    }

    abstract public void clickEvent(int index);

    @Override
    public void mouseHoverEvent(CanvasButton button, MouseEvent e) {
        menu.setSelectedIndex(menuIndex(button));
    }

    @Override
    public void buttonPressEvent(CanvasButton button, MouseEvent e) {
        int index = menuIndex(button);
        menu.setSelectedIndex(index);
        clickEvent(index);
    }

    @Override
    public void buttonDownEvent(CanvasButton button, MouseEvent e) {
    }

    @Override
    public void buttonReleaseEvent(CanvasButton button, MouseEvent e) {
    }

    private int menuIndex(CanvasButton button) {
        try {
            return Integer.parseInt(button.getActionCommand());
        } catch (NumberFormatException e) {
            return menu.selectCurrentItem();
        }
    }
}
