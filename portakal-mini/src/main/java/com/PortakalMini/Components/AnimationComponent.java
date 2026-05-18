package com.PortakalMini.Components;

import com.PortakalMini.Entity;
import com.PortakalMini.Components.Animation.AnimationClip;

import java.util.HashMap;
import java.util.Map;

public class AnimationComponent extends Component {
    private Map<String, AnimationClip> animations;
    private AnimationClip currentClip;
    private String currentClipName;
    private int currentFrameIndex;
    private double frameTimer;
    private double speed;

    private boolean playing;
    private boolean paused;
    private SpriteRendererComponent spriteRenderer;

    public AnimationComponent(SpriteRendererComponent spriteRenderer) {
        super();
        animations = new HashMap<>();
        currentClip = null;
        currentClipName = null;
        currentFrameIndex = 0;
        frameTimer = 0;
        speed = 1.0;
        playing = true;
        paused = false;
        
        this.spriteRenderer = spriteRenderer;
    }

    public AnimationComponent() {
        this(null);
    }

    public void onAttach(Entity entity) {
        setOwner(entity);
        setSpriteRenderer(
            getOwner().getComponent(SpriteRendererComponent.class)
        );
    }

    public void setSpriteRenderer(SpriteRendererComponent spriteRenderer) {
        this.spriteRenderer = spriteRenderer;
    }

    public SpriteRendererComponent getSpriteRenderer() {
        return spriteRenderer;
    }

    public void addClip(AnimationClip clip) {
        if (clip == null) {
            throw new IllegalArgumentException("Animation clip cannot be null");
        }

        animations.put(clip.getName(), clip);
    }

    public void removeClip(String name) {
        animations.remove(name);
    }

    public void stop() {
        playing = false;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public boolean isPlaying() {
        return playing;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }

    public void play(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Animation name cannot be null");
        }

        AnimationClip nextClip = animations.get(name);
        if (nextClip == null) {
            throw new IllegalArgumentException("Animation clip not found: " + name);
        }

        if (nextClip.getFrames().isEmpty()) {
            throw new IllegalArgumentException("Animation clip has no frames: " + name);
        }

        if (playing && !paused && name.equals(currentClipName)) {
            return;
        }

        currentClip = nextClip;
        currentClipName = name;
        currentFrameIndex = 0;
        frameTimer = 0;
        playing = true;
        paused = false;

        applyCurrentFrame();
    }

    public void update(double deltaTime) {
        if (currentClip == null) return;
        if (!playing) return;
        if (paused) return;
        ensureSpriteRenderer();
        if (spriteRenderer == null) return;

        frameTimer += deltaTime * speed;

        while (frameTimer >= currentClip.getFrames().get(currentFrameIndex).getDuration()) {
            double duration = currentClip.getFrames().get(currentFrameIndex).getDuration();
            frameTimer -= duration;
            currentFrameIndex++;

            if (currentFrameIndex >= currentClip.getFrames().size()) {
                if (currentClip.isLoop()) {
                    currentFrameIndex = 0;
                } else {
                    currentFrameIndex = currentClip.getFrames().size() - 1;
                    playing = false;
                    frameTimer = 0;
                }
            }

            applyCurrentFrame();

            if (!playing) {
                break;
            }
        }
    }

    private void applyCurrentFrame() {
        ensureSpriteRenderer();

        if (spriteRenderer == null) {
            return;
        }

        spriteRenderer.setSprite(
            currentClip.getFrames().get(currentFrameIndex).getSprite()
        );
    }

    private void ensureSpriteRenderer() {
        if (spriteRenderer == null && getOwner() != null) {
            spriteRenderer = getOwner().getComponent(SpriteRendererComponent.class);
        }
    }
}
