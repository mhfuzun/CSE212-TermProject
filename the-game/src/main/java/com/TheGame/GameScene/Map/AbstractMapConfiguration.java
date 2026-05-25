package com.TheGame.GameScene.Map;

import java.util.List;

import com.PortakalMini.Types.Vector2;
import com.TheGame.GameScene.Tank.TankType;

public abstract class AbstractMapConfiguration {
    private final boolean userCreated;

    public AbstractMapConfiguration(boolean userCreated) {
        this.userCreated = userCreated;
    }

    public AbstractMapConfiguration() {
        this(false);
    }

    public boolean isUserCreated() {
        return userCreated;
    }
    
    public abstract String getName();
    public abstract int getLevelid();
    public abstract String[] getMapLayout();
    public abstract List<Vector2> getEnemySpamPoints();
    public abstract List<Vector2> getEnemySpawnPoints();
    public abstract List<Vector2> getPlayerSpawnPoints();
    public abstract int getEnemyCount();
    public abstract List<TankType> getEnemyTankTypes();
    public abstract TankType getEnemyTankType(int index);
    public abstract int geyMapLayoutWidth();
    public abstract Vector2 getBirdPosition();
    public abstract int geyMapLayoutHeight();
}
