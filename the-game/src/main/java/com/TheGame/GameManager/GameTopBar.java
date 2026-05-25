package com.TheGame.GameManager;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Components.Canvas.CanvasButton;
import com.PortakalMini.Components.Canvas.CanvasButtonMouseEvents;
import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Components.Canvas.CanvasPanelBox;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;

public class GameTopBar extends PortakalScript implements CanvasButtonMouseEvents {
    private static final double BAR_HEIGHT = 40.0;
    private static final double BUTTON_SIZE = 40.0;
    private static final double ICON_SIZE = 28.0;

    private static final Color BAR_COLOR = new Color(34, 34, 34);
    private static final Color BUTTON_COLOR = new Color(230, 230, 230);
    private static final Color LINE_COLOR = new Color(92, 92, 92);

    private final GameManager gameManager;
    private final String sceneName;

    private CanvasComponent canvas;

    public GameTopBar(GameManager gameManager, String sceneName) {
        this.gameManager = gameManager;
        this.sceneName = sceneName;
    }

    @Override
    public void Start() {
        canvas = addComponent(new CanvasComponent(0));

        addBox(0, 0, canvasWidth(), BAR_HEIGHT, true, BAR_COLOR, 100);
        addBox(canvasWidth() - BUTTON_SIZE, 0, BUTTON_SIZE, BAR_HEIGHT, true, BUTTON_COLOR, 101);
        addBox(0, BAR_HEIGHT - 1, canvasWidth(), 1, true, LINE_COLOR, 102);

        Sprite burgerSprite = getBurgerSprite();
        CanvasImage burgerIcon = new CanvasImage(
            new Transform(),
            new Vector2(0.5f, 0.5f),
            burgerSprite
        );
        burgerIcon.getTransform().setScale(new Vector2(getIconScale(burgerSprite), getIconScale(burgerSprite)));

        CanvasButton burgerButton = new CanvasButton(
            transform(canvasWidth() - BUTTON_SIZE, 0),
            new Vector2(),
            size(BUTTON_SIZE, BAR_HEIGHT),
            burgerIcon,
            null,
            this
        );
        burgerButton.setActionCommand("pause");
        burgerButton.setLayer(103);
        canvas.addCanvasObject(burgerButton);
    }

    @Override
    public void Update(double deltaTime) {
        if (isKeyPressed(KeyEvent.VK_ESCAPE)) {
            gameManager.openPause(sceneName);
        }
    }

    @Override
    public void mouseHoverEvent(CanvasButton button, MouseEvent e) {
    }

    @Override
    public void buttonPressEvent(CanvasButton button, MouseEvent e) {
        gameManager.openPause(sceneName);
    }

    @Override
    public void buttonDownEvent(CanvasButton button, MouseEvent e) {
    }

    @Override
    public void buttonReleaseEvent(CanvasButton button, MouseEvent e) {
    }

    private void addBox(double x, double y, double width, double height, boolean fill, Color color, int layer) {
        CanvasPanelBox box = new CanvasPanelBox(
            transform(x, y),
            new Vector2(),
            size(width, height),
            fill,
            color
        );
        box.setLayer(layer);
        canvas.addCanvasObject(box);
    }

    private Sprite getBurgerSprite() {
        SpriteAtlas atlas = GameAssets.burgerBtn != null ? GameAssets.burgerBtn : GameAssets.gameMenuBurgerBtn;

        if (atlas == null) {
            return Sprite.empty();
        }

        return atlas.getSpriteWidthName("default");
    }

    private double getIconScale(Sprite sprite) {
        if (sprite == null || !sprite.isVisible()) {
            return 1.0;
        }

        return ICON_SIZE / Math.max(sprite.getWidth(), sprite.getHeight());
    }

    private Transform transform(double x, double y) {
        return new Transform(position(x, y));
    }

    private Vector2 position(double x, double y) {
        return new Vector2(x / canvasWidth(), y / canvasHeight());
    }

    private Vector2 size(double width, double height) {
        return new Vector2(width / canvasWidth(), height / canvasHeight());
    }

    private double canvasWidth() {
        return gameManager.getWindowDimensions().x;
    }

    private double canvasHeight() {
        return gameManager.getWindowDimensions().y;
    }
}
