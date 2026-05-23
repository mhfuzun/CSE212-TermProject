package com.TheGame.Tank;

import com.TheGame.GameAssets;
import com.TheGame.GameCfg;
import com.TheGame.Map.MapManager;
import com.TheGame.Objects.Bullet;
import com.TheGame.Objects.BulletType;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.TheGame.Types.Damage;
import com.TheGame.Types.DamageType;
import com.TheGame.Types.GameEntity;

import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public abstract class Tank extends PortakalScript implements Collisions, GameEntity {
    protected TankType type;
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

    public Tank(TankType type) {
        super();
        this.type = type;
        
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
        animationController.buildClips(GameAssets.gameAtlas, type);

        animationComponent.play("born");
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character
        if (!readyToPlay) {
            waitForBorn -= deltaTime;
            if (waitForBorn < 0) {
                readyToPlay = true;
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
        if (health <= 0) {
            if (type.isBot()) mapManager.killEnemyTank((EnemyTank)this);
            else mapManager.killPlayerTank((PlayerTank)this);
        }
    }

    private void applyDamage(double damage) {
        health -= damage;
        checkHealth();
    }

    @Override
    public void getDamage(Damage damage) {
        if (!readyToPlay) return;

        if (damage.getType() == DamageType.BULLET) {
            applyDamage(damage.getDamage());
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

    public boolean canBreakSteelBlocks() {
        return type.canBreakSteelBlocks();
    }

    public void attack(Vector2 direction, BulletType bulletType) {
        SoundManager.playSound(SoundType.ATTACK);
        InstanceFromScript(200, "bullet", new Bullet(bulletType, this, getTransform(), direction));
    }
}
