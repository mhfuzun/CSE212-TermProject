package com.PortakalMini.Components.Canvas;

import java.awt.event.MouseEvent;

public interface CanvasButtonMouseEvents {
    void mouseHoverEvent(CanvasButton button, MouseEvent e);
    void buttonDownEvent(CanvasButton button, MouseEvent e);
    void buttonPressEvent(CanvasButton button, MouseEvent e);
    void buttonReleaseEvent(CanvasButton button, MouseEvent e);
}
