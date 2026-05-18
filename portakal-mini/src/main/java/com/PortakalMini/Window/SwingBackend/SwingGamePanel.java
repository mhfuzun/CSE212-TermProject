package com.PortakalMini.Window.SwingBackend;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class SwingGamePanel extends JPanel {
    private final SwingWindowController windowController;

    public SwingGamePanel(SwingWindowController windowController) {
        this.windowController = windowController;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        windowController.renderPanel((Graphics2D) g, getWidth(), getHeight());
    }
}
