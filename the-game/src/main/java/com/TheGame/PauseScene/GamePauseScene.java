package com.TheGame.PauseScene;

import com.TheGame.GameManager.GameManager;

public class GamePauseScene extends PauseScene {
    private static final String[] MENU_ITEMS = {
        "Resume",
        "Retry",
        "Main Menu"
    };

    public GamePauseScene(GameManager gameManager, PauseData pauseData) {
        super(gameManager, pauseData, MENU_ITEMS);
    }

    public void clickEvent(int index) {
        switch (index) {
            case 0:
                pauseData.setResult(new PauseResult(PauseResultType.RESUME));
                break;
            case 1:
                pauseData.setResult(new PauseResult(PauseResultType.RETRY));
                break;
            case 2:
                pauseData.setResult(new PauseResult(PauseResultType.MAIN_MENU));
                break;
            default:
                return;
        }

        gameManager.returnPause(pauseData);
    }
}
