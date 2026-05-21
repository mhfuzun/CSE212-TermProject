package com.TheGame.Tank;

import java.awt.event.KeyEvent;

public enum PlayerType {
    PLAYER1             (
        TankType.PLAYER1,
        KeyEvent.VK_W,
        KeyEvent.VK_A,
        KeyEvent.VK_S,
        KeyEvent.VK_D
        ),

    PLAYER2             (
        TankType.PLAYER2,
        KeyEvent.VK_UP,
        KeyEvent.VK_LEFT,
        KeyEvent.VK_DOWN,
        KeyEvent.VK_RIGHT
        ),
    ;

    private final TankType tankType;
    private final int moveForwardKey;
    private final int moveLeftKey;
    private final int moveBackwardKey;
    private final int moveRightKey;

    private PlayerType(TankType tankType, int moveForwardKey, int moveLeftKey, int moveBackwardKey, int moveRightKey) {
        this.tankType = tankType;
        this.moveForwardKey = moveForwardKey;
        this.moveBackwardKey = moveBackwardKey;
        this.moveLeftKey = moveLeftKey;
        this.moveRightKey = moveRightKey;
    }

    public TankType geyTankType() {
        return tankType;
    }

    public int getMoveForwardKey() {
        return moveForwardKey;
    }

    public int getMoveBackwardKey() {
        return moveBackwardKey;
    }

    public int getMoveLeftKey() {
        return moveLeftKey;
    }

    public int getMoveRightKey() {
        return moveRightKey;
    }

    
}
