package com.PortakalMini.Components;

import com.PortakalMini.Asset.Sound.Sound;

public class AudioSourceComponent extends Component {
    private Sound sound;
    // private boolean playOnStart;
    // private boolean loop;

    public AudioSourceComponent() {
        this.sound = null;
    }

    public AudioSourceComponent(String path) {
        this.sound = new Sound(path);
    }

    // public void setPlayOnStart(boolean playOnStart) {
    //     this.playOnStart = playOnStart;
    // }

    // public void setLoop(boolean loop) {
    //     this.loop = loop;
    // }

    // public void start() {
    //     if (playOnStart) {
    //         if (loop) {
    //             sound.loop();
    //         } else {
    //             sound.play();
    //         }
    //     }
    // }

    public void play() {
        if (sound == null) throw new IllegalStateException("Sound is null");

        sound.play();
    }

    public void stop() {
        if (sound == null) throw new IllegalStateException("Sound is null");
        
        sound.stop();
    }

    public Sound getSound() {
        return sound;
    }

    public void setSound(Sound sound) {
        this.sound = sound;
    }
}
