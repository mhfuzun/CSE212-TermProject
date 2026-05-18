package com.PortakalMini.Window;

public abstract class InputController {

    public abstract void update();
    public abstract void endFrame();

    public abstract boolean isKeyDown(int keyCode);
    public abstract boolean isKeyPressed(int keyCode);
    public abstract boolean isKeyReleased(int keyCode);
    
    public abstract boolean isMouseButtonDown(int button);
    public abstract boolean isMouseButtonPressed(int button);
    public abstract boolean isMouseButtonReleased(int button);

    public abstract int getMouseX();
    public abstract int getMouseY();
}
