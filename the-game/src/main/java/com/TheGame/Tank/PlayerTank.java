package com.TheGame.Tank;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.PortakalMini.Entity;
import com.PortakalMini.Components.ColliderComponent;
import com.PortakalMini.Script.PortakalScript;
import com.TheGame.GameCfg;
import com.TheGame.Objects.PowerUp;
import com.TheGame.Objects.PowerUpType;
import com.TheGame.Objects.Shield;
import com.TheGame.SoundManager.SoundManager;
import com.TheGame.SoundManager.SoundType;

public class PlayerTank extends Tank {
    private PlayerType playerType;

    private PlayerInputController inputController;

    private List<PlayerPowers> powers;
    private int lifeCount;
    private int starCount;
    private Shield shield;

    public PlayerTank(PlayerType playerType) {
        super(playerType.geyTankType());

        this.playerType = playerType;
        this.lifeCount = GameCfg.PLAYER_INITIAL_HEALTH;
        this.starCount = 0;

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
    public void onCollisionEnter(ColliderComponent<?> other) {
        super.onCollisionEnter(other);

        String objectName = other.getOwner().getName();

        // System.out.println("onCollisionEnter: " + objectName);

        for (PortakalScript ps : other.getOwner().getScripts()) {
            if (ps instanceof PowerUp) {
                PowerUp powerUp = (PowerUp) ps;
                applyPoweUp(powerUp.getType());
                Destroy(other.getOwner());
            }
        }
    }

    public void applyPoweUp(PowerUpType powerUpType) {
        switch (powerUpType) {
            case SHIELD:
                addPower(powerUpType);
                shield.activate();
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
                starCount++;
                SoundManager.playSound(SoundType.POWERUP_STAR);
                break;

            /*  Bomba - destroys all visible enemy tanks */
            case BOMB:
                mapManager.useBombPoweUp();
                break;

            /*  Tank - gives an extra life */
            case TANK:
                addLife();
                mapManager.updatePlayerLife(this);
                SoundManager.playSound(SoundType.POWERUP_EXTRAHEAL);
                break;

            default:
                break;
        }
    }

    private boolean containsPower(PowerUpType type) {
        for (PlayerPowers power : powers) {
            if (power.getType() == type) return true;
        }

        return false;
    }

    private void addPower(PowerUpType type) {
        if (containsPower(type) && type.isIncrementalUpdate())
            powerTimeLeft(type);
        else
            powers.add(new PlayerPowers(type));
    }

    private void powerTimeLeft(PowerUpType type) {
        Iterator<PlayerPowers> it = powers.iterator();

        while (it.hasNext()) {
            PlayerPowers power = it.next();

            if (power.getType() == type) {
                power.setTimeLeft(type.getPlayerEffectTime());
            }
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
