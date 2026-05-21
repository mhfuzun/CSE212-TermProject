package com.TheGame.Objects;

public enum PowerUpType {
    /*  Kalkan - 
            Shield makes the player's tank invulnerable to attack for a
        period of time
     */
    SHIELD(0, 10),

    /*  Saat - freezes all enemy tanks for a period of time */
    CLOCK(1, 10),

    /*  Kürek - adds steel walls around the base for a period of time and */
    SHOVEL(2, 10),

    /*  Yıldız 
            Star improves player's Tank (having one star make shots
        faster, having two stars allow two simultaneous shots,
        having three stars allow the player to destroy steel)
    */
    STAR(3, 10),

    /*  Bomba - destroys all visible enemy tanks */
    BOMB(4, 10),

    /*  Tank - gives an extra life */
    TANK(5, 10)
    ;

    private final int spriteID;
    private final int duration;

    PowerUpType(int spriteID, int duration) {
        this.spriteID = spriteID;
        this.duration = duration;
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
}
