package com.TheGame.GameScene.Tank;

import com.TheGame.GameScene.Objects.PowerUpType;

public class PlayerPowers {
    private PowerUpType type;
    private double timeLeft;

    public PlayerPowers(PowerUpType type) {
        this(type, type.getPlayerEffectTime());
    }

    public PlayerPowers(PowerUpType type, double timeLeft) {
        this.type = type;
        this.timeLeft = timeLeft;
    }

    public PowerUpType getType() {
        return this.type;
    }

    public void elapsed(double deltaTime) {
        this.timeLeft -= deltaTime;
    }

    public boolean isExpired() {
        return this.timeLeft < 0;
    }

    public double getTimeLeft() {
        return timeLeft;
    }

    public void setTimeLeft(double timeLeft) {
        this.timeLeft = timeLeft;
    }

}
