package com.TheGame.Canvas;

import java.awt.Color;
import java.awt.Font;

import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Components.Canvas.CanvasText;
import com.PortakalMini.Components.Canvas.CanvasTextFont;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;
import com.TheGame.GameScene.Tank.PlayerType;

public class CanvasPlayerLives {
    private static final int ITEM_SCALE = 3;
    private static final int NUMBER_SCALE = 4;

    private final CanvasText playerLabel;
    private final CanvasImage tankIcon;
    private final CanvasNumber lifeNumber;

    public CanvasPlayerLives(CanvasComponent canvas, PlayerType playerType, String label, double x, double y) {
        playerLabel = new CanvasText(
            CanvasCoordinate.transform(x, y),
            new Vector2(),
            label,
            new CanvasTextFont("Arial", Font.BOLD, 24, Color.BLACK)
        );
        playerLabel.setLayer(3);
        canvas.addCanvasObject(playerLabel);

        tankIcon = new CanvasImage(
            CanvasCoordinate.transform(x + 4, y + 14),
            new Vector2(),
            GameAssets.gameAtlas.getSpriteWidthName(playerType.geyTankType().getSpriteColor() + "_tank_" + playerType.geyTankType().getSpriteRow() + "_0")
        );
        tankIcon.getTransform().setScale(new Vector2(ITEM_SCALE, ITEM_SCALE));
        tankIcon.setLayer(3);
        canvas.addCanvasObject(tankIcon);

        lifeNumber = new CanvasNumber(
            canvas,
            2,
            CanvasCoordinate.position(x + 56, y + 24),
            NUMBER_SCALE
        );
        lifeNumber.setLayer(3);
    }

    public void setLifeCount(int lifeCount) {
        lifeNumber.setNumber(lifeCount);
    }

    public void setActive(boolean active) {
        playerLabel.setActive(active);
        tankIcon.setActive(active);
        lifeNumber.setActive(active);
    }
}
