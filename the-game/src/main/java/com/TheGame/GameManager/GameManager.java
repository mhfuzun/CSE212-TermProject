package com.TheGame.GameManager;

import java.awt.Color;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import com.PortakalMini.Entity;
import com.PortakalMini.PortakalMini;
import com.PortakalMini.Components.CameraComponent;
import com.PortakalMini.Scene.Scene;
import com.PortakalMini.Scene.SolidColorBackground;
import com.PortakalMini.Types.Transform;
import com.PortakalMini.Types.Vector2;
import com.PortakalMini.Window.WindowOptionPane;

import com.TheGame.GameCfg;
import com.TheGame.Main;
import com.TheGame.Canvas.CanvasManager;
import com.TheGame.Constructor.ConstructorManager;
import com.TheGame.GameScene.Map.AbstractMapConfiguration;
import com.TheGame.GameScene.Map.ConstructorMapConfiguration;
import com.TheGame.GameScene.Map.EnumMapConfiguration;
import com.TheGame.GameScene.Map.MapData;
import com.TheGame.GameScene.Map.MapManager;
import com.TheGame.GameScene.Tank.PlayerType;
import com.TheGame.GameScene.Types.PlayerScoreTable;
import com.TheGame.HighScoresScene.HighScoresManager;
import com.TheGame.MenuScene.MenuManager;
import com.TheGame.OptionsScene.OptionsManager;
import com.TheGame.PauseScene.ConstructorPauseScene;
import com.TheGame.PauseScene.GamePauseScene;
import com.TheGame.PauseScene.PauseData;
import com.TheGame.PauseScene.PauseScene;
import com.TheGame.ResultScene.ResultManager;
import com.TheGame.Storage.ScoreData;
import com.TheGame.Storage.MapLayoutData;

public class GameManager {
    private static final MapData FIRST_STAGE = MapData.STAGE_ONE;

    private PortakalMini portakal;

    private Scene mainScene;
    private Scene gameScene;
    private Scene constructerScene;
    private Scene highScoresScene;
    private Scene optionsScene;
    private Scene resultScene;
    private Scene pauseScene;
    private final Map<GameScene, GameSceneService> sceneServices;

    private AbstractMapConfiguration currentStage = new EnumMapConfiguration(FIRST_STAGE);
    private int currentPlayerCount = 1;
    private Map<PlayerType, PlayerScoreTable> runScoreTables;

    private int windowWidth = 1000;
    private int windowHeight = 800;

    private final Color gameBackGroundColor = new Color(38.8f/256, 38.8f/256, 38.8f/256);

    public GameManager(PortakalMini portakal) {
        this.portakal = portakal;
        this.sceneServices = new HashMap<>();
        this.runScoreTables = new HashMap<>();

        mainScene = new Scene(GameScene.MAIN.getSceneName());
        gameScene = new Scene(GameScene.GAME.getSceneName());
        constructerScene = new Scene(GameScene.CONSTRUCTER.getSceneName());
        highScoresScene = new Scene(GameScene.HIGH_SCORES.getSceneName());
        optionsScene = new Scene(GameScene.OPTIONS.getSceneName());
        resultScene = new Scene(GameScene.RESULT.getSceneName());
        pauseScene = new Scene(GameScene.PAUSE.getSceneName());

        portakal.addScene(mainScene);
        portakal.addScene(gameScene);
        portakal.addScene(constructerScene);
        portakal.addScene(highScoresScene);
        portakal.addScene(optionsScene);
        portakal.addScene(resultScene);
        portakal.addScene(pauseScene);

        buildMainScene();

        loadScene(GameScene.MAIN);
    }

    public void setWindowDimensions(Vector2 dimensions) {
        windowWidth = (int) dimensions.x;
        windowHeight = (int) dimensions.y;
    }

    public Vector2 getWindowDimensions() {
        return new Vector2(windowWidth, windowHeight);
    }

    public void setWindowSize(int width, int height) {
        windowWidth = width;
        windowHeight = height;
        portakal.setWindowSize(width, height);
    }

    public Scene buildScene_common(Scene scene, Color backgroundColor) {
        return buildScene_common(scene, backgroundColor, new Transform());
    }

    public Scene buildScene_common(Scene scene, Color backgroundColor, Transform cameraTransform) {
        String sceneName = new String(scene.getName());
        
        scene = new Scene(sceneName);
        portakal.setScene(sceneName, scene);

        // add camera
        Entity mainCamera = scene.newEntity(0, "main_camera");
        mainCamera.setTransform(cameraTransform);
        CameraComponent cameraComponent = new CameraComponent();
        cameraComponent.setVirtualSize(windowWidth, windowHeight);
        mainCamera.addComponent(cameraComponent);

        // background
        scene.setBackground(new SolidColorBackground(backgroundColor));

        addTopBarIfNeeded(scene, sceneName);

        return scene;
    }

    private void addTopBarIfNeeded(Scene scene, String sceneName) {
        if (
            isScene(sceneName, GameScene.MAIN)
            || isScene(sceneName, GameScene.PAUSE)
            || isScene(sceneName, GameScene.HIGH_SCORES)
            || isScene(sceneName, GameScene.OPTIONS)
        ) {
            return;
        }

        Entity topBarEntity = scene.newEntity(9000, "top_bar");
        topBarEntity.addScript(new GameTopBar(this, sceneName));
    }

    public Scene buildScene_common(Scene scene) {
        return buildScene_common(scene, gameBackGroundColor);
    }

    public void buildMainScene() {
        mainScene = buildScene_common(mainScene, Color.BLACK);

        Entity eMenu = mainScene.newEntity(1, "canvas");
        MenuManager menuManager = new MenuManager(this);
        eMenu.addScript(menuManager);
        registerSceneService(GameScene.MAIN, menuManager);
    }

    public void buildGameScene(AbstractMapConfiguration map, int playerCount) {
        double mapCenterX = GameCfg.getMapScreenCenterX(windowWidth, map.geyMapLayoutWidth());
        double cameraX = (windowWidth / 2.0 - mapCenterX) / GameCfg.MAP_PIXELS_PER_UNIT;
        gameScene = buildScene_common(gameScene, gameBackGroundColor, new Transform(cameraX, 0));

        Entity mapManagerEntity = gameScene.newEntity(0, "map_manager");
        MapManager mapManager = new MapManager(map, playerCount, this);
        mapManagerEntity.addScript(mapManager);
        registerSceneService(GameScene.GAME, mapManager);

        Entity eCanvas = gameScene.newEntity(3, "canvas");
        CanvasManager canvasManger = new CanvasManager(map.geyMapLayoutWidth(), windowWidth);
        eCanvas.addComponent(canvasManger.getCanvasComponent());
        canvasManger.startLayout();
        mapManager.setCanvasManager(canvasManger);
    }

    public void buildConstructerScene(String name, boolean loadFromStorage) {
        constructerScene = buildScene_common(constructerScene, gameBackGroundColor);

        Entity constructerManagerEntity = constructerScene.newEntity(1, "constructer_manager");
        ConstructorManager constructorManager = new ConstructorManager(
            name,
            FIRST_STAGE.geyMapLayoutWidth(),
            FIRST_STAGE.geyMapLayoutHeight(),
            loadFromStorage
        );
        constructerManagerEntity.addScript(constructorManager);
        registerSceneService(GameScene.CONSTRUCTER, constructorManager);
    }

    public void buildResultScene(GameResult result) {
        resultScene = buildScene_common(resultScene, Color.BLACK);

        Entity resultManagerEntity = resultScene.newEntity(1, "result_manager");
        ResultManager resultManager = new ResultManager(this, result);
        resultManagerEntity.addScript(resultManager);
        registerSceneService(GameScene.RESULT, resultManager);
    }

    public void buildHighScoresScene() {
        highScoresScene = buildScene_common(highScoresScene, Color.BLACK);

        Entity highScoresManagerEntity = highScoresScene.newEntity(1, "high_scores_manager");
        HighScoresManager highScoresManager = new HighScoresManager(this);
        highScoresManagerEntity.addScript(highScoresManager);
        registerSceneService(GameScene.HIGH_SCORES, highScoresManager);
    }

    public void buildOptionsScene() {
        optionsScene = buildScene_common(optionsScene, Color.BLACK);

        Entity optionsManagerEntity = optionsScene.newEntity(1, "options_manager");
        OptionsManager optionsManager = new OptionsManager(this);
        optionsManagerEntity.addScript(optionsManager);
        registerSceneService(GameScene.OPTIONS, optionsManager);
    }

    public void buildPauseScene(PauseData pauseData) {
        pauseScene = buildScene_common(pauseScene, Color.BLACK);

        Entity pauseManagerEntity = pauseScene.newEntity(1, "pause_manager");
        PauseScene pauseService;
        if (isScene(pauseData.getSceneName(), GameScene.CONSTRUCTER)) {
            pauseService = new ConstructorPauseScene(this, pauseData);
        } else {
            pauseService = new GamePauseScene(this, pauseData);
        }
        pauseManagerEntity.addScript(pauseService);
        registerSceneService(GameScene.PAUSE, pauseService);
    }

    public void loadScene(String name) {
        portakal.setCurrentScene(name);
    }

    public void loadScene(GameScene scene) {
        loadScene(scene.getSceneName());
    }

    public void startGame(int playerCount) {
        resetRunScores(playerCount);
        startGameScene(new EnumMapConfiguration(FIRST_STAGE), playerCount);
    }

    public void startGame(AbstractMapConfiguration stage, int playerCount) {
        resetRunScores(playerCount);
        startGameScene(stage, playerCount);
    }

    private void startGameScene(AbstractMapConfiguration stage, int playerCount) {
        currentStage = stage;
        currentPlayerCount = playerCount;
        buildGameScene(stage, playerCount);
        loadScene(GameScene.GAME);
    }

    public void startConstructer(String name, boolean loadFromStorage) {
        buildConstructerScene(name, loadFromStorage);
        loadScene(GameScene.CONSTRUCTER);
    }

    public void finishGame(GameResult result) {
        GameResult cumulativeResult = createCumulativeResult(result);
        saveHighScoreIfNeeded(cumulativeResult);
        buildResultScene(cumulativeResult);
        loadScene(GameScene.RESULT);
    }

    public void startNextLevel(GameResult result) {
        if (result.getStage() instanceof EnumMapConfiguration mapData) {
            startGameScene(getNextStage(mapData.getMapData()), result.getPlayerCount());
        } else {
            throw new IllegalArgumentException("GameResult.stage is NOT an EnumMapConfiguration.");
        }
    }

    public void openMainMenu() {
        buildMainScene();
        loadScene(GameScene.MAIN);
    }

    public void openHighScores() {
        buildHighScoresScene();
        loadScene(GameScene.HIGH_SCORES);
    }

    public void openOptions() {
        buildOptionsScene();
        loadScene(GameScene.OPTIONS);
    }

    public void openPause() {
        Scene currentScene = portakal.getCurrentScene();
        if (currentScene == null) {
            return;
        }

        openPause(currentScene.getName());
    }

    public void openPause(String sceneName) {
        if (sceneName == null || isScene(sceneName, GameScene.MAIN) || isScene(sceneName, GameScene.PAUSE)) {
            return;
        }

        GameScene pausedScene = GameScene.fromSceneName(sceneName);
        pauseSceneService(pausedScene);

        PauseData pauseData = new PauseData(sceneName);
        buildPauseScene(pauseData);
        loadScene(GameScene.PAUSE);
    }

    public boolean hasNextStage(AbstractMapConfiguration stage) {
        if (stage instanceof EnumMapConfiguration eMap) {
            return eMap.getMapData().ordinal() + 1 < MapData.values().length;
        }
        
        return false;
    }

    private AbstractMapConfiguration getNextStage(MapData stage) {
        MapData[] stages = MapData.values();
        int nextIndex = stage.ordinal() + 1;

        if (nextIndex >= stages.length) {
            return new EnumMapConfiguration(stage);
        }

        return new EnumMapConfiguration(stages[nextIndex]);
    }

    public void returnPause(PauseData pauseData) {
        if (pauseData == null || pauseData.getResult() == null) {
            return;
        }

        ConstructorManager constructorManager = null;

        if (sceneServices.get(GameScene.CONSTRUCTER) instanceof ConstructorManager cManager) {
            constructorManager = cManager;
        }

        switch (pauseData.getResult().getResultType()) {
            case RESUME:
                resumeSceneService(GameScene.fromSceneName(pauseData.getSceneName()));
                loadScene(pauseData.getSceneName());
                break;
            case MAIN_MENU:
                openMainMenu();
                break;
            case RETRY:
                retryScene(pauseData);
                break;
            case CONSTRUCTER_SAVE:
                if (constructorManager != null) {
                    constructorManager.saveMap();
                }
                break;
            case CONSTRUCTER_PLAY:
                if (constructorManager != null) {
                    MapLayoutData mapLayoutData = constructorManager.playMap();
                    startGame(new ConstructorMapConfiguration(mapLayoutData), currentPlayerCount);
                }
                break;
            default:
                break;
        }
    }

    private void retryScene(PauseData pauseData) {
        String sceneName = pauseData.getSceneName();

        if (isScene(sceneName, GameScene.CONSTRUCTER)) {
            return;
        }

        resetRunScores(currentPlayerCount);
        startGameScene(currentStage, currentPlayerCount);
    }

    private void resetRunScores(int playerCount) {
        runScoreTables.clear();

        int activePlayerCount = 0;
        for (PlayerType playerType : PlayerType.values()) {
            if (activePlayerCount >= playerCount) {
                break;
            }

            runScoreTables.put(playerType, new PlayerScoreTable(playerType));
            activePlayerCount++;
        }
    }

    private GameResult createCumulativeResult(GameResult result) {
        mergeRunScores(result);
        return new GameResult(
            result.getStage(),
            result.getPlayerCount(),
            result.isStageClear(),
            runScoreTables
        );
    }

    private void mergeRunScores(GameResult result) {
        if (result == null) {
            return;
        }

        for (PlayerScoreTable stageScoreTable : result.getPlayerScoreTables().values()) {
            PlayerScoreTable runScoreTable = runScoreTables.get(stageScoreTable.getPlayer());
            if (runScoreTable == null) {
                runScoreTable = new PlayerScoreTable(stageScoreTable.getPlayer());
                runScoreTables.put(stageScoreTable.getPlayer(), runScoreTable);
            }

            runScoreTable.addScoresFrom(stageScoreTable);
        }
    }

    private void saveHighScoreIfNeeded(GameResult result) {
        if (result == null || result.isStageClear() || Main.gameStorage == null) {
            return;
        }

        int score = result.getTotalScore();
        Main.gameStorage.load();
        if (!Main.gameStorage.isHighScore(score)) {
            return;
        }

        String name = PortakalMini.optionPane.showInputDialog(
            null,
            "High score! Enter your name:",
            "High Score",
            WindowOptionPane.QUESTION_MESSAGE
        );
        if (name == null || name.isBlank()) {
            name = "Player";
        }

        LocalDateTime now = LocalDateTime.now();
        Main.gameStorage.addScore(new ScoreData(
            name.trim(),
            now.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
            now.format(DateTimeFormatter.ISO_LOCAL_DATE),
            score
        ));
        Main.gameStorage.save();
    }

    private void registerSceneService(GameScene scene, GameSceneService service) {
        if (scene != null && service != null) {
            sceneServices.put(scene, service);
        }
    }

    private void pauseSceneService(GameScene scene) {
        GameSceneService service = sceneServices.get(scene);
        if (service != null) {
            service.pause();
        }
    }

    private void resumeSceneService(GameScene scene) {
        GameSceneService service = sceneServices.get(scene);
        if (service != null) {
            service.resume();
        }
    }

    private boolean isScene(String sceneName, GameScene scene) {
        return scene != null && scene.getSceneName().equals(sceneName);
    }
}
