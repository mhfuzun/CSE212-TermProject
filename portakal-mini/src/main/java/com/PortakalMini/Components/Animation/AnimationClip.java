package com.PortakalMini.Components.Animation;

import java.util.List;

public class AnimationClip {
    private List<AnimationFrame> frames;
    private boolean loop;
    private String name;

    public AnimationClip(String name, List<AnimationFrame> frames, boolean loop) {
        this.name = name;
        this.frames = frames;
        this.loop = loop;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<AnimationFrame> getFrames() {
        return frames;
    }

    public void setFrames(List<AnimationFrame> frames) {
        this.frames = frames;
    }

    public boolean isLoop() {
        return loop;
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }
}
