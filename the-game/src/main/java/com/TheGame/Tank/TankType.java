package com.TheGame.Tank;

import com.TheGame.Objects.BulletType;

public enum TankType {
    PLAYER1 ("P1", TankColor.YELLOW.getName(), 1, false, 1, 3.0f, 0.5f, BulletType.DEFAULT, false),
    PLAYER2 ("P2", TankColor.GREEN.getName(), 1, false, 1, 3.0f, 0.5f, BulletType.DEFAULT, false),
    ENEMY_BASIC ("E1", TankColor.BLUE.getName(), 1, true, 1, 2.0f, 0.5f, BulletType.DEFAULT, false),
    ENEMY_FAST ("E2", TankColor.BLUE.getName(), 2, true, 1, 3.0f, 0.4f, BulletType.DEFAULT, false),
    ENEMY_ARMOR ("E3", TankColor.BLUE.getName(), 3, true, 2, 1.6f, 0.7f, BulletType.DEFAULT, false),
    ENEMY_STEEL_BREAKER ("E4", TankColor.BLUE.getName(), 4, true, 1, 2.1f, 0.6f, BulletType.DEFAULT, true),
    ;

    private final String name;
    private final String spriteColor;
    private final int spriteRow;
    private final boolean bot;
    private final int maxHealth;
    private final double speed;
    private final double attackCooldown;
    private final BulletType bulletType;
    private final boolean breakSteelBlocks;

    private TankType(String name, String spriteColor, int spriteRow, boolean bot, int maxHealth, double speed,
            double attackCooldown, BulletType bulletType, boolean breakSteelBlocks) {
        this.name = name;
        this.spriteColor = spriteColor;
        this.spriteRow = spriteRow;
        this.bot = bot;
        this.maxHealth = maxHealth;
        this.speed = speed;
        this.attackCooldown = attackCooldown;
        this.bulletType = bulletType;
        this.breakSteelBlocks = breakSteelBlocks;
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

    public boolean isBot() {
        return bot;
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

    public boolean canBreakSteelBlocks() {
        return breakSteelBlocks;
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
