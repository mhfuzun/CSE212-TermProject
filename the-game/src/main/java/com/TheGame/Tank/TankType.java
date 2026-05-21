package com.TheGame.Tank;

import com.TheGame.Objects.BulletType;

public enum TankType {
    PLAYER1 ("P1", TankColor.YELLOW.getName(), 1, 1, 3.0f, 0.5f, BulletType.DEFAULT),
    PLAYER2 ("P2", TankColor.GREEN.getName(), 1, 1, 3.0f, 0.5f, BulletType.DEFAULT),
    ENEMY1 ("E1", TankColor.BLUE.getName(), 1, 1, 2.0f, 0.5f, BulletType.DEFAULT),
    ;

    private final String name;
    private final String spriteColor;
    private final int spriteRow;
    private final int maxHealth;
    private final double speed;
    private final double attackCooldown;
    private final BulletType bulletType;

    private TankType(String name, String spriteColor, int spriteRow, int maxHealth, double speed,
            double attackCooldown, BulletType bulletType) {
        this.name = name;
        this.spriteColor = spriteColor;
        this.spriteRow = spriteRow;
        this.maxHealth = maxHealth;
        this.speed = speed;
        this.attackCooldown = attackCooldown;
        this.bulletType = bulletType;
    }

    public String getName() {
        return name;
    }

    public String getSpriteColor() {
        return spriteColor;
    }

    public int getSpriteRow() {
        return spriteRow;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public double getSpeed() {
        return speed;
    }

    public double getAttackCooldown() {
        return attackCooldown;
    }

    public BulletType getBulletType() {
        return bulletType;
    }

    private static enum TankColor {
        BLUE ("blue"),
        YELLOW ("yellow"),
        RED ("red"),
        GREEN ("green"),
        ;

        private final String name;

        private TankColor(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}
