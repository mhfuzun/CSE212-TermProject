package com.PortakalMini.Components;

import com.PortakalMini.Entity;
import com.PortakalMini.Script.*;

public class ScriptComponent<T extends PortakalScript> extends Component {
    private T script;

    public ScriptComponent() {
        super();
        this.script = null;
    }

    public T getScript() {
        return script;
    }

    public void setScript(T script) {
        if (script == null) {
            throw new IllegalArgumentException("Script cannot be null");
        }

        this.script = script;
        script.setOwner(getOwner());
    }

    @Override
    public void setOwner(Entity entity) {
        super.setOwner(entity);

        if (script != null) {
            script.setOwner(entity);
        }
    }

    public void Start() {
        if (script != null) script.Start();
    }

    public void Update(double deltaTime) {
        if (!isEnable()) return;
        if (script != null) script.Update(deltaTime);
    }
}
