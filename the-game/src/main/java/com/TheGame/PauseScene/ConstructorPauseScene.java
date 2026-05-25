package com.TheGame.PauseScene;

import com.PortakalMini.PortakalMini;
import com.PortakalMini.Window.WindowOptionPane;
import com.TheGame.GameManager.GameManager;

public class ConstructorPauseScene extends PauseScene {
    private static final String[] MENU_ITEMS = {
        "Resume",
        "Save",
        "Play",
        "Main Menu"
    };

    public ConstructorPauseScene(GameManager gameManager, PauseData pauseData) {
        super(gameManager, pauseData, MENU_ITEMS);
    }

    public void clickEvent(int index) {
        switch (index) {
            case 0:
                pauseData.setResult(new PauseResult(PauseResultType.RESUME));
                break;
            case 1:
                try {
                    pauseData.setResult(new PauseResult(PauseResultType.CONSTRUCTER_SAVE));
                    PortakalMini.optionPane.showConfirmDialog(
                        this,
                        "Map saved!",
                        "Save",
                        WindowOptionPane.OK_OPTION,
                        WindowOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception e) {
                    PortakalMini.optionPane.showConfirmDialog(
                        this,
                        "Map saved!\n\n" + e.getMessage(),
                        "Save Error!",
                        WindowOptionPane.OK_OPTION,
                        WindowOptionPane.ERROR_MESSAGE
                    );

                    e.printStackTrace();
                }
                break;
            case 2:
                pauseData.setResult(new PauseResult(PauseResultType.CONSTRUCTER_PLAY));
                break;
            case 3:
                pauseData.setResult(new PauseResult(PauseResultType.MAIN_MENU));
                break;
            default:
                return;
        }

        gameManager.returnPause(pauseData);
    }
}
