package com.TheGame.GameScene.Tank;

import java.awt.event.KeyEvent;

public enum PlayerType {
    PLAYER1             (
        0,
        TankType.PLAYER1,
        KeyEvent.VK_W,
        KeyEvent.VK_A,
        KeyEvent.VK_S,
        KeyEvent.VK_D,
        KeyEvent.VK_SPACE
        ),

    PLAYER2             (
        1,
        TankType.PLAYER2,
        KeyEvent.VK_UP,
        KeyEvent.VK_LEFT,
        KeyEvent.VK_DOWN,
        KeyEvent.VK_RIGHT,
        KeyEvent.VK_ENTER
        ),
    ;

    private final int playerId;
    private final TankType tankType;
    private final int moveForwardKey;
    private final int moveLeftKey;
    private final int moveBackwardKey;
    private final int moveRightKey;
    private final int attackKey;

    private PlayerType(
        int playerId, 
        TankType tankType, 
        int moveForwardKey, 
        int moveLeftKey, 
        int moveBackwardKey, 
        int moveRightKey, 
        int attackKey
    ) {
        this.playerId = playerId;
        this.tankType = tankType;
        this.moveForwardKey = moveForwardKey;
        this.moveBackwardKey = moveBackwardKey;
        this.moveLeftKey = moveLeftKey;
        this.moveRightKey = moveRightKey;
        this.attackKey = attackKey;
    }

    public int getPlayerId() {
        return playerId;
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

    public int getAttackKey() {
        return attackKey;
    }
}
