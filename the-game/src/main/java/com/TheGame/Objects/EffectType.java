package com.TheGame.Objects;

import java.util.ArrayList;
import java.util.List;

import com.TheGame.SoundManager.SoundType;

public enum EffectType {
    BORN        (new ArrayList<String>(
        List.of("star_0_0", "star_0_1",
                "star_0_2", "star_0_3"
    )), null, 1.0f),

    EXPLOSION_LONG   (new ArrayList<String>(
        List.of("explosion1_0_0", "explosion1_0_1", "explosion1_0_2",
                "explosion2_0_0", "explosion2_0_1"
    )), SoundType.DIE, 0.05f),

    EXPLOSION_HALF   (new ArrayList<String>(
        List.of("explosion1_0_0", "explosion1_0_1", "explosion1_0_2"
    )), SoundType.DIE, 0.05f),
    ;

    private final List<String> spriteNames;
    private final SoundType soundType;
    private final double frameElapse;
    
    private EffectType(List<String> spriteNames, SoundType soundType, double frameElapse) {
        this.spriteNames = spriteNames;
        this.soundType = soundType;
        this.frameElapse = frameElapse;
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
}
