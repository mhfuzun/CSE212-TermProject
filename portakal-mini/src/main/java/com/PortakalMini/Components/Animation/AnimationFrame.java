package com.PortakalMini.Components.Animation;

import com.PortakalMini.Asset.Image.Sprite;

public class AnimationFrame {
    private Sprite sprite;
    private double duration;

    public AnimationFrame(Sprite sprite, double duration) {
        this.sprite = sprite;
        this.duration = duration;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

}
