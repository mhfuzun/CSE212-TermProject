package com.TheGame.Canvas;

import com.PortakalMini.Components.Canvas.CanvasImage;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameAssets;

public class CanvasAtlasText extends CanvasImage {
    public CanvasAtlasText(String spriteName, Transform transform, Vector2 pivot) {
        super(transform, pivot, GameAssets.gameAtlas.getSpriteWidthName(spriteName));
    }
}
