package com.TheGame.GameScene.Tank;

import com.TheGame.GameAssets;
import com.TheGame.GameCfg;
import com.TheGame.GameScene.Map.MapManager;
import com.TheGame.GameScene.Objects.Bullet;
import com.TheGame.GameScene.Objects.BulletType;
import com.TheGame.GameScene.Types.Damage;
import com.TheGame.GameScene.Types.DamageType;
import com.TheGame.GameScene.Types.GameEntity;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public abstract class Tank extends PortakalScript implements Collisions, GameEntity {
    protected TankType type;
    protected int spriteRow;
    protected double health;
    protected MapManager mapManager;
    
    protected AnimationController animationController;

    protected SpriteRendererComponent spriteRenderer;
    protected AnimationComponent animationComponent;
    protected AudioSourceComponent audioSourceComponent;
    protected ColliderComponent<Tank> colliderComponent;
    protected RigidbodyComponent rigidbodyComponent;

    private boolean readyToPlay = false;
    private double waitForBorn = GameCfg.TANK_BORN_DURATION;
    private int activeBulletCount = 0;

    public Tank(TankType type) {
        super();
        this.type = type;
        this.spriteRow = type.getSpriteRow();
        
        this.health = type.getMaxHealth();
    }

    public void setMapManager(MapManager mapManager) {
        this.mapManager = mapManager;
    }

    @Override
    public void Start() {
        // Initialization logic for the main character
        // setTransform(new Transform());
        getTransform().scale(3);

        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(Sprite.empty());
        spriteRenderer.setLayer(2);
        spriteRenderer.setPivot(new Vector2(0.5f, 0.5f));
        audioSourceComponent = addComponent(new AudioSourceComponent());
        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        addPhysicsComponents();
        
        animationController = new AnimationController(animationComponent);
        animationController.buildClips(GameAssets.gameAtlas, type, spriteRow);

        setColliderEnabled(false);
        animationComponent.play("born");
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character
        if (!readyToPlay) {
            waitForBorn -= deltaTime;
            if (waitForBorn < 0) {
                readyToPlay = true;
                setColliderEnabled(true);
                animationComponent.play("idle");
            }
        }
    }

    public RigidbodyComponent getRigidbodyComponent() {
        return rigidbodyComponent;
    }

    public ColliderComponent<Tank> getColliderComponent() {
        return colliderComponent;
    }

    private void addPhysicsComponents() {
        colliderComponent = addComponent(new ColliderComponent<Tank>(false, false));
        colliderComponent.addRectangle(
            -0.125f,
            +0.125f,
            0.23f,
            0.23f
        );
        colliderComponent.addScript(this);

        rigidbodyComponent = addComponent(new RigidbodyComponent());
        rigidbodyComponent.setBodyType(RigidbodyBodyType.DYNAMIC);
        rigidbodyComponent.setUseGravity(false);
        rigidbodyComponent.setColliderComponent(colliderComponent);
    }

    public boolean isReadyToPlay() {
        return readyToPlay;
    }

    public void respawnAt(Transform spawnTransform) {
        health = type.getMaxHealth();
        readyToPlay = false;
        waitForBorn = GameCfg.TANK_BORN_DURATION;
        setColliderEnabled(false);

        getTransform().setPosition(new Vector2(spawnTransform.position));
        getTransform().setRotation(spawnTransform.rotation);

        if (rigidbodyComponent != null) {
            rigidbodyComponent.setVelocity(new Vector2());
        }

        if (animationComponent != null) {
            animationComponent.play("born");
        }
    }

    private void checkHealth() {
        checkHealth(null);
    }

    private void checkHealth(Damage damage) {
        if (health <= 0) {
            PlayerTank damageOwner = damage != null && damage.getOwner() instanceof PlayerTank player
                ? player
                : null;

            if (type.isBot()) mapManager.killEnemyTank((EnemyTank)this, damageOwner);
            else mapManager.killPlayerTank((PlayerTank)this);
        }
    }

    private void applyDamage(Damage damage) {
        health -= damage.getDamage();
        checkHealth(damage);
    }

    @Override
    public void getDamage(Damage damage) {
        if (!readyToPlay) return;

        if (damage.getType() == DamageType.BULLET) {
            applyDamage(damage);
        } else if (damage.getType() == DamageType.EXPLOSION) {
            //
        } 
    }

    @Override
    public void onCollisionEnter(ColliderComponent<?> other) {
        
    }

    @Override
    public void onCollisionExit(ColliderComponent<?> other) {
        
    }

    @Override
    public void onCollisionStay(ColliderComponent<?> other) {
        
    }

    public TankType getType() {
        return type;
    }

    public double getAttackCooldown() {
        return type.getAttackCooldown();
    }

    public int getSpriteRow() {
        return spriteRow;
    }

    protected void setSpriteRow(int spriteRow) {
        this.spriteRow = Math.max(0, Math.min(GameCfg.TANK_SPRITE_MAX_ROW, spriteRow));

        if (animationController != null) {
            animationController.buildClips(GameAssets.gameAtlas, type, this.spriteRow);
        }

        if (animationComponent != null && readyToPlay) {
            animationComponent.play("idle");
        }
    }

    public boolean canBreakSteelBlocks() {
        return type.canBreakSteelBlocks();
    }

    public int getMaxSimultaneousShots() {
        return 1;
    }

    public double getBulletSpeedMultiplier() {
        return 1.0;
    }

    public void bulletDestroyed() {
        activeBulletCount = Math.max(0, activeBulletCount - 1);
    }

    private void setColliderEnabled(boolean enabled) {
        if (colliderComponent != null) {
            colliderComponent.setEnable(enabled);
        }
    }

    public boolean attack(Vector2 direction, BulletType bulletType) {
        if (activeBulletCount >= getMaxSimultaneousShots()) {
            return false;
        }

        activeBulletCount++;
        SoundManager.playSound(SoundType.ATTACK);
        InstanceFromScript(200, "bullet", new Bullet(
            bulletType,
            this,
            getTransform(),
            direction,
            getBulletSpeedMultiplier()
        ));
        return true;
    }
}
