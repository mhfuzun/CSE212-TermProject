package com.TheGame.MainChar;

import com.PortakalMini.Entity;
import com.PortakalMini.Types.*;
import com.PortakalMini.Script.*;
import com.PortakalMini.Components.*;
import com.PortakalMini.Asset.Image.*;

public class MainChar extends PortakalScript {
    private SpriteAtlas battleCityAtlas;

    private CharInputController inputController;
    private AnimationController animationController;

    private SpriteRendererComponent spriteRenderer;
    private AnimationComponent animationComponent;

    public MainChar(SpriteAtlas battleCityAtlas) {
        super();
        this.battleCityAtlas = battleCityAtlas;
    }

    @Override
    public void Start() {
        // Initialization logic for the main character
        setTransform(new Transform());
        getTransform().scale(3);

        spriteRenderer = addComponent(new SpriteRendererComponent());
        spriteRenderer.setSprite(Sprite.empty());
        animationComponent = addComponent(new AnimationComponent(spriteRenderer));
        inputController = addScript(new CharInputController(
            battleCityAtlas.getSpriteWidthName("bullet")
        )).getScript();
        
        animationController = new AnimationController(animationComponent);
        animationController.buildClips(battleCityAtlas);
        inputController.setAnimationComponent(animationComponent);
    }

    @Override
    public void Update(double deltaTime) {
        // Movement or input logic for the main character
    }
}
