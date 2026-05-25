package com.TheGame.HighScoresScene;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.List;

import com.PortakalMini.PortakalMini;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasPanelBox;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.WindowOptionPane;

import com.TheGame.Main;
import com.TheGame.Canvas.MenuClass.GameMenu;
import com.TheGame.Canvas.MenuClass.MenuSettings;
import com.TheGame.GameManager.GameManager;
import com.TheGame.GameManager.GameSceneService;
import com.TheGame.Storage.ScoreData;

public class HighScoresManager extends PortakalScript implements CanvasButtonMouseEvents, GameSceneService {
    private static final double CANVAS_WIDTH = 1000.0;
    private static final double CANVAS_HEIGHT = 800.0;
    private static final double MENU_START_Y = 690.0;
    private static final String[] MENU_ITEMS = { "Clear", "Main Menu" };

    private final GameManager gameManager;

    private CanvasComponent canvas;
    private GameMenu menu;

    public HighScoresManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));
        buildTexts();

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
        if (isKeyPressed(KeyEvent.VK_ESCAPE)) {
            gameManager.openMainMenu();
        }

        if (isKeyPressed(KeyEvent.VK_SPACE) || isKeyPressed(KeyEvent.VK_ENTER)) {
            clickEvent(menu.selectCurrentItem());
        }
    }

    private void buildTexts() {
        addText("HIGH SCORES", 500, 110, 52, new Color(255, 221, 86));

        addPanel(145, 165, 710, 455, new Color(18, 18, 18));
        addTextAt("RANK  NAME             TIME      DATE         SCORE", 185, 215, 22, Color.YELLOW);

        Main.gameStorage.load();
        List<ScoreData> scores = Main.gameStorage.getHighScores();
        double y = 260;

        if (scores.isEmpty()) {
            addText("NO SCORES YET", 500, y + 80, 28, Color.LIGHT_GRAY);
            return;
        }

        for (int i = 0; i < scores.size(); i++) {
            ScoreData score = scores.get(i);
            addTextAt(formatScoreRow(i + 1, score), 185, y, 22, Color.WHITE);
            y += 36;
        }
    }

    private String formatScoreRow(int rank, ScoreData score) {
        return String.format(
            "%2d    %-14s   %-8s  %-10s  %6d",
            rank,
            limit(score.name, 14),
            valueOrDash(score.time),
            valueOrDash(score.date),
            score.score
        );
    }

    private String limit(String value, int maxLength) {
        if (value == null || value.isBlank()) {
            return "Player";
        }

        String trimmed = value.trim();
        if (trimmed.length() <= maxLength) {
            return trimmed;
        }

        return trimmed.substring(0, maxLength);
    }

    private String valueOrDash(String value) {
        return value == null || value.isBlank() ? "-" : value;
    }

    private void addPanel(double x, double y, double width, double height, Color color) {
        CanvasPanelBox panel = new CanvasPanelBox(
            transform(x, y),
            new Vector2(),
            size(width, height),
            true,
            color
        );
        panel.setLayer(1);
        canvas.addCanvasObject(panel);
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

    private Vector2 size(double width, double height) {
        return new Vector2(width / CANVAS_WIDTH, height / CANVAS_HEIGHT);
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

    private void clickEvent(int index) {
        switch (index) {
            case 0:
                clearScoresWithConfirm();
                break;
            case 1:
                gameManager.openMainMenu();
                break;
            default:
                break;
        }
    }

    private void clearScoresWithConfirm() {
        int choice = PortakalMini.optionPane.showConfirmDialog(
            this,
            "Clear all high scores?",
            "Confirm Clear",
            WindowOptionPane.YES_NO_OPTION,
            WindowOptionPane.WARNING_MESSAGE
        );

        if (choice != WindowOptionPane.YES_OPTION) {
            return;
        }

        Main.gameStorage.clearScores();
        Main.gameStorage.save();
        gameManager.openHighScores();
    }
}
