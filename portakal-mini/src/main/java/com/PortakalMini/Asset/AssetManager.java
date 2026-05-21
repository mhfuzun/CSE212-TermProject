package com.PortakalMini.Asset;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.PortakalMini.Asset.Image.Sprite;
import com.PortakalMini.Asset.Image.SpriteAtlas;
import com.PortakalMini.Asset.Image.SpriteLoader;

public class AssetManager {
    private final Map<Integer, SpriteAtlas> atlases = new HashMap<>();
    // private final Map<Integer, SoundClip> sounds = new HashMap<>();
    // private final Map<Integer, AnimationClip> animations = new HashMap<>();
    
    public SpriteAtlas loadImage(Path imagePath) throws IOException {
        return registerAtlas(SpriteLoader.loadImage(atlases.size(), imagePath));
    }

    public SpriteAtlas loadImage(String resourcePath) throws IOException {
        return registerAtlas(SpriteLoader.loadImage(atlases.size(), resourcePath));
    }

    public SpriteAtlas loadAtlas(Path jsonPath) throws IOException {
        return registerAtlas(SpriteLoader.loadAtlas(atlases.size(), jsonPath));
    }

    public SpriteAtlas loadAtlas(String resourcePath) throws IOException {
        return registerAtlas(SpriteLoader.loadAtlas(atlases.size(), resourcePath));
    }

    private SpriteAtlas registerAtlas(SpriteAtlas atlas) {
        atlases.put(atlas.getId(), atlas);
        return atlas;
    }

    public Sprite getSprite(int atlasID, int spriteID) {
        return atlases.get(atlasID).getSprite(spriteID);
    }

    public void printAllAssets() {

        System.out.println("Assets:");
        System.out.println("Atlas:");
        for (Map.Entry<Integer, SpriteAtlas> atlas : atlases.entrySet()) {
            System.out.printf("\tAtlas[%d]\n", atlas.getKey());
            atlas.getValue().printAllSprites();
        }
    }
}
