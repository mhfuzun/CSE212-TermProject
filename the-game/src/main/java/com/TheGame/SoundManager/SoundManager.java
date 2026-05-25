package com.TheGame.SoundManager;

import com.PortakalMini.Asset.Sound.Sound;

import java.util.Map;
import java.util.HashMap;

public class SoundManager {
    private static Map<SoundType, Sound> sounds = new HashMap<>();
    private static boolean soundEnabled = true;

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
        if (!soundEnabled) {
            return;
        }

        if (sounds.containsKey(type)) {
            sounds.get(type).play();
        }
    }

    public static void stopSound(SoundType type) {
        if (sounds.containsKey(type)) {
            sounds.get(type).stop();
        }
    }

    public static boolean isSoundEnabled() {
        return soundEnabled;
    }

    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
        if (!soundEnabled) {
            stopAllSounds();
        }
    }

    public static void toggleSoundEnabled() {
        setSoundEnabled(!soundEnabled);
    }

    private static void stopAllSounds() {
        for (Sound sound : sounds.values()) {
            sound.stop();
        }
    }
}
