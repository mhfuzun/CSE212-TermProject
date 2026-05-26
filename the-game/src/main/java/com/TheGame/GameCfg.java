package com.TheGame;

public class GameCfg {
    public static final int PLAYER_INITIAL_HEALTH = 3;
    public static final double TANK_BORN_DURATION = 2;
    public static final double PLAYER_RESPAWN_SHIELD_DURATION = 5.0;
    public static final double MAP_PIXELS_PER_UNIT = 64.0;
    public static final double MAP_TILE_PIXELS = 24.0;
    public static final double SIDE_PANEL_WIDTH = 148.0;
    public static final double SIDE_PANEL_GAP = 8.0;
    public static final double SIDE_PANEL_RIGHT_MARGIN = 28.0;
    public static final int MAX_ACTIVE_ENEMY_COUNT = 4;
    public static final double ENEMY_SPAWN_INTERVAL = 4.0;
    public static final double POWER_UP_SPAWN_INTERVAL = 8.0;
    public static final double ENEMY_TARGET_REFRESH_INTERVAL = 1.25;
    public static final double ENEMY_MIN_SHOOT_INTERVAL = 1.0;
    public static final double ENEMY_MAX_SHOOT_INTERVAL = 2.35;
    public static final double ENEMY_OBSTACLE_REACTION_INTERVAL = 0.5;
    public static final double ENEMY_AVOID_OBSTACLE_TIME = 0.75;
    public static final double ENEMY_MOVE_LIMIT_INTERVAL = 0.05;
    public static final double ENEMY_STUCK_CHECK_TIME = 0.35;
    public static final double ENEMY_RANDOM_TURN_CHANCE = 0.08;
    public static final double ENEMY_BIRD_TARGET_CHANCE = 0.45;
    public static final double ENEMY_ALIGNED_SHOT_DISTANCE = 0.18;
    public static final boolean FRIENDLY_FIRE_ENABLED = false;
    public static final int PLAYER_MAX_STAR_LEVEL = 7;
    public static final int TANK_SPRITE_MAX_ROW = 7;
    public static final double PLAYER_MIN_ATTACK_COOLDOWN = 0.15;
    public static final double PLAYER_STAR_ATTACK_COOLDOWN_REDUCTION = 0.05;
    public static final double PLAYER_STAR_BULLET_SPEED_MULTIPLIER = 1.5;
    public static boolean cheatsEnabled = false;

    public static final String ABOUT_MSG = "Muhammet Furkan UZUN\n20220701005\nmuhammetfurkan.uzun@std.yeditepe.edu.tr\n\n"
                + "Credit:\n* The texture ripped by Zephiel87"
                + "\n* https://www.svgrepo.com";

    public static final String HELP_MSG = "Help:\n\n"
            + "Player 1: move with W/A/S/D, fire with Space.\n"
            + "Player 2: move with the arrow keys, fire with Enter.\n"
            + "Objective: protect the eagle base and destroy every enemy tank.\n"
            + "Power-ups can grant shield, freeze time, protect the base, upgrade your tank, bomb enemies, or add an extra life.\n"
            + "Options can enable cheats. When cheats are enabled: F9 destroys all enemies, F10 gives shield, F11 spawns the next power-up, and F12 protects the base.\n"
            + "Use the burger button or Escape to pause the game.\n"
            + "In Construction mode, move the cursor with W/A/S/D or arrow keys and press Space to change the selected tile.";

    public static double getMapPixelWidth(int mapWidthTiles) {
        return mapWidthTiles * MAP_TILE_PIXELS;
    }

    public static double getMapScreenLeft(int windowWidth, int mapWidthTiles) {
        double mapPixelWidth = getMapPixelWidth(mapWidthTiles);
        double freeWidth = windowWidth - SIDE_PANEL_RIGHT_MARGIN - SIDE_PANEL_WIDTH - SIDE_PANEL_GAP - mapPixelWidth;

        return Math.max(0, freeWidth);
    }

    public static double getMapScreenCenterX(int windowWidth, int mapWidthTiles) {
        return getMapScreenLeft(windowWidth, mapWidthTiles) + getMapPixelWidth(mapWidthTiles) / 2.0;
    }
}
