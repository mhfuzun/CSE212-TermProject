package com.PortakalMini.Services;

import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Scene.Scene;

public class AnimationService extends Service<AnimationComponent> {
    public AnimationService(Scene scene) {
        super(scene);
    }

    public void addAnimation(AnimationComponent animation) {
        add(animation);
    }

    public void removeAnimation(AnimationComponent animation) {
        remove(animation);
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        beginIteration();

        for (AnimationComponent animation : getComponents()) {
            if (!isPendingRemove(animation)) {
                animation.update(deltaTime);
            }
        }

        finishIteration();
    }
}
