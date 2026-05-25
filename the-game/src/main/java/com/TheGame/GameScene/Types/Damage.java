package com.TheGame.GameScene.Types;

public abstract class Damage {
    private final DamageType type;
    private final GameEntity owner;
    private final double damage;
    
    public Damage(DamageType type, GameEntity owner, double damage) {
        this.type = type;
        this.owner = owner;
        this.damage = damage;
    }

    public DamageType getType() {
        return type;
    }

    public GameEntity getOwner() {
        return owner;
    }

    public double getDamage() {
        return damage;
    }
}
