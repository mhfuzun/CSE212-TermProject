package com.TheGame.Tank;

import com.PortakalMini.Asset.Image.*;

public class EnemyTank extends Tank {
    private EnemyTankController enemyController;

    public EnemyTank(SpriteAtlas battleCityAtlas, TankType type) {
        super(battleCityAtlas, type);
    }

    @Override
    public void Start() {
        super.Start();

        enemyController = addScript(new EnemyTankController(
            this, animationComponent, audioSourceComponent
        )).getScript();
    }
}
