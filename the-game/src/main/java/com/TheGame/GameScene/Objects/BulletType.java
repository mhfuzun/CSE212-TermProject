package com.TheGame.GameScene.Objects;

public enum BulletType {
    DEFAULT     ("bullet", 5.0f, 1.0f)
    ;

    private final String spriteName;
    private final double speed;
    private final double damage;
    
    BulletType(String spriteName, double speed, double damage) {
        this.spriteName = spriteName;
        this.speed = speed;
        this.damage = damage;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public double getSpeed() {
        return speed;
    }

    public double getDamage() {
        return damage;
    }
}
