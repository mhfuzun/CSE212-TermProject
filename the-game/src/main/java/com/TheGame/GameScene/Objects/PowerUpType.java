package com.TheGame.GameScene.Objects;

import com.TheGame.GameScene.Types.PlayerScoreType;
import com.TheGame.GameScene.Types.PlayerScoreTypePowerUp;

public enum PowerUpType {
    /*  Kalkan - 
            Shield makes the player's tank invulnerable to attack for a
        period of time
     */
    SHIELD(0, 10, 10, 0),

    /*  Saat - freezes all enemy tanks for a period of time */
    CLOCK(1, 10, 10,0),

    /*  Kürek - adds steel walls around the base for a period of time and */
    SHOVEL(2, 10, 10, 0),

    /*  Yıldız 
            Star improves player's Tank (having one star make shots
        faster, having two stars allow two simultaneous shots,
        having three stars allow the player to destroy steel)
    */
    STAR(3, 10, 0, 0),

    /*  Bomba - destroys all visible enemy tanks */
    BOMB(4, 10, 0, 500),

    /*  Tank - gives an extra life */
    TANK(5, 10, 0, 0)
    ;

    private final int spriteID;
    private final int duration;
    private final int playerEffectTime;
    private final boolean incrementalUpdate; // ikinci alışta yeni bir özellik yerine öncekine süre ekle.
    private final int xpValue;

    PowerUpType(int spriteID, int duration, int playerEffectTime, int xpValue) {
        this.spriteID = spriteID;
        this.duration = duration;
        this.playerEffectTime = playerEffectTime;
        this.incrementalUpdate = true;
        this.xpValue = xpValue;
    }

    public int getSpriteID() {
        return spriteID;
    }

    public int getDuration() {
        return duration;
    }

    public String getSpriteName() {
        return "power_ups_" + 0 + "_" + getSpriteID();
    }

    public int getPlayerEffectTime() {
        return playerEffectTime;
    }

    public boolean isIncrementalUpdate() {
        return incrementalUpdate;
    }

    public int getXpValue() {
        return xpValue;
    }
    
    public PlayerScoreType getPlayerScoreType() {
        return new PlayerScoreTypePowerUp(this);
    }
}
