package com.PortakalMini.Window.SwingBackend;

import com.PortakalMini.PortakalMini;
import com.PortakalMini.Window.GraphicsController;
import com.PortakalMini.Window.InputController;
import com.PortakalMini.Window.WindowController;
import com.PortakalMini.Window.RenderRoutine;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.swing.JFrame;
// import javax.swing.Timer;
import java.lang.Thread;

public class SwingWindowController extends WindowController {
    private static final int TARGET_FRAME_MILLIS = 16;
    private static final double MAX_DELTA_TIME = 0.05;

    private PortakalMini engine;

    private JFrame frame;
    private SwingGamePanel panel;
    // private Timer timer;
    private Thread renderThread;
    private String title;
    private int width;
    private int height;

    private SwingGraphicsController graphicsController;
    private SwingInputController inputController;

    private long lastTimeNanos;

    @Override
    public void setEngine(PortakalMini engine) {
        this.engine = engine;
        setOptionPane(new SwingWindowOptionPane());
    }

    @Override
    public PortakalMini getEngine() {
        return this.engine;
    }

    @Override
    public void create(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;

        graphicsController = new SwingGraphicsController();
        inputController = new SwingInputController();

        panel = new SwingGamePanel(this);
        panel.setPreferredSize(new Dimension(this.width, this.height));
        panel.setFocusable(true);

        panel.addKeyListener(inputController);
        panel.addMouseListener(inputController);
        panel.addMouseMotionListener(inputController);

        frame = new JFrame(this.title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.requestFocusInWindow();

        // timer = new Timer(TARGET_FRAME_MILLIS, e -> onTimerTick());
        renderThread = new Thread(new RenderRoutine(this));
    }

    @Override
    public void start() {
        // lastTimeNanos = System.nanoTime();
        // timer.start();
        renderThread.start();
    }

    //private void onTimerTick() {
    //    long now = System.nanoTime();
    //    double deltaTime = (now - lastTimeNanos) / 1_000_000_000.0;
    //    lastTimeNanos = now;
    //
    //    if (deltaTime > MAX_DELTA_TIME) {
    //        deltaTime = MAX_DELTA_TIME;
    //    }
    //
    //    inputController.update();
    //
    //    engine.update(deltaTime);
    //
    //    panel.paintImmediately(0, 0, panel.getWidth(), panel.getHeight());
    //
    //    inputController.endFrame();
    //}

    @Override
    public void paintImmediately(int x, int y, int width, int height) {
        panel.repaint(x, y, width, height);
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

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public boolean isRunning() {
        return frame != null && frame.isVisible();
    }

    @Override
    public void setTitle(String title) {
        this.title = title;
        if (frame != null) {
            frame.setTitle(title);
        }
    }

    @Override
    public void setWidth(int width) {
        this.width = width;
        applyWindowSize();
    }

    @Override
    public void setHeight(int height) {
        this.height = height;
        applyWindowSize();
    }

    private void applyWindowSize() {
        if (panel == null || frame == null) {
            return;
        }

        panel.setPreferredSize(new Dimension(width, height));
        panel.setSize(width, height);
        frame.pack();
        panel.requestFocusInWindow();
    }
}
