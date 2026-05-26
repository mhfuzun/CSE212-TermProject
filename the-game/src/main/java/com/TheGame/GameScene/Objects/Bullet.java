package com.TheGame.GameScene.Objects;

import com.PortakalMini.Types.*;
import com.TheGame.GameCfg;
import com.TheGame.GameAssets;
import com.TheGame.GameScene.Map.Block;
import com.TheGame.GameScene.Map.BlockType;
import com.TheGame.GameScene.Tank.Tank;
import com.TheGame.GameScene.Types.DamageBullet;
import com.TheGame.GameScene.Types.GameEntity;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class Bullet extends PortakalScript implements Collisions {
    private static final double SPAWN_OFFSET = 0.50f;

    private BulletType type;
    private GameEntity owner;
    private Transform transform;
    private double speed = 5.0f;
    private Vector2 direction;
    private boolean destroyed;
    
    private Sprite sprite;
    private SpriteRendererComponent spriteRenderer;
    private ColliderComponent<Bullet> colliderComponent;

    public Bullet(BulletType type, GameEntity owner, Transform transform, Vector2 direction) {
        this(type, owner, transform, direction, 1.0);
    }

    public Bullet(BulletType type, GameEntity owner, Transform transform, Vector2 direction, double speedMultiplier) {
        super();
        this.type = type;
        this.owner = owner;
        this.sprite = GameAssets.gameAtlas.getSpriteWidthName(type.getSpriteName());
        this.direction = new Vector2(direction).normalized();
        this.transform = new Transform(
            transform.getPosition().add(this.direction.normalized().scale(SPAWN_OFFSET)),
            transform.getRotation(),
            new Vector2(1, 1)
        );

        this.speed = type.getSpeed() * Math.max(0.1, speedMultiplier);
        this.destroyed = false;
    }

    @Override
    public void Start() {
        // Initialization logic for the block
        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(sprite);
        spriteRenderer.setLayer(2);
        spriteRenderer.setPivot(new Vector2(0.5f, 0.5f));

        colliderComponent = addComponent(new ColliderComponent<Bullet>(false, true));
        colliderComponent.addRectangle(
            -0.031f,
            +0.031f,
            0.062f,
            0.062f
        );
        colliderComponent.addScript(this);

        setTransform(transform);
        getTransform().scale(3);
        getTransform().setRotation(Math.toDegrees(Math.atan2(-direction.y, direction.x)) + 90);
    }

    @Override
    public void Update(double deltaTime) {
        // Bullet update logic
        Vector2 velocity = direction.scale(speed);
        Vector2 deltaMove = velocity.scale(deltaTime);

        getTransform().translate(deltaMove);
    }

    public GameEntity getOwner() {
        return owner;
    }

    @Override
    public void onCollisionEnter(ColliderComponent<?> other) {
        String objectName = other.getOwner().getName();

        // System.out.printf("Bullet (owned by %s) --> %s\n", owner, objectName);
        
        for (PortakalScript script : other.getOwner().getScripts()){
            if (script instanceof Bullet) {
                ((Bullet)script).destroySelf();
                destroySelf();
                return;
            }

            if (script instanceof GameEntity) {
                GameEntity target = (GameEntity)script;
                boolean canDamageTarget = true;

                if (objectName.startsWith("map_block_")) {
                    Block block = (Block)script;

                    if (block.getType() == BlockType.WATER) {
                        return;
                    }

                    canDamageTarget = block.getType().isBreakable();

                    if (
                        block.getType() == BlockType.STEEL
                        && owner instanceof Tank tank
                        && !tank.canBreakSteelBlocks()
                    ) {
                        canDamageTarget = false;
                    }
                }

                if (isFriendlyTank(target)) {
                    canDamageTarget = false;
                }

                if (canDamageTarget) {
                    target.getDamage(new DamageBullet(type, owner));
                }

                if (objectName.startsWith("sideWall_") || objectName.startsWith("map_block_")) {
                    InstanceFromScript(600, "explosion_half", 
                        new Effect(
                            EffectType.EXPLOSION_HALF,
                            new Transform(getTransform().position)
                        )
                    );

                    if (objectName.startsWith("sideWall_")) {
                        SoundManager.playSound(SoundType.BREAK_SIDEWALL);
                    } else if (objectName.startsWith("map_block_")) {
                        SoundManager.playSound(SoundType.BREAK_BRICK);
                    }
                } else if (objectName.startsWith("player_") || objectName.startsWith("enemy_")) {
                    InstanceFromScript(600, "explosion_long", 
                        new Effect(
                            EffectType.EXPLOSION_LONG,
                            new Transform(getTransform().position)
                        )
                    );

                    if (canDamageTarget) {
                        SoundManager.playSound(SoundType.DIE);
                    }
                }

                destroySelf();
                break;
            }
        }
    }

    @Override
    public void onCollisionStay(ColliderComponent<?> other) {
    }

    @Override
    public void onCollisionExit(ColliderComponent<?> other) {
    }

    private boolean isFriendlyTank(GameEntity target) {
        if (GameCfg.FRIENDLY_FIRE_ENABLED) {
            return false;
        }

        if (!(owner instanceof Tank ownerTank) || !(target instanceof Tank targetTank)) {
            return false;
        }

        return ownerTank.getType().isBot() == targetTank.getType().isBot();
    }

    private void destroySelf() {
        if (destroyed) {
            return;
        }

        destroyed = true;
        if (owner instanceof Tank tank) {
            tank.bulletDestroyed();
        }
        Destroy(Self());
    }
}
