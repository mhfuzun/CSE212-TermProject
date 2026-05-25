package com.TheGame.GameScene.Types;

import com.TheGame.GameScene.Objects.PowerUpType;

public class PlayerScoreTypePowerUp extends PlayerScoreType {
    private PowerUpType powerUpType;

    public PlayerScoreTypePowerUp(PowerUpType powerUpType) {
        this.powerUpType = powerUpType;
    }

    public PowerUpType getPowerUpType() {
        return powerUpType;
    }

    @Override
    public int getXpValue() {
        return powerUpType.getXpValue();
    }

}
