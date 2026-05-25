package com.TheGame.GameScene.Tank;

import com.PortakalMini.Components.ColliderComponent;

public class EnemyTank extends Tank {
    private EnemyTankController enemyController;

    private double freezeTimeRemaining;

    public EnemyTank(TankType type) {
        super(type);

        freezeTimeRemaining = 0;
    }

    @Override
    public void Start() {
        super.Start();

        enemyController = addScript(new EnemyTankController(
            this, animationComponent, audioSourceComponent
        )).getScript();
    }

    @Override
    public void Update(double deltaTime) {
        super.Update(deltaTime);

        if (enemyController.isFreeze()) {
            freezeTimeRemaining -= deltaTime;
            if (freezeTimeRemaining < 0) enemyController.resume(); 
        }
    }

    public void freezeWithTime(double time) {
        freezeTimeRemaining = time;
        animationComponent.stop();
        enemyController.freeze();
    }

    @Override
    public void onCollisionEnter(ColliderComponent<?> other) {
        super.onCollisionEnter(other);

        if (enemyController != null) {
            enemyController.onTankCollision(other);
        }
    }

    @Override
    public void onCollisionStay(ColliderComponent<?> other) {
        super.onCollisionStay(other);

        if (enemyController != null) {
            enemyController.onTankCollision(other);
        }
    }
}
