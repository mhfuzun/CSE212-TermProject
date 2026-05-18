package com.PortakalMini.Components.Animation;

import com.PortakalMini.Asset.Image.Sprite;

import java.util.List;
import java.util.ArrayList;


public class List2Frames {
    public static List<AnimationFrame> convert(List<Sprite> sprites, double duration) {
        List<AnimationFrame> frames = new ArrayList<>();
        for (Sprite sprite : sprites) {
            frames.add(new AnimationFrame(sprite, duration));
        }
        return frames;
    }
}
