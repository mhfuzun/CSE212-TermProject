package com.TheGame.Canvas;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Components.Canvas.CanvasPanelBox;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;
import com.TheGame.GameCfg;
import com.TheGame.GameScene.Tank.PlayerType;

public class CanvasManager {
    private static final int MAX_ENEMY_LOGOS = 20;
    private static final int ITEM_SCALE = 4;

    private CanvasComponent canvas;

    private List<CanvasImage> enemyLogos;
    private CanvasPlayerLives playerOneLives;
    private CanvasPlayerLives playerTwoLives;
    private CanvasNumber stageNumber;
    private CanvasPauseText pauseText;
    private CanvasGameOverText gameOverText;
    private int mapWidthTiles;
    private int windowWidth;
    
    public CanvasManager() {
        this(26, 1000);
    }

    public CanvasManager(int mapWidthTiles, int windowWidth) {
        canvas = new CanvasComponent(0);
        enemyLogos = new ArrayList<>();
        this.mapWidthTiles = mapWidthTiles;
        this.windowWidth = windowWidth;
    }

    public void startLayout() {
        createRightPanel();
        createCenterStatusTexts();
    }

    private void createRightPanel() {
        double panelX = getPanelX();

        addPanelBox(panelX, 40, GameCfg.SIDE_PANEL_WIDTH, 720, true, new Color(110, 110, 110), 0);
        addPanelBox(panelX, 40, GameCfg.SIDE_PANEL_WIDTH, 720, false, Color.BLACK, 1);

        createEnemyLogoGrid(panelX + 26, 62);

        playerOneLives = new CanvasPlayerLives(canvas, PlayerType.PLAYER1, "IP", panelX + 24, 454);
        playerTwoLives = new CanvasPlayerLives(canvas, PlayerType.PLAYER2, "IIP", panelX + 24, 532);

        CanvasImage flag = new CanvasImage(
            CanvasCoordinate.transform(panelX + 80, 642),
            new Vector2(0.5f, 0.0f),
            GameAssets.gameAtlas.getSpriteWidthName("flag")
        );
        flag.getTransform().setScale(new Vector2(ITEM_SCALE, ITEM_SCALE));
        flag.setLayer(3);
        canvas.addCanvasObject(flag);

        stageNumber = new CanvasNumber(
            canvas,
            2,
            CanvasCoordinate.position(panelX + 66, 728),
            ITEM_SCALE
        );
        stageNumber.setLayer(3);
    }

    private void createEnemyLogoGrid(double x, double y) {
        enemyLogos.clear();

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 2; col++) {
                CanvasImage enemyLogo = new CanvasImage(
                    CanvasCoordinate.transform(x + col * 44, y + row * 36),
                    new Vector2(),
                    GameAssets.gameAtlas.getSpriteWidthName("enemyLogo")
                );
                enemyLogo.getTransform().setScale(new Vector2(ITEM_SCALE, ITEM_SCALE));
                enemyLogo.setLayer(3);
                canvas.addCanvasObject(enemyLogo);
                enemyLogos.add(enemyLogo);
            }
        }
    }

    private void createCenterStatusTexts() {
        double centerX = GameCfg.getMapScreenCenterX(windowWidth, mapWidthTiles);

        pauseText = new CanvasPauseText(
            CanvasCoordinate.transform(centerX, 390),
            new Vector2(0.5f, 0.5f)
        );
        pauseText.getTransform().setScale(new Vector2(4, 4));
        pauseText.setLayer(10);
        pauseText.setActive(false);
        canvas.addCanvasObject(pauseText);

        gameOverText = new CanvasGameOverText(
            CanvasCoordinate.transform(centerX, 425),
            new Vector2(0.5f, 0.5f)
        );
        gameOverText.getTransform().setScale(new Vector2(4, 4));
        gameOverText.setLayer(10);
        gameOverText.setActive(false);
        canvas.addCanvasObject(gameOverText);
    }

    private void addPanelBox(
        double x,
        double y,
        double width,
        double height,
        boolean fill,
        Color color,
        int layer
    ) {
        CanvasPanelBox box = new CanvasPanelBox(
            CanvasCoordinate.transform(x, y),
            new Vector2(),
            CanvasCoordinate.size(width, height),
            fill,
            color
        );
        box.setLayer(layer);
        canvas.addCanvasObject(box);
    }

    public void setEnemyCount(int enemyCount) {
        int visibleEnemyCount = Math.max(0, Math.min(MAX_ENEMY_LOGOS, enemyCount));

        for (int i = 0; i < enemyLogos.size(); i++) {
            enemyLogos.get(i).setActive(i < visibleEnemyCount);
        }
    }

    public void setPlayerLife(PlayerType playerType, int lifeCount) {
        if (playerType == PlayerType.PLAYER1 && playerOneLives != null) {
            playerOneLives.setLifeCount(lifeCount);
        } else if (playerType == PlayerType.PLAYER2 && playerTwoLives != null) {
            playerTwoLives.setLifeCount(lifeCount);
        }
    }

    public void setPlayerPanelActive(PlayerType playerType, boolean active) {
        if (playerType == PlayerType.PLAYER1 && playerOneLives != null) {
            playerOneLives.setActive(active);
        } else if (playerType == PlayerType.PLAYER2 && playerTwoLives != null) {
            playerTwoLives.setActive(active);
        }
    }

    public void setStageNumber(int stage) {
        if (stageNumber != null) {
            stageNumber.setNumber(stage);
        }
    }

    public void setPauseVisible(boolean visible) {
        if (pauseText != null) {
            pauseText.setActive(visible);
        }
    }

    public void setGameOverVisible(boolean visible) {
        if (gameOverText != null) {
            gameOverText.setActive(visible);
        }
    }

    public void setLayer(int layer) {
        canvas.setLayer(layer);
    }

    public int getLayer() {
        return canvas.getLayer();
    }

    public CanvasComponent getCanvasComponent() {
        return canvas;
    }

    private double getPanelX() {
        return GameCfg.getMapScreenLeft(windowWidth, mapWidthTiles)
            + GameCfg.getMapPixelWidth(mapWidthTiles)
            + GameCfg.SIDE_PANEL_GAP;
    }
}
