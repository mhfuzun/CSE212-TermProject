package com.PortakalMini.Window.SwingBackend;

import com.PortakalMini.PortakalMini;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Window.InputController;
import com.PortakalMini.Window.WindowController;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.swing.JFrame;
import javax.swing.Timer;

public class SwingWindowController extends WindowController {
    private static final int TARGET_FRAME_MILLIS = 16;
    private static final double MAX_DELTA_TIME = 0.05;

    private PortakalMini engine;

    private JFrame frame;
    private SwingGamePanel panel;
    private Timer timer;

    private SwingGraphicsController graphicsController;
    private SwingInputController inputController;

    private long lastTimeNanos;

    @Override
    public void setEngine(PortakalMini engine) {
        this.engine = engine;
        setOptionPane(new SwingWindowOptionPane());
    }

    @Override
    public void create(String title, int width, int height) {
        setWidth(width); setHeight(height); setTitle(title);
        
        graphicsController = new SwingGraphicsController();
        inputController = new SwingInputController();

        panel = new SwingGamePanel(this);
        panel.setPreferredSize(new Dimension(width, height));
        panel.setFocusable(true);

        panel.addKeyListener(inputController);
        panel.addMouseListener(inputController);
        panel.addMouseMotionListener(inputController);

        frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.requestFocusInWindow();

        timer = new Timer(TARGET_FRAME_MILLIS, e -> onTimerTick());
    }

    @Override
    public void start() {
        lastTimeNanos = System.nanoTime();
        timer.start();
    }

    private void onTimerTick() {
        long now = System.nanoTime();
        double deltaTime = (now - lastTimeNanos) / 1_000_000_000.0;
        lastTimeNanos = now;

        if (deltaTime > MAX_DELTA_TIME) {
            deltaTime = MAX_DELTA_TIME;
        }

        inputController.update();

        engine.update(deltaTime);

        panel.paintImmediately(0, 0, panel.getWidth(), panel.getHeight());

        inputController.endFrame();
    }

    // SwingGamePanel içinden çağrılır
    public void renderPanel(Graphics2D graphics, int width, int height) {
        graphicsController.setGraphics(graphics, width, height);

        engine.render(graphicsController);

        graphicsController.dispose();
    }

    @Override
    public GraphicsController getGraphicsController() {
        return graphicsController;
    }

    @Override
    public InputController getInputController() {
        return inputController;
    }
}
