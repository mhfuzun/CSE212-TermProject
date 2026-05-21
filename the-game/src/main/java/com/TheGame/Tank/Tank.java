package com.TheGame.Tank;

import com.PortakalMini.Types.*;
import com.TheGame.Objects.Bullet;
import com.TheGame.Objects.PowerUp;
import com.TheGame.Objects.PowerUpType;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public abstract class Tank extends PortakalScript implements Collisions {
    private static final double PIXELS_PER_UNIT = 64.0;

    protected SpriteAtlas battleCityAtlas;
    protected TankType type;
    private Sprite bulletSprite;

    protected AnimationController animationController;

    protected SpriteRendererComponent spriteRenderer;
    protected AnimationComponent animationComponent;
    protected AudioSourceComponent audioSourceComponent;
    protected ColliderComponent<Collisions> colliderComponent;
    protected RigidbodyComponent rigidbodyComponent;

    public Tank(SpriteAtlas battleCityAtlas, TankType type) {
        super();
        this.battleCityAtlas = battleCityAtlas;
        this.type = type;
        this.bulletSprite = battleCityAtlas.getSpriteWidthName("bullet");
    }

    @Override
    public void Start() {
        // Initialization logic for the main character
        setTransform(new Transform());
        getTransform().scale(3);

        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(Sprite.empty());
        spriteRenderer.setLayer(2);
        spriteRenderer.setPivot(new Vector2(0.5f, 0.5f));
        audioSourceComponent = addComponent(new AudioSourceComponent());
        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        addPhysicsComponents();
        
        animationController = new AnimationController(animationComponent);
        animationController.buildClips(battleCityAtlas, type);
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character
    }

    public TankType getType() {
        return type;
    }

    public void attack(Vector2 direction) {
        SoundManager.playSound(SoundType.ATTACK);
        InstanceFromScript(200, "bullet", new Bullet(getTransform(), bulletSprite, direction));
    }

    public RigidbodyComponent getRigidbodyComponent() {
        return rigidbodyComponent;
    }

    public ColliderComponent<Collisions> getColliderComponent() {
        return colliderComponent;
    }

    private void addPhysicsComponents() {
        Sprite tankSprite = battleCityAtlas.getSpriteWidthName(
            type.getSpriteColor() + "_tank_" + type.getSpriteRow() + "_0"
        );
        double colliderWidth = tankSprite.getWidth() / PIXELS_PER_UNIT;
        double colliderHeight = tankSprite.getHeight() / PIXELS_PER_UNIT;

        colliderComponent = addComponent(new ColliderComponent<>(false, false));
        colliderComponent.addRectangle(
            -colliderWidth / 2.0,
            -colliderHeight / 2.0,
            colliderWidth,
            colliderHeight
        );
        colliderComponent.addScript(this);

        rigidbodyComponent = addComponent(new RigidbodyComponent());
        rigidbodyComponent.setBodyType(RigidbodyBodyType.DYNAMIC);
        rigidbodyComponent.setUseGravity(false);
        rigidbodyComponent.setColliderComponent(colliderComponent);
    }

    @Override
    public void onCollisionEnter(ColliderComponent<?> other) {
        System.out.println("onCollisionEnter: " + other.getOwner().getName());

        if (other.getOwner().getName() == "powerup") {
            Destroy(other.getOwner());
            // PowerUpType powerup = new PowerUpType(other.getOwner().getComponents(ScriptComponent<PowerUp>.class));
        }
    }

    @Override
    public void onCollisionExit(ColliderComponent<?> other) {
        System.out.println("onCollisionExit: " + other.getOwner().getName());
    }

    @Override
    public void onCollisionStay(ColliderComponent<?> other) {
    }
}
