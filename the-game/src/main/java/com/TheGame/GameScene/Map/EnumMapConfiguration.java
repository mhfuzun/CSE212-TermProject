package com.TheGame.GameScene.Map;

import java.util.List;

import com.PortakalMini.Types.Vector2;
import com.TheGame.GameScene.Tank.TankType;

public class EnumMapConfiguration extends AbstractMapConfiguration {
    private final MapData mapData;

    public EnumMapConfiguration(MapData mapData) {
        super(false);
        this.mapData = mapData;
    }

    public MapData getMapData() {
        return mapData;
    }

    @Override
    public String getName() {
        return mapData.getName();
    }

    @Override
    public int getLevelid() {
        return mapData.getLevelid();
    }

    @Override
    public String[] getMapLayout() {
        return mapData.getMapLayout();
    }

    @Override
    public List<Vector2> getEnemySpamPoints() {
        return mapData.getEnemySpamPoints();
    }

    @Override
    public List<Vector2> getEnemySpawnPoints() {
        return mapData.getEnemySpawnPoints();
    }

    @Override
    public List<Vector2> getPlayerSpawnPoints() {
        return mapData.getPlayerSpawnPoints();
    }

    @Override
    public int getEnemyCount() {
        return mapData.getEnemyCount();
    }

    @Override
    public List<TankType> getEnemyTankTypes() {
        return mapData.getEnemyTankTypes();
    }

    @Override
    public TankType getEnemyTankType(int index) {
        return mapData.getEnemyTankType(index);
    }

    @Override
    public int geyMapLayoutWidth() {
        return mapData.geyMapLayoutWidth();
    }

    @Override
    public Vector2 getBirdPosition() {
        return mapData.getBirdPosition();
    }

    @Override
    public int geyMapLayoutHeight() {
        return mapData.geyMapLayoutHeight();
    }
}
