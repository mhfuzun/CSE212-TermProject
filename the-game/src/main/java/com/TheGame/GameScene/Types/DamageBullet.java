package com.TheGame.GameScene.Types;

import com.TheGame.GameScene.Objects.BulletType;

public class DamageBullet extends Damage {
    private final BulletType bulletType;

    public DamageBullet(BulletType bulletType, GameEntity owner) {
        super(DamageType.BULLET, owner, bulletType.getDamage());
        this.bulletType = bulletType;
    }

    public BulletType getBulletType() {
        return bulletType;
    }
}
