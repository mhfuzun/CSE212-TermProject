package com.PortakalMini.Services;

import com.PortakalMini.Components.Component;
import com.PortakalMini.Components.ScriptComponent;
import com.PortakalMini.Scene.Scene;

public class ScriptService extends Service<ScriptComponent<?>> {
    private boolean started;

    public ScriptService(Scene scene) {
        super(scene);
        started = false;
    }

    @Override
    public void Start() {
        started = true;
        beginIteration();

        for (ScriptComponent<?> controller : getComponents()) {
            if (!isPendingRemove(controller)) {
                controller.Start();
            }
        }

        finishIteration(false);
    }

    @Override
    public void Update(double deltaTime) {
        applyPendingChanges();
        beginIteration();

        for (ScriptComponent<?> controller : getComponents()) {
            if (!isPendingRemove(controller)) {
                controller.Update(deltaTime);
            }
        }

        finishIteration();
    }

    public void addScript(ScriptComponent<?> controller) {
        add(controller);
    }

    public void removeScript(Component controller) {
        if (controller instanceof ScriptComponent<?> scriptController) {
            remove(scriptController);
        }
    }

    @Override
    protected void onComponentAdded(ScriptComponent<?> controller) {
        if (started) {
            controller.Start();
        }
    }
}
