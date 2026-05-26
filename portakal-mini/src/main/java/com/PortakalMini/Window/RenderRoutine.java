package com.PortakalMini.Window;

import java.lang.Thread;

import com.PortakalMini.PortakalMini;

public class RenderRoutine implements Runnable {
    private static final int TARGET_FRAME_MILLIS = 16;
    private static final double MAX_DELTA_TIME = 0.05;

    private InputController inputController;
    private GraphicsController graphicsController;
    private WindowController windowController;
    private PortakalMini engine;

    private boolean running = false;
    private long lastTimeNanos;

    public RenderRoutine(WindowController windowController) {
        this.windowController = windowController;
        this.inputController = windowController.getInputController();
        this.graphicsController = windowController.getGraphicsController();
        this.engine = windowController.getEngine();
    }

    @Override
    public void run() {
        running = true;
        lastTimeNanos = System.nanoTime();

        while (running) {
            // Render logic here

            long now = System.nanoTime();
            double deltaTime = (now - lastTimeNanos) / 1_000_000_000.0;
            lastTimeNanos = now;

            if (deltaTime > MAX_DELTA_TIME) {
                deltaTime = MAX_DELTA_TIME;
            }

            inputController.update();

            engine.update(deltaTime);

            windowController.paintImmediately(0, 0, windowController.getWidth(), windowController.getHeight());

            inputController.endFrame();

            try {
                Thread.sleep(TARGET_FRAME_MILLIS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void stop() {
        running = false;
    }

}
