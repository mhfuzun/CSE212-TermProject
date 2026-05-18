package com.PortakalMini.Window.SwingBackend;

import com.PortakalMini.Window.InputController;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.HashSet;
import java.util.Set;

public final class SwingInputController extends InputController
        implements KeyListener, MouseListener, MouseMotionListener {

    private final Set<Integer> downKeys = new HashSet<>();
    private final Set<Integer> pressedKeys = new HashSet<>();
    private final Set<Integer> releasedKeys = new HashSet<>();

    private final Set<Integer> downMouseButtons = new HashSet<>();
    private final Set<Integer> pressedMouseButtons = new HashSet<>();
    private final Set<Integer> releasedMouseButtons = new HashSet<>();

    private int mouseX;
    private int mouseY;

    @Override
    public void update() {
        // Swing eventleri zaten KeyListener / MouseListener ile geliyor.
        // Bu metod engine update sırasına uyum için tutuluyor.
    }

    @Override
    public void endFrame() {
        pressedKeys.clear();
        releasedKeys.clear();

        pressedMouseButtons.clear();
        releasedMouseButtons.clear();
    }

    @Override
    public boolean isKeyDown(int keyCode) {
        return downKeys.contains(keyCode);
    }

    @Override
    public boolean isKeyPressed(int keyCode) {
        return pressedKeys.contains(keyCode);
    }

    @Override
    public boolean isKeyReleased(int keyCode) {
        return releasedKeys.contains(keyCode);
    }

    @Override
    public boolean isMouseButtonDown(int button) {
        return downMouseButtons.contains(button);
    }

    @Override
    public boolean isMouseButtonPressed(int button) {
        return pressedMouseButtons.contains(button);
    }

    @Override
    public boolean isMouseButtonReleased(int button) {
        return releasedMouseButtons.contains(button);
    }

    @Override
    public int getMouseX() {
        return mouseX;
    }

    @Override
    public int getMouseY() {
        return mouseY;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (!downKeys.contains(keyCode)) {
            pressedKeys.add(keyCode);
        }

        downKeys.add(keyCode);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();

        downKeys.remove(keyCode);
        releasedKeys.add(keyCode);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Mini engine için şu an gerekli değil.
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int button = e.getButton();

        if (!downMouseButtons.contains(button)) {
            pressedMouseButtons.add(button);
        }

        downMouseButtons.add(button);

        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int button = e.getButton();

        downMouseButtons.remove(button);
        releasedMouseButtons.add(button);

        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Şimdilik gerekli değil.
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseExited(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
    }
}