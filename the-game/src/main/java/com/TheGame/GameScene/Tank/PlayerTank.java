package com.TheGame.GameScene.Tank;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.PortakalMini.Entity;
import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Script.PortakalScript;
import com.PortakalMini.Types.Vector2;
import com.TheGame.GameCfg;
import com.TheGame.GameScene.Objects.PowerUp;
import com.TheGame.GameScene.Objects.PowerUpType;
import com.TheGame.GameScene.Objects.Shield;
import com.TheGame.GameScene.Types.Damage;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;

public class PlayerTank extends Tank {
    private PlayerType playerType;

    private PlayerInputController inputController;

    private List<PlayerPowers> powers;
    private int lifeCount;
    private int starCount;
    private double attackCooldown;
    private Shield shield;

    public PlayerTank(PlayerType playerType) {
        super(playerType.geyTankType());

        this.playerType = playerType;
        this.lifeCount = GameCfg.PLAYER_INITIAL_HEALTH;
        this.starCount = 0;
        this.attackCooldown = type.getAttackCooldown();

        powers = new ArrayList<>();
    }

    @Override
    public void Start() {
        super.Start();

        inputController = addScript(new PlayerInputController(
            this, animationComponent, audioSourceComponent
        )).getScript();

        // shield
        shield = new Shield();
        Entity eShield = InstanceFromScript(600, ("shield_of_"+Self().getName()), shield);
        Self().addChild(eShield);
        shield.disactivate();
    }

    @Override
    public void Update(double deltaTime) {
        super.Update(deltaTime);

        iteratePowers(deltaTime);

        if (!GameCfg.cheatsEnabled) {
            return;
        }

        if (isKeyPressed(KeyEvent.VK_F9)) {
            mapManager.hackDestryoAll();
        } else if (isKeyPressed(KeyEvent.VK_F10)) {
            mapManager.hackGiveShield();
        } else if (isKeyPressed(KeyEvent.VK_F11)) {
            mapManager.hackCreateNextPowerUp(
                getTransform().position.add(new Vector2(-spriteRenderer.getPivot().x/2, 1.2f))
            );
        } else if (isKeyPressed(KeyEvent.VK_F12)) {
            mapManager.createIronShealdForBird(PowerUpType.SHOVEL.getPlayerEffectTime());
        }
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public int getLifeCount() {
        return lifeCount;
    }

    public int loseLife() {
        lifeCount = Math.max(0, lifeCount - 1);
        return lifeCount;
    }

    public void addLife() {
        lifeCount++;
    }

    @Override
    public boolean canBreakSteelBlocks() {
        return super.canBreakSteelBlocks() || starCount >= 3;
    }

    @Override
    public double getAttackCooldown() {
        return attackCooldown;
    }

    @Override
    public int getMaxSimultaneousShots() {
        return starCount >= 2 ? 2 : 1;
    }

    @Override
    public double getBulletSpeedMultiplier() {
        return starCount >= 1 ? GameCfg.PLAYER_STAR_BULLET_SPEED_MULTIPLIER : 1.0;
    }

    public int getStarCount() {
        return starCount;
    }

    @Override
    public void getDamage(Damage damage) {
        if (isShieldActive()) {
            return;
        }

        super.getDamage(damage);
    }

    public void activateRespawnShield() {
        activateShield(GameCfg.PLAYER_RESPAWN_SHIELD_DURATION);
    }

    @Override
    public void onCollisionEnter(ColliderComponent<?> other) {
        super.onCollisionEnter(other);

        String objectName = other.getOwner().getName();

        // System.out.println("onCollisionEnter: " + objectName);

        for (PortakalScript ps : other.getOwner().getScripts()) {
            if (ps instanceof PowerUp) {
                PowerUp powerUp = (PowerUp) ps;
                applyPoweUp(powerUp.getType());
                mapManager.powerUpTaked(this, powerUp.getType(), powerUp.getTransform());

                Destroy(other.getOwner());
            }
        }
    }

    public void applyPoweUp(PowerUpType powerUpType) {
        switch (powerUpType) {
            case SHIELD:
                activateShield(powerUpType.getPlayerEffectTime());
                SoundManager.playSound(SoundType.POWERUP_GAINED);
                break;

            /*  Saat - freezes all enemy tanks for a period of time */
            case CLOCK:
                mapManager.useClockPowerUp(powerUpType.getPlayerEffectTime());
                SoundManager.playSound(SoundType.POWERUP_GAINED);
                break;

            /*  Kürek - adds steel walls around the base for a period of time and */
            case SHOVEL:
                mapManager.createIronShealdForBird(powerUpType.getPlayerEffectTime());
                SoundManager.playSound(SoundType.POWERUP_GAINED);
                break;

            /*  Yıldız 
                Star improves player's Tank (
                    having one star make shots faster,
                    having two stars allow two simultaneous shots,
                    having three stars allow the player to destroy steel
                    bonus: having four move faster
                )
            */
            case STAR:
                addStar();
                SoundManager.playSound(SoundType.POWERUP_STAR);
                break;

            /*  Bomba - destroys all visible enemy tanks */
            case BOMB:
                mapManager.useBombPoweUp(this);
                break;

            /*  Tank - gives an extra life */
            case TANK:
                addLife();
                mapManager.updatePlayerLife(this);
                SoundManager.playSound(SoundType.POWERUP_EXTRAHEAL);
                break;

            default:
                return;
        }
    }

    private void addStar() {
        starCount = Math.min(GameCfg.PLAYER_MAX_STAR_LEVEL, starCount + 1);
        applyStarLevel();
    }

    private void applyStarLevel() {
        attackCooldown = Math.max(
            GameCfg.PLAYER_MIN_ATTACK_COOLDOWN,
            type.getAttackCooldown() - starCount * GameCfg.PLAYER_STAR_ATTACK_COOLDOWN_REDUCTION
        );

        setSpriteRow(type.getSpriteRow() + starCount);
    }

    private boolean isShieldActive() {
        return shield != null && shield.isActive();
    }

    private boolean containsPower(PowerUpType type) {
        for (PlayerPowers power : powers) {
            if (power.getType() == type) return true;
        }

        return false;
    }

    private void addPower(PowerUpType type) {
        addPower(type, type.getPlayerEffectTime());
    }

    private void addPower(PowerUpType type, double duration) {
        if (containsPower(type) && type.isIncrementalUpdate())
            powerTimeLeft(type, duration);
        else
            powers.add(new PlayerPowers(type, duration));
    }

    private void powerTimeLeft(PowerUpType type, double duration) {
        Iterator<PlayerPowers> it = powers.iterator();

        while (it.hasNext()) {
            PlayerPowers power = it.next();

            if (power.getType() == type) {
                power.setTimeLeft(Math.max(power.getTimeLeft(), duration));
            }
        }
    }

    public void activateShield(double duration) {
        addPower(PowerUpType.SHIELD, duration);

        if (shield != null) {
            shield.activate();
        }
    }

    private void iteratePowers(double deltaTime) {
        Iterator<PlayerPowers> it = powers.iterator();

        while (it.hasNext()) {
            PlayerPowers power = it.next();
            power.elapsed(deltaTime);

            if (power.isExpired()) {
                if (power.getType() == PowerUpType.SHIELD) {
                    shield.disactivate();
                }

                it.remove();
            }
        }
    }
}
