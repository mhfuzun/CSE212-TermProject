package com.TheGame.Tank;

import java.util.Random;

import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.AudioSourceComponent;
import com.PortakalMini.Components.ColliderComponent;
import com.TheGame.Map.Block;
import com.TheGame.Map.BlockType;


public class EnemyTankController extends PortakalScript {
    private static final double TARGET_REFRESH_INTERVAL = 2.0f;
    private static final double MIN_SHOOT_INTERVAL = 0.8f;
    private static final double MAX_SHOOT_INTERVAL = 2.4f;
    private static final double OBSTACLE_REACTION_INTERVAL = 0.6f;
    private static final double AVOID_OBSTACLE_TIME = 0.9f;
    private static final double TARGET_REACHED_DISTANCE = 0.05f;
    private static final double MOVE_LIMIT_INTERVAL = 0.06f;

    private AnimationComponent animationComponent;
    private AudioSourceComponent audioSourceComponent;

    private Tank tank;
    private Vector2 direction;
    private Vector2 targetPosition;
    private double targetRefreshTimer;
    private double shootTimer;
    private double obstacleReactionTimer;
    private double avoidObstacleTimer;
    private double moveLimitTimer;
    private boolean freeze;
    private Random random;

    public EnemyTankController(
        Tank tank, 
        AnimationComponent animationComponent, 
        AudioSourceComponent audioSourceComponent
    ) {
        super();
        this.tank = tank;
        this.animationComponent = animationComponent;
        this.audioSourceComponent = audioSourceComponent;
        this.random = new Random();
    }
    
    @Override
    public void Start() {
        // Initialization logic for the enemy tank
        direction = new Vector2(0, -1);
        targetPosition = null;
        targetRefreshTimer = 0;
        obstacleReactionTimer = 0;
        avoidObstacleTimer = 0;
        moveLimitTimer = 0;
        resetShootTimer();
    }

    @Override
    public void Update(double deltaTime) {
        // AI logic for the enemy tank
        if (!tank.isReadyToPlay()) return;
        if (freeze) return;

        if (obstacleReactionTimer > 0) {
            obstacleReactionTimer -= deltaTime;
        }

        if (avoidObstacleTimer > 0) {
            avoidObstacleTimer -= deltaTime;
        }

        if (moveLimitTimer > 0) {
            moveLimitTimer -= deltaTime;
        }

        refreshTarget(deltaTime);

        if (avoidObstacleTimer <= 0) {
            chooseDirection();
        }

        if (moveLimitTimer <= 0) {
            move(deltaTime);
            moveLimitTimer = MOVE_LIMIT_INTERVAL;
        }
        shootRandomly(deltaTime);
    }

    public void onTankCollision(ColliderComponent<?> other) {
        if (!tank.isReadyToPlay() || freeze || !isWall(other)) {
            return;
        }

        if (obstacleReactionTimer <= 0) {
            tank.attack(direction, tank.getType().getBulletType());
            obstacleReactionTimer = OBSTACLE_REACTION_INTERVAL;
        }

        if (isSteelBlock(other) && !tank.canBreakSteelBlocks()) {
            chooseRandomSideDirection();
        } else if (isSideWall(other)) {
            chooseRandomSideDirection();
        }
    }

    private void refreshTarget(double deltaTime) {
        targetRefreshTimer -= deltaTime;

        if (targetPosition == null || targetRefreshTimer <= 0) {
            targetPosition = tank.mapManager.getEnemyTargetPosition((EnemyTank)tank);
            targetRefreshTimer = TARGET_REFRESH_INTERVAL;
        }
    }

    private void chooseDirection() {
        if (targetPosition == null) return;

        Vector2 delta = targetPosition.sub(getTransform().position);

        if (delta.length() <= TARGET_REACHED_DISTANCE) {
            return;
        }

        boolean moveHorizontal = Math.abs(delta.x) > Math.abs(delta.y);

        if (moveHorizontal) {
            direction = new Vector2(Math.signum(delta.x), 0);
        } else {
            direction = new Vector2(0, Math.signum(delta.y));
        }
    }

    private void move(double deltaTime) {
        if (direction.length() == 0) {
            animationComponent.stop();
            return;
        }

        getTransform().translate(direction.scale(tank.getType().getSpeed() * deltaTime));
        playMoveAnimation();
    }

    private void playMoveAnimation() {
        if (direction.x > 0) {
            animationComponent.play("moveRight");
        } else if (direction.x < 0) {
            animationComponent.play("moveLeft");
        } else if (direction.y > 0) {
            animationComponent.play("moveForward");
        } else {
            animationComponent.play("moveBackward");
        }
    }

    private void shootRandomly(double deltaTime) {
        shootTimer -= deltaTime;

        if (shootTimer <= 0) {
            tank.attack(direction, tank.getType().getBulletType());
            resetShootTimer();
        }
    }

    private void resetShootTimer() {
        shootTimer = MIN_SHOOT_INTERVAL + random.nextDouble() * (MAX_SHOOT_INTERVAL - MIN_SHOOT_INTERVAL);
    }

    private boolean isWall(ColliderComponent<?> other) {
        return other != null && (isSideWall(other) || isMapBlock(other));
    }

    private boolean isSideWall(ColliderComponent<?> other) {
        return other.getOwner() != null && other.getOwner().getName().startsWith("sideWall_");
    }

    private boolean isMapBlock(ColliderComponent<?> other) {
        return other.getOwner() != null && other.getOwner().getName().startsWith("map_block_");
    }

    private boolean isSteelBlock(ColliderComponent<?> other) {
        if (!isMapBlock(other)) {
            return false;
        }

        for (PortakalScript script : other.getOwner().getScripts()) {
            if (script instanceof Block block) {
                return block.getType() == BlockType.STEEL;
            }
        }

        return false;
    }

    private void chooseRandomSideDirection() {
        direction = random.nextBoolean() ? new Vector2(1, 0) : new Vector2(-1, 0);
        avoidObstacleTimer = AVOID_OBSTACLE_TIME;
    }

    public void freeze() {
        this.freeze = true;
        animationComponent.stop();
    }

    public boolean isFreeze() {
        return this.freeze;
    }

    public void resume() {
        this.freeze = false;
        resetShootTimer();
    }
}
