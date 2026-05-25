package com.TheGame.GameScene.Types;

import com.TheGame.GameScene.Tank.TankType;

public class PlayerScoreTypeEnemy extends PlayerScoreType {
    private TankType tankType;

    public PlayerScoreTypeEnemy(TankType tankType) {
        this.tankType = tankType;
    }

    public TankType getTankType() {
        return tankType;
    }

    @Override
    public int getXpValue() {
        return tankType.getXpValue();
    }
}
