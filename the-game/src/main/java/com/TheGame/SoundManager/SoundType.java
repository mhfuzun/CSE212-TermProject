package com.TheGame.SoundManager;

public enum SoundType {
    TRACK1              ("1 - Track 1.wav", false),
    // MOVE                (),
    ATTACK              ("SFX 13.wav", false),
    // HIT,
    // EXPLOSION,
    POWERUP_CREATED     ("SFX 7.wav", false),
    POWERUP_GAINED      ("SFX 17.wav", false),
    // ENEMY_CREATED,
    DIE                 ("SFX 8.wav", false),
    PAUSE               ("SFX 2.wav", false),
    BASEDOWN            ("SFX 5.wav", false),
    BREAK_BRICK         ("SFX 10.wav", false),
    BREAK_SIDEWALL      ("SFX 11.wav", false),
    COUNTUP             ("SFX 16.wav", false),
    POWERUP_EXTRAHEAL   ("SFX 4.wav", false),
    POWERUP_STAR        ("SFX 3.wav", false),
    ;

    private final String path;
    private final boolean loop;

    SoundType(String path, boolean loop) {
        this.path = path;
        this.loop = loop;    
    }

    public String getPath() {
        return "sounds/" + path;
    }

    public boolean isLoop() {
        return loop;
    }
}
