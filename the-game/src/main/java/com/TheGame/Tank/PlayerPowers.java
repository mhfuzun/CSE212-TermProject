package com.TheGame.Tank;

import com.TheGame.Objects.PowerUpType;

public class PlayerPowers {
    private PowerUpType type;
    private double timeLeft;

    public PlayerPowers(PowerUpType type) {
        this.type = type;
        this.timeLeft = type.getPlayerEffectTime();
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

    public void setTimeLeft(double timeLeft) {
        this.timeLeft = timeLeft;
    }
}
