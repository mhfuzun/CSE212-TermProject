package com.PortakalMini.Components.Canvas;

import java.awt.event.MouseEvent;

public interface MouseEventListener {
    void mouseHoverEvent(MouseEvent e);
    void buttonPressEvent(MouseEvent e);
    void buttonDownEvent(MouseEvent e);
    void buttonReleaseEvent(MouseEvent e);
}
