package com.PortakalMini.Services;

import com.PortakalMini.Components.Component;
import com.PortakalMini.Scene.Scene;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class Service<T extends Component> {
    private Scene scene;
    private final List<T> components;
    private final List<T> pendingAdd;
    private final List<T> pendingRemove;
    private boolean iterating;

    public Service(Scene scene) {
        this.scene = scene;
        
        components = new ArrayList<>();
        pendingAdd = new ArrayList<>();
        pendingRemove = new ArrayList<>();
        iterating = false;
    }

    public void Start() {
    }

    public void Update(double deltaTime) {
    }

    public final void add(T component) {
        if (component == null || contains(component)) {
            return;
        }

        if (iterating) {
            if (!pendingAdd.contains(component)) {
                pendingAdd.add(component);
            }
            pendingRemove.remove(component);
            return;
        }

        addNow(component);
    }

    public final void remove(T component) {
        if (component == null) {
            return;
        }

        pendingAdd.remove(component);

        if (iterating) {
            if (components.contains(component) && !pendingRemove.contains(component)) {
                pendingRemove.add(component);
            }
            return;
        }

        if (components.remove(component)) {
            onComponentRemoved(component);
        }

        pendingRemove.remove(component);
    }

    protected final void applyPendingChanges() {
        applyPendingRemoves();
        applyPendingAdds();
    }

    protected final void beginIteration() {
        iterating = true;
    }

    protected final void finishIteration() {
        finishIteration(true);
    }

    protected final void finishIteration(boolean applyAdds) {
        iterating = false;
        applyPendingRemoves();

        if (applyAdds) {
            applyPendingAdds();
        }
    }

    protected final boolean isPendingRemove(T component) {
        return pendingRemove.contains(component);
    }

    protected final List<T> getComponents() {
        return Collections.unmodifiableList(components);
    }

    protected final List<T> getMutableComponents() {
        return components;
    }

    protected final void sortComponents(Comparator<T> comparator) {
        components.sort(comparator);
    }

    protected boolean canAdd(T component) {
        return component.getOwner() != null;
    }

    protected void onComponentAdded(T component) {
    }

    protected void onComponentRemoved(T component) {
    }

    private void addNow(T component) {
        if (!canAdd(component) || components.contains(component)) {
            return;
        }

        components.add(component);
        onComponentAdded(component);
    }

    private void applyPendingAdds() {
        if (pendingAdd.isEmpty()) {
            return;
        }

        List<T> additions = new ArrayList<>(pendingAdd);
        pendingAdd.clear();

        for (T component : additions) {
            addNow(component);
        }
    }

    private void applyPendingRemoves() {
        if (pendingRemove.isEmpty()) {
            return;
        }

        for (T component : new ArrayList<>(pendingRemove)) {
            if (components.remove(component)) {
                onComponentRemoved(component);
            }
        }

        pendingRemove.clear();
    }

    private boolean contains(T component) {
        return components.contains(component) || pendingAdd.contains(component);
    }

    public Scene getScene() {
        return scene;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    
}
