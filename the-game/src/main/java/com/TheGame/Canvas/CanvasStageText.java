package com.TheGame.Canvas;

import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;

public class CanvasStageText extends CanvasAtlasText {
    public CanvasStageText(Transform transform, Vector2 pivot) {
        super("stage", transform, pivot);
    }
}
