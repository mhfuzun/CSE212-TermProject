package com.TheGame.GameScene.Tank;

import java.util.Random;

import com.TheGame.GameCfg;
import com.PortakalMini.Types.*;
import com.TheGame.GameScene.Map.Block;
import com.TheGame.GameScene.Map.BlockType;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.AudioSourceComponent;
import com.PortakalMini.Components.ColliderComponent;


public class EnemyTankController extends PortakalScript {
    private static final double TARGET_REACHED_DISTANCE = 0.05f;
    private static final double STUCK_EPSILON = 0.004f;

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
    private double stuckTimer;
    private Vector2 lastPosition;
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
        stuckTimer = 0;
        lastPosition = new Vector2(getTransform().position);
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
            moveLimitTimer = GameCfg.ENEMY_MOVE_LIMIT_INTERVAL;
        }

        handleStuck(deltaTime);
        shoot(deltaTime);
    }

    public void onTankCollision(ColliderComponent<?> other) {
        if (!tank.isReadyToPlay() || freeze || !isWall(other)) {
            return;
        }

        if (obstacleReactionTimer <= 0) {
            tank.attack(direction, tank.getType().getBulletType());
            obstacleReactionTimer = GameCfg.ENEMY_OBSTACLE_REACTION_INTERVAL;
        }

        if (isSteelBlock(other) && !tank.canBreakSteelBlocks()) {
            chooseEscapeDirection();
        } else if (isSideWall(other)) {
            chooseEscapeDirection();
        } else if (isMapBlock(other) && random.nextBoolean()) {
            chooseEscapeDirection();
        }
    }

    private void refreshTarget(double deltaTime) {
        targetRefreshTimer -= deltaTime;

        if (targetPosition == null || targetRefreshTimer <= 0) {
            targetPosition = tank.mapManager.getEnemyTargetPosition((EnemyTank)tank);
            targetRefreshTimer = GameCfg.ENEMY_TARGET_REFRESH_INTERVAL;
        }
    }

    private void chooseDirection() {
        if (targetPosition == null) return;

        Vector2 delta = targetPosition.sub(getTransform().position);

        if (delta.length() <= TARGET_REACHED_DISTANCE) {
            return;
        }

        if (random.nextDouble() < GameCfg.ENEMY_RANDOM_TURN_CHANCE) {
            chooseRandomDirection();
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

    private void shoot(double deltaTime) {
        shootTimer -= deltaTime;

        if (targetPosition != null && shootTimer <= tank.getAttackCooldown() && aimAtAlignedTarget()) {
            tank.attack(direction, tank.getType().getBulletType());
            resetShootTimer();
            return;
        }

        if (shootTimer <= 0) {
            tank.attack(direction, tank.getType().getBulletType());
            resetShootTimer();
        }
    }

    private void resetShootTimer() {
        shootTimer = GameCfg.ENEMY_MIN_SHOOT_INTERVAL
            + random.nextDouble() * (GameCfg.ENEMY_MAX_SHOOT_INTERVAL - GameCfg.ENEMY_MIN_SHOOT_INTERVAL);
    }

    private boolean aimAtAlignedTarget() {
        Vector2 delta = targetPosition.sub(getTransform().position);

        if (Math.abs(delta.x) <= GameCfg.ENEMY_ALIGNED_SHOT_DISTANCE && Math.abs(delta.y) > 0.4) {
            direction = new Vector2(0, Math.signum(delta.y));
            playMoveAnimation();
            return true;
        }

        if (Math.abs(delta.y) <= GameCfg.ENEMY_ALIGNED_SHOT_DISTANCE && Math.abs(delta.x) > 0.4) {
            direction = new Vector2(Math.signum(delta.x), 0);
            playMoveAnimation();
            return true;
        }

        return false;
    }

    private void handleStuck(double deltaTime) {
        if (lastPosition == null) {
            lastPosition = new Vector2(getTransform().position);
            return;
        }

        double moved = getTransform().position.sub(lastPosition).length();

        if (direction.length() > 0 && moved < STUCK_EPSILON) {
            stuckTimer += deltaTime;
        } else {
            stuckTimer = 0;
        }

        if (stuckTimer >= GameCfg.ENEMY_STUCK_CHECK_TIME) {
            chooseEscapeDirection();
            stuckTimer = 0;
        }

        lastPosition = new Vector2(getTransform().position);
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

    private void chooseEscapeDirection() {
        if (Math.abs(direction.x) > 0) {
            direction = random.nextBoolean() ? new Vector2(0, 1) : new Vector2(0, -1);
        } else if (Math.abs(direction.y) > 0) {
            direction = random.nextBoolean() ? new Vector2(1, 0) : new Vector2(-1, 0);
        } else {
            chooseRandomDirection();
        }

        avoidObstacleTimer = GameCfg.ENEMY_AVOID_OBSTACLE_TIME;
    }

    private void chooseRandomDirection() {
        int id = random.nextInt(4);

        if (id == 0) direction = new Vector2(1, 0);
        else if (id == 1) direction = new Vector2(-1, 0);
        else if (id == 2) direction = new Vector2(0, 1);
        else direction = new Vector2(0, -1);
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
