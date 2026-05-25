package com.TheGame.GameScene.Tank;

import com.TheGame.GameScene.Objects.BulletType;
import com.TheGame.GameScene.Types.PlayerScoreType;
import com.TheGame.GameScene.Types.PlayerScoreTypeEnemy;

public enum TankType {
    PLAYER1 ("P1", TankColor.YELLOW.getName(), 0, false, 1, 3.0f, 0.5f, BulletType.DEFAULT, false, 0),
    PLAYER2 ("P2", TankColor.GREEN.getName(), 0, false, 1, 3.0f, 0.5f, BulletType.DEFAULT, false, 0),
    ENEMY_BASIC ("E1", TankColor.BLUE.getName(), 1, true, 1, 2.0f, 0.5f, BulletType.DEFAULT, false, 100),
    ENEMY_FAST ("E2", TankColor.BLUE.getName(), 2, true, 1, 3.0f, 0.4f, BulletType.DEFAULT, false, 200),
    ENEMY_ARMOR ("E3", TankColor.BLUE.getName(), 3, true, 3, 1.6f, 0.7f, BulletType.DEFAULT, false, 300),
    ENEMY_STEEL_BREAKER ("E4", TankColor.BLUE.getName(), 4, true, 1, 2.1f, 0.6f, BulletType.DEFAULT, true, 400),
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
    private final int xpValue;

    private TankType(String name, String spriteColor, int spriteRow, boolean bot, int maxHealth, double speed,
            double attackCooldown, BulletType bulletType, boolean breakSteelBlocks, int xpValue) {
        this.name = name;
        this.spriteColor = spriteColor;
        this.spriteRow = spriteRow;
        this.bot = bot;
        this.maxHealth = maxHealth;
        this.speed = speed;
        this.attackCooldown = attackCooldown;
        this.bulletType = bulletType;
        this.breakSteelBlocks = breakSteelBlocks;
        this.xpValue = xpValue;
    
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

    public int getXpValue() {
        return xpValue;
    }

    public PlayerScoreType getPlayerScoreType() {
        return new PlayerScoreTypeEnemy(this);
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
