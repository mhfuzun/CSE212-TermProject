package com.TheGame.OptionsScene;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.List;

import com.PortakalMini.Components.Canvas.CanvasActionListener;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasDropdown;
import com.PortakalMini.Components.Canvas.CanvasObject;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameCfg;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.SoundManager.SoundManager;

public class OptionsManager extends PortakalScript implements CanvasButtonMouseEvents, CanvasActionListener, GameSceneService {
    private static final double CANVAS_WIDTH = 1000.0;
    private static final double CANVAS_HEIGHT = 800.0;
    private static final double MENU_START_Y = 520.0;
    private static final List<String> WINDOW_SIZE_OPTIONS = List.of(
        "640x480",
        "800x600",
        "1000x800",
        "1280x720"
    );

    private final GameManager gameManager;

    private CanvasComponent canvas;
    private GameMenu menu;
    private CanvasDropdown windowSizeDropdown;

    public OptionsManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));
        addText("OPTIONS", 500, 150, 52, new Color(255, 221, 86));
        addText("WINDOW SIZE", 500, 285, 28, Color.WHITE);

        windowSizeDropdown = new CanvasDropdown(
            transform(500, 315),
            size(270, 44),
            new Vector2(0.5f, 0.0f),
            currentWindowSizeLabel(),
            WINDOW_SIZE_OPTIONS,
            this
        );
        windowSizeDropdown.setLayer(4);
        windowSizeDropdown.setSelectedOption(currentWindowSizeLabel());
        canvas.addCanvasObject(windowSizeDropdown);

        menu = new GameMenu(canvas, new MenuSettings(
            CANVAS_WIDTH,
            CANVAS_HEIGHT,
            MENU_START_Y,
            new String[] { soundToggleLabel(), cheatToggleLabel(), "Main Menu" }
        ), this);
        menu.build();
    }

    @Override
    public void Update(double deltaTime) {
        if (isKeyPressed(KeyEvent.VK_ESCAPE)) {
            gameManager.openMainMenu();
        }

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

    @Override
    public void start(CanvasObject o) {
    }

    @Override
    public void changed(CanvasObject o) {
        if (o != windowSizeDropdown) {
            return;
        }

        applySelectedWindowSize();
    }

    private void toggleSoundAndReturn() {
        SoundManager.toggleSoundEnabled();
        gameManager.openMainMenu();
    }

    private void clickEvent(int index) {
        switch (index) {
            case 0:
                toggleSoundAndReturn();
                break;
            case 1:
                toggleCheats();
                break;
            case 2:
                gameManager.openMainMenu();
                break;
            default:
                break;
        }
    }

    private String soundToggleLabel() {
        return SoundManager.isSoundEnabled() ? "Sound: ON" : "Sound: OFF";
    }

    private String cheatToggleLabel() {
        return GameCfg.cheatsEnabled ? "Cheats: ON" : "Cheats: OFF";
    }

    private void toggleCheats() {
        GameCfg.cheatsEnabled = !GameCfg.cheatsEnabled;
        gameManager.openOptions();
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

    private Vector2 size(double width, double height) {
        return new Vector2(width / CANVAS_WIDTH, height / CANVAS_HEIGHT);
    }

    private double estimateTextWidth(String text, int fontSize) {
        return text.length() * fontSize * 0.58;
    }

    private String currentWindowSizeLabel() {
        Vector2 dimensions = gameManager.getWindowDimensions();
        return (int)dimensions.x + "x" + (int)dimensions.y;
    }

    private void applySelectedWindowSize() {
        String selectedOption = windowSizeDropdown.getSelectedOption();
        if (selectedOption == null || !selectedOption.contains("x")) {
            return;
        }

        String[] parts = selectedOption.split("x", 2);
        try {
            int width = Integer.parseInt(parts[0].trim());
            int height = Integer.parseInt(parts[1].trim());
            gameManager.setWindowSize(width, height);
        } catch (NumberFormatException e) {
            // Ignore malformed labels so a bad option cannot break the menu.
        }
    }

    private int menuIndex(CanvasButton button) {
        try {
            return Integer.parseInt(button.getActionCommand());
        } catch (NumberFormatException e) {
            return menu.selectCurrentItem();
        }
    }
}
