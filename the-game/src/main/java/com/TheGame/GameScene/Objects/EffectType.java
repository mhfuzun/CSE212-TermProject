package com.TheGame.GameScene.Objects;

import java.util.ArrayList;
import java.util.List;

import com.TheGame.SoundManager.SoundType;

public enum EffectType {
    BORN        (new ArrayList<String>(
        List.of("star_0_0", "star_0_1",
                "star_0_2", "star_0_3"
    )), null, 1.0f, 3.0),

    EXPLOSION_LONG   (new ArrayList<String>(
        List.of("explosion1_0_0", "explosion1_0_1", "explosion1_0_2",
                "explosion2_0_0", "explosion2_0_1"
    )), SoundType.DIE, 0.05f, 3.0),

    EXPLOSION_HALF   (new ArrayList<String>(
        List.of("explosion1_0_0", "explosion1_0_1", "explosion1_0_2"
    )), SoundType.DIE, 0.05f, 3.0),

    XP100   (new ArrayList<String>(
        List.of("xp_0_0")), null, 0.2f, 1.35),
    XP200   (new ArrayList<String>(
        List.of("xp_0_1")), null, 0.2f, 1.35),
    XP300   (new ArrayList<String>(
        List.of("xp_0_2")), null, 0.2f, 1.35),
    XP400   (new ArrayList<String>(
        List.of("xp_0_3")), null, 0.2f, 1.35),
    XP500   (new ArrayList<String>(
        List.of("xp_0_4")), null, 0.2f, 1.35),
    ;

    private final List<String> spriteNames;
    private final SoundType soundType;
    private final double frameElapse;
    private final double scale;
    
    private EffectType(List<String> spriteNames, SoundType soundType, double frameElapse, double scale) {
        this.spriteNames = spriteNames;
        this.soundType = soundType;
        this.frameElapse = frameElapse;
        this.scale = scale;
    }

    public List<String> getSpriteNames() {
        return spriteNames;
    }

    public SoundType getSoundType() {
        return soundType;
    }

    public double getDuration() {
        return frameElapse*getSpriteNames().size();
    }

    public double getScale() {
        return scale;
    }

    public static EffectType getEffectType(int xpValue) {
        switch (xpValue) {
            case 100: return XP100;
            case 200: return XP200;
            case 300: return XP300;
            case 400: return XP400;
            case 500: return XP500;
            default: throw new IllegalArgumentException("Invalid xpValue: " + xpValue);
        }
    }
}
