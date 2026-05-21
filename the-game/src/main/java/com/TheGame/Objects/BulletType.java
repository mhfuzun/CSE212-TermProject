package com.TheGame.Objects;

public enum BulletType {
    DEFAULT     (1.0f)
    ;

    private final double damage;
    
    BulletType(double damage) {
        this.damage = damage;
    }

    public double getDamage() {
        return damage;
    }
}
