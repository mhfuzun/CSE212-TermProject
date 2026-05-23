package com.TheGame.Canvas;

import java.util.ArrayList;
import java.util.List;

import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Components.CanvasComponent;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;

public class CanvasNumber {
    private static final int DIGIT_WIDTH = 8;

    private final CanvasComponent canvas;
    private final List<CanvasImage> digitImages;
    private final int maxDigits;

    private Vector2 position;
    private int scale;
    private int spacing;
    private int layer;
    private int minDigits;
    private boolean active;
    private int currentValue;

    public CanvasNumber(CanvasComponent canvas, int maxDigits, Vector2 position, int scale) {
        this.canvas = canvas;
        this.maxDigits = Math.max(1, maxDigits);
        this.position = position;
        this.scale = Math.max(1, scale);
        this.spacing = this.scale;
        this.layer = 0;
        this.minDigits = 1;
        this.active = true;
        this.currentValue = 0;
        this.digitImages = new ArrayList<>();

        for (int i = 0; i < this.maxDigits; i++) {
            CanvasImage digit = new CanvasImage(new Transform(), new Vector2(), digitSprite(0));
            digit.setActive(false);
            canvas.addCanvasObject(digit);
            digitImages.add(digit);
        }
    }

    public void setNumber(int value) {
        currentValue = Math.max(0, value);
        String text = Integer.toString(currentValue);

        while (text.length() < minDigits) {
            text = "0" + text;
        }

        if (text.length() > maxDigits) {
            text = text.substring(text.length() - maxDigits);
        }

        for (int i = 0; i < digitImages.size(); i++) {
            CanvasImage digitImage = digitImages.get(i);
            boolean visible = active && i < text.length();
            digitImage.setActive(visible);
            digitImage.setLayer(layer);

            if (visible) {
                int digit = text.charAt(i) - '0';
                digitImage.setSprite(digitSprite(digit));
                digitImage.getTransform().setPosition(
                    position.add(new Vector2((DIGIT_WIDTH * scale + spacing) * i / CanvasCoordinate.VIRTUAL_WIDTH, 0))
                );
                digitImage.getTransform().setScale(new Vector2(scale, scale));
            }
        }
    }

    public void setPosition(Vector2 position) {
        this.position = position;
        setNumber(currentValue);
    }

    public void setScale(int scale) {
        this.scale = Math.max(1, scale);
        this.spacing = this.scale;
        setNumber(currentValue);
    }

    public void setSpacing(int spacing) {
        this.spacing = Math.max(0, spacing);
        setNumber(currentValue);
    }

    public void setLayer(int layer) {
        this.layer = layer;
        for (CanvasImage digitImage : digitImages) {
            digitImage.setLayer(layer);
        }
    }

    public void setMinDigits(int minDigits) {
        this.minDigits = Math.max(1, minDigits);
        setNumber(currentValue);
    }

    public void setActive(boolean active) {
        this.active = active;
        setNumber(currentValue);
    }

    private static com.PortakalMini.Asset.Image.Sprite digitSprite(int digit) {
        int safeDigit = Math.max(0, Math.min(9, digit));
        return GameAssets.gameAtlas.getSpriteWidthName("numbers_" + (safeDigit / 5) + "_" + (safeDigit % 5));
    }
}
