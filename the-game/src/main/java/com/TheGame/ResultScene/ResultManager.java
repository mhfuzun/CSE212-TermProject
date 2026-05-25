package com.TheGame.ResultScene;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameResult;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.GameScene.Types.PlayerScoreTable;
import com.TheGame.GameScene.Types.PlayerScoreTypeEnemy;
import com.TheGame.GameScene.Types.PlayerScoreTypePowerUp;

public class ResultManager extends PortakalScript implements CanvasButtonMouseEvents, GameSceneService {
    private static final double CANVAS_WIDTH = 1000.0;
    private static final double CANVAS_HEIGHT = 800.0;
    private static final double MENU_START_Y = 580.0;

    private final GameManager gameManager;
    private final GameResult result;

    private CanvasComponent canvas;
    private GameMenu menu;
    private String[] menuItems;

    public ResultManager(GameManager gameManager, GameResult result) {
        this.gameManager = gameManager;
        this.result = result;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));
        buildTexts();

        menuItems = new String[] {
            result.isStageClear() && gameManager.hasNextStage(result.getStage()) ? "Next Level" : "Retry",
            "Main Menu"
        };

        menu = new GameMenu(canvas, new MenuSettings(
            CANVAS_WIDTH,
            CANVAS_HEIGHT,
            MENU_START_Y,
            menuItems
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

    private void buildTexts() {
        addText(
            result.isStageClear() ? "STAGE CLEAR" : "GAME OVER",
            500,
            190,
            52,
            result.isStageClear() ? Color.YELLOW : Color.RED
        );

        addText("Stage " + result.getStage().getLevelid(), 500, 280, 34, Color.WHITE);
        addText(result.getStage().getName(), 500, 330, 28, Color.LIGHT_GRAY);
        addScoreTable();
    }

    private void addScoreTable() {
        List<PlayerScoreTable> scoreTables = new ArrayList<>(result.getPlayerScoreTables().values());
        scoreTables.sort(Comparator.comparingInt(table -> table.getPlayer().getPlayerId()));

        double leftX = 275;
        double y = 385;
        Color headerColor = new Color(255, 221, 86);
        Color rowColor = Color.WHITE;

        addTextAt("PLAYER     ENEMY   POWER   TOTAL", leftX, y, 24, headerColor);
        y += 38;

        if (scoreTables.isEmpty()) {
            addTextAt("NO SCORE DATA", leftX, y, 24, Color.LIGHT_GRAY);
            return;
        }

        for (PlayerScoreTable table : scoreTables) {
            int enemyScore = table.calculateScore(PlayerScoreTypeEnemy.class);
            int powerUpScore = table.calculateScore(PlayerScoreTypePowerUp.class);
            int totalScore = table.calculateTotalScore();

            addTextAt(
                String.format(
                    "%-8s %7d %7d %7d",
                    table.getPlayer().name(),
                    enemyScore,
                    powerUpScore,
                    totalScore
                ),
                leftX,
                y,
                24,
                rowColor
            );
            y += 34;
        }
    }

    private void clickEvent(int index) {
        switch (index) {
            case 0:
                if (result.isStageClear() && gameManager.hasNextStage(result.getStage())) {
                    gameManager.startNextLevel(result);
                } else {
                    gameManager.startGame(result.getStage(), result.getPlayerCount());
                }
                break;
            case 1:
                gameManager.openMainMenu();
                break;
            default:
                break;
        }
    }

    private void addText(String text, double centerX, double y, int fontSize, Color color) {
        double x = centerX - estimateTextWidth(text, fontSize) / 2.0;
        addTextAt(text, x, y, fontSize, color);
    }

    private void addTextAt(String text, double x, double y, int fontSize, Color color) {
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
