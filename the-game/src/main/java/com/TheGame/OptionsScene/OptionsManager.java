package com.TheGame.OptionsScene;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.SoundManager.SoundManager;

public class OptionsManager extends PortakalScript implements CanvasButtonMouseEvents, GameSceneService {
    private static final double CANVAS_WIDTH = 1000.0;
    private static final double CANVAS_HEIGHT = 800.0;
    private static final double MENU_START_Y = 390.0;

    private final GameManager gameManager;

    private CanvasComponent canvas;
    private GameMenu menu;

    public OptionsManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));
        addText("OPTIONS", 500, 190, 52, new Color(255, 221, 86));

        menu = new GameMenu(canvas, new MenuSettings(
            CANVAS_WIDTH,
            CANVAS_HEIGHT,
            MENU_START_Y,
            new String[] { soundToggleLabel() }
        ), this);
        menu.build();
    }

    @Override
    public void Update(double deltaTime) {
        if (isKeyPressed(KeyEvent.VK_ESCAPE)) {
            gameManager.openMainMenu();
        }

        if (isKeyPressed(KeyEvent.VK_SPACE) || isKeyPressed(KeyEvent.VK_ENTER)) {
            toggleSoundAndReturn();
        }
    }

    @Override
    public void mouseHoverEvent(CanvasButton button, MouseEvent e) {
        menu.setSelectedIndex(menuIndex(button));
    }

    @Override
    public void buttonPressEvent(CanvasButton button, MouseEvent e) {
        toggleSoundAndReturn();
    }

    @Override
    public void buttonDownEvent(CanvasButton button, MouseEvent e) {
    }

    @Override
    public void buttonReleaseEvent(CanvasButton button, MouseEvent e) {
    }

    private void toggleSoundAndReturn() {
        SoundManager.toggleSoundEnabled();
        gameManager.openMainMenu();
    }

    private String soundToggleLabel() {
        return SoundManager.isSoundEnabled() ? "Sound: ON" : "Sound: OFF";
    }

    private void addText(String text, double centerX, double y, int fontSize, Color color) {
        double x = centerX - estimateTextWidth(text, fontSize) / 2.0;
        CanvasText canvasText = new CanvasText(
            transform(x, y),
            new Vector2(),
            text,
            new CanvasTextFont("Monospaced", Font.BOLD, fontSize, color)
        );
        canvasText.setLayer(2);
        canvas.addCanvasObject(canvasText);
    }

    private Transform transform(double x, double y) {
        return new Transform(position(x, y));
    }

    private Vector2 position(double x, double y) {
        return new Vector2(x / CANVAS_WIDTH, y / CANVAS_HEIGHT);
    }

    private double estimateTextWidth(String text, int fontSize) {
        return text.length() * fontSize * 0.58;
    }

    private int menuIndex(CanvasButton button) {
        try {
            return Integer.parseInt(button.getActionCommand());
        } catch (NumberFormatException e) {
            return menu.selectCurrentItem();
        }
    }
}
