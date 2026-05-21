package com.TheGame.Tank;

import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.AnimationComponent;
import com.PortakalMini.Components.AudioSourceComponent;


public class EnemyTankController extends PortakalScript {
    private AnimationComponent animationComponent;
    private AudioSourceComponent audioSourceComponent;

    private Tank tank;
    private Vector2 direction;

    public EnemyTankController(
        Tank tank, 
        AnimationComponent animationComponent, 
        AudioSourceComponent audioSourceComponent
    ) {
        super();
        this.tank = tank;
        this.animationComponent = animationComponent;
        this.audioSourceComponent = audioSourceComponent;
    }
    
    @Override
    public void Start() {
        // Initialization logic for the enemy tank
    }

    @Override
    public void Update(double deltaTime) {
        // AI logic for the enemy tank
    }
}
