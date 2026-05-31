package com.TheGame.MenuScene;

import java.awt.event.MouseEvent;
import java.awt.event.KeyEvent;

import com.PortakalMini.PortakalMini;
import com.PortakalMini.Window.WindowOptionPane;
import com.PortakalMini.Components.*;
import com.PortakalMini.Components.Canvas.*;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;
import com.TheGame.GameCfg;
import com.TheGame.Main;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameSceneService;

public class MenuManager extends PortakalScript implements CanvasButtonMouseEvents, GameSceneService {
    private final GameManager gameManager;

    private CanvasComponent canvas;
    private GameMenu menu;

    private static final double CANVAS_WIDTH = 1000.0;
    private static final double CANVAS_HEIGHT = 800.0;
    private static final double MENU_START_Y = 400.0;
    private static final double TITLE_SCALE = 4;
    private static final String[] MENU_ITEMS = {
        "New Game (1 Player)",
        "New Game (2 Player)",
        "Construction",
        "Options",
        "High Scores",
        "Help",
        "About",
        "Exit"
    };

    public MenuManager(GameManager gameManager) {
        super();
        this.gameManager = gameManager;
    }

    @Override
    public void Start() {
        // Initialization logic for the menu
        canvas = addComponent(new CanvasComponent(0));

        menu = new GameMenu(canvas, new MenuSettings(
            CANVAS_WIDTH,
            CANVAS_HEIGHT,
            MENU_START_Y,
            MENU_ITEMS
        ), this);

        CanvasImage gameTitle = new CanvasImage(
            transform(500, 104),
            new Vector2(0.5f, 0.0f),
            GameAssets.gameAtlas2.getSpriteWidthName("gameTitle")
        );
        gameTitle.getTransform().setScale(new Vector2(TITLE_SCALE, TITLE_SCALE));
        canvas.addCanvasObject(gameTitle);

        CanvasImage menuDecor_left = new CanvasImage(
            transform(0, CANVAS_HEIGHT),
            new Vector2(0.0f, 1.0f),
            GameAssets.mainScene_leftSprite.getSpriteWidthName("default")
        );
        menuDecor_left.getTransform().setScale(new Vector2(1.6, 1.6));
        canvas.addCanvasObject(menuDecor_left);

        CanvasImage menuDecor_right = new CanvasImage(
            transform(CANVAS_WIDTH, CANVAS_HEIGHT),
            new Vector2(1.0f, 1.0f),
            GameAssets.mainScene_rightSprite.getSpriteWidthName("default")
        );
        menuDecor_right.getTransform().setScale(new Vector2(1.6, 1.6));
        canvas.addCanvasObject(menuDecor_right);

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

    public CanvasComponent getCanvasComponent() {
        return canvas;
    }

    private Transform transform(double x, double y) {
        return new Transform(position(x, y));
    }

    private Vector2 position(double x, double y) {
        return new Vector2(x / CANVAS_WIDTH, y / CANVAS_HEIGHT);
    }

    private void clickEvent(int index) {
        switch (index) {
            case 0:
                // New Game (1 Player)
                gameManager.startGame(1);
                break;
            case 1:
                // New Game (2 Player)
                gameManager.startGame(2);
                break;
            case 2:
                // Construction
                String name; 
                boolean loadFromStorage = false;

                name = PortakalMini.optionPane.showInputDialog(
                    this,
                    "Stage name: ",
                    "Construction",
                    WindowOptionPane.QUESTION_MESSAGE    
                );
                if (name == null || name.isBlank()) {
                    return;
                }
                name = name.trim();

                if (Main.gameStorage.isMapExist(name)) {
                    loadFromStorage = PortakalMini.optionPane.showConfirmDialog(
                        this,
                        "This map is exist, do you want to load it?",
                        "Confirm Load",
                        WindowOptionPane.YES_NO_OPTION,
                        WindowOptionPane.WARNING_MESSAGE
                    ) == WindowOptionPane.YES_OPTION;
                }

                gameManager.startConstructer(name, loadFromStorage);
                break;
            case 3:
                // Options
                gameManager.openOptions();
                break;
            case 4:
                // High Scores
                gameManager.openHighScores();
                break;
            case 5:
                // Help
                PortakalMini.optionPane.showMessageDialog(
                    this,
                    GameCfg.HELP_MSG,
                    "Help",
                    WindowOptionPane.INFORMATION_MESSAGE
                );
                break;
            case 6:
                // About
                PortakalMini.optionPane.showMessageDialog(
                    this,
                    GameCfg.ABOUT_MSG,
                    "About",
                    WindowOptionPane.INFORMATION_MESSAGE
                );
                break;
            case 7:
                // Exit
                int choice = PortakalMini.optionPane.showConfirmDialog(
                    this,
                    "Exit the application?",
                    "Confirm Exit",
                    WindowOptionPane.YES_NO_OPTION,
                    WindowOptionPane.QUESTION_MESSAGE
                );
                if (choice == WindowOptionPane.YES_OPTION) System.exit(0);
                break;
            default:
                break;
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

    private int menuIndex(CanvasButton button) {
        try {
            return Integer.parseInt(button.getActionCommand());
        } catch (NumberFormatException e) {
            return menu.selectCurrentItem();
        }
    }
}
