package com.TheGame.Canvas.MenuClass;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasGrid;
import com.PortakalMini.Components.Canvas.CanvasGridLayout;
import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

import com.TheGame.GameAssets;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;

public class GameMenu {
    private static final double MENU_WIDTH = 430.0;
    private static final double MENU_ITEM_HEIGHT = 40.0;

    private CanvasComponent canvas;
    private List<CanvasText> menuTexts;
    private List<CanvasButton> menuButtons;
    private CanvasImage tankLogo;
    private CanvasGrid menuGrid;
    private int selectedIndex;
    private MenuSettings settings;
    private CanvasButtonMouseEvents mouseListener;

    public GameMenu(CanvasComponent canvas, MenuSettings settings) {
        this(canvas, settings, null);
    }

    public GameMenu(CanvasComponent canvas, MenuSettings settings, CanvasButtonMouseEvents mouseListener) {
        this.canvas = canvas;
        this.settings = settings;
        this.mouseListener = mouseListener;

        menuTexts = new ArrayList<>();
        menuButtons = new ArrayList<>();
        selectedIndex = 0;
    }

    public void build() {
        createMenuItems();
        createCursor();
        updateSelection();
    }

    private void createMenuItems() {
        double gridX = settings.MENU_CENTER_X - MENU_WIDTH / 2.0;
        double gridHeight = settings.MENU_ITEMS.length * MENU_ITEM_HEIGHT
            + Math.max(0, settings.MENU_ITEMS.length - 1) * getMenuPaddingPixels();

        menuGrid = new CanvasGrid(
            transform(gridX, settings.MENU_START_Y),
            new Vector2(),
            size(MENU_WIDTH, gridHeight),
            new CanvasGridLayout(
                settings.MENU_ITEMS.length,
                1,
                getMenuPaddingPixels() / settings.CANVAS_HEIGHT
            )
        );
        menuGrid.setLayer(2);
        canvas.addCanvasObject(menuGrid);

        for (int i = 0; i < settings.MENU_ITEMS.length; i++) {
            String item = settings.MENU_ITEMS[i];
            CanvasTextFont font = new CanvasTextFont("Arial", Font.BOLD, 28, Color.WHITE);

            CanvasText menuText = new CanvasText(
                new Transform(),
                new Vector2(),
                item,
                font
            );
            CanvasButton menuButton = new CanvasButton(
                new Transform(),
                new Vector2(),
                size(MENU_WIDTH, MENU_ITEM_HEIGHT),
                null,
                menuText,
                mouseListener
            );
            menuButton.setActionCommand(Integer.toString(i));
            menuButton.setLayer(2);

            menuGrid.addChild(menuButton);
            menuButtons.add(menuButton);
            menuTexts.add(menuText);
        }

        menuGrid.applyLayout();
    }

    private void createCursor() {
        tankLogo = new CanvasImage(
            new Transform(),
            new Vector2(1.0f, 0.9f),
            GameAssets.gameAtlas2.getSpriteWidthName("tankLogo")
        );
        tankLogo.getTransform().setScale(new Vector2(settings.CURSOR_SCALE, settings.CURSOR_SCALE));
        tankLogo.setLayer(3);
        canvas.addCanvasObject(tankLogo);
    }

    public void moveSelection(int delta) {
        setSelectedIndex(selectedIndex + delta);
    }

    public void setSelectedIndex(int index) {
        int previousIndex = selectedIndex;
        selectedIndex = index;

        if (selectedIndex < 0) {
            selectedIndex = settings.MENU_ITEMS.length - 1;
        } else if (selectedIndex >= settings.MENU_ITEMS.length) {
            selectedIndex = 0;
        }

        if (selectedIndex != previousIndex) {
            SoundManager.playSound(SoundType.COUNTUP);
        }

        updateSelection();
    }

    public void updateSelection() {
        for (int i = 0; i < menuTexts.size(); i++) {
            CanvasTextFont font = menuTexts.get(i).getFont();
            font.setColor(i == selectedIndex ? Color.YELLOW : Color.WHITE);
        }

        CanvasButton selectedButton = menuButtons.get(selectedIndex);
        Vector2 selectedButtonTopLeft = selectedButton.getTopLeft();
        tankLogo.getTransform().setPosition(
            selectedButtonTopLeft.add(position(44, 28))
        );
    }

    public int selectCurrentItem() {
        return selectedIndex;
    }

    private Transform transform(double x, double y) {
        return new Transform(position(x, y));
    }

    private Vector2 position(double x, double y) {
        return new Vector2(x / settings.CANVAS_WIDTH, y / settings.CANVAS_HEIGHT);
    }

    private Vector2 size(double width, double height) {
        return new Vector2(width / settings.CANVAS_WIDTH, height / settings.CANVAS_HEIGHT);
    }

    private double getMenuPaddingPixels() {
        return Math.max(0, settings.MENU_ITEM_GAP - MENU_ITEM_HEIGHT);
    }
}
