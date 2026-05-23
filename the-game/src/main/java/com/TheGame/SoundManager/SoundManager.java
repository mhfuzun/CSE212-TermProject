package com.TheGame.SoundManager;

import com.PortakalMini.Asset.Sound.Sound;

import java.util.Map;
import java.util.HashMap;

public class SoundManager {
    private static Map<SoundType, Sound> sounds = new HashMap<>();

    public static void loadSounds() {
        sounds.clear();

        for (SoundType type : SoundType.values()) {
            try {
                sounds.put(type, new Sound(type.getPath()));
            } catch (RuntimeException e) {
                if (e.getMessage() == null) {
                    System.err.println("\nWarning: sound disabled: " + type + " and exception e.getMessage() is null");
                } else {
                    System.err.println(
                        "\nWarning: sound disabled: " + type + " (" + e.getMessage().replace('\n', ' ') + ")"
                    );   
                }
            }
        }
    }

    public static void playSound(SoundType type) {
        if (sounds.containsKey(type)) {
            sounds.get(type).play();
        } else {
            throw new IllegalArgumentException("This sound can not found, sound name: " + type.name());
        }
    }
}
