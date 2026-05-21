package com.TheGame.Tank;

import com.PortakalMini.Asset.Image.*;

public class PlayerTank extends Tank {
    private PlayerType playerType;

    private PlayerInputController inputController;

    public PlayerTank(SpriteAtlas battleCityAtlas, PlayerType playerType) {
        super(battleCityAtlas, playerType.geyTankType());

        this.playerType = playerType;
    }

    @Override
    public void Start() {
        super.Start();

        inputController = addScript(new PlayerInputController(
            this, animationComponent, audioSourceComponent
        )).getScript();
    }

    public PlayerType getPlayerType() {
        return playerType;
    }
}
