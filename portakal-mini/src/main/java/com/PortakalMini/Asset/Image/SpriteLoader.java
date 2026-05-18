package com.PortakalMini.Asset.Image;

import javax.imageio.ImageIO;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map; 
import com.google.gson.Gson;


public class SpriteLoader {
    private static class AtlasConfig {
        String image;
        String transparentColor;
        Map<String, SpriteDef> sprites;
        Map<String, GridDef> grids;
    }

    private static class SpriteDef {
        int x;
        int y;
        int w;
        int h;
    }

    private static class GridDef {
        int x;
        int y;
        int w;
        int h;
        int cols;
        int rows;
        int gapX;
        int gapY;
    }

    public static SpriteAtlas loadImage(int atlas_id, Path imagePath) throws IOException {
        return createSingleSpriteAtlas(atlas_id, readImage(imagePath));
    }

    public static SpriteAtlas loadImage(int atlas_id, String resourcePath) throws IOException {
        return createSingleSpriteAtlas(atlas_id, readResourceImage(resourcePath));
    }

    public static SpriteAtlas loadAtlas(int atlas_id, Path jsonPath) throws IOException {
        Gson gson = new Gson();

        try (Reader reader = Files.newBufferedReader(jsonPath, StandardCharsets.UTF_8)) {
            AtlasConfig config = gson.fromJson(reader, AtlasConfig.class);
            validateAtlasConfig(config);

            Path baseDir = jsonPath.getParent();
            if (baseDir == null) {
                baseDir = Path.of(".");
            }

            Path imagePath = baseDir.resolve(config.image).normalize();
            BufferedImage image = readImage(imagePath);

            return buildAtlas(atlas_id, image, config, imagePath.toString());
        }
    }

    public static SpriteAtlas loadAtlas(int atlas_id, String jsonResourcePath) throws IOException {
        Gson gson = new Gson();
        String normalizedJsonResourcePath = normalizeResourcePath(jsonResourcePath);

        try (
            InputStream stream = openResource(normalizedJsonResourcePath);
            Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)
        ) {
            AtlasConfig config = gson.fromJson(reader, AtlasConfig.class);
            validateAtlasConfig(config);
            String imageResourcePath = resolveResourcePath(
                    resourceBase(normalizedJsonResourcePath),
                    config.image);
            BufferedImage image = readResourceImage(imageResourcePath);

            return buildAtlas(atlas_id, image, config, imageResourcePath);
        }
    }

    private static SpriteAtlas buildAtlas(
        int atlas_id,
        BufferedImage image,
        AtlasConfig config,
        String imageSource
    ) throws IOException {
        validateAtlasConfig(config);

        if (image == null) {
            throw new IOException("Image could not be loaded: " + imageSource);
        }

        if (config.transparentColor != null && !config.transparentColor.isBlank()) {
            image = applyColorKey(image, parseColor(config.transparentColor));
        }

        SpriteAtlas sAtlas = new SpriteAtlas(atlas_id, image);

        if (config.sprites != null) {
            for (Map.Entry<String, SpriteDef> entry : config.sprites.entrySet()) {
                SpriteDef s = entry.getValue();
                Rectangle r = new Rectangle(s.x, s.y, s.w, s.h);
                validateSprite(image, r);
                sAtlas.addSprite(r, entry.getKey());
            }
        }

        if (config.grids != null) {
            for (Map.Entry<String, GridDef> entry : config.grids.entrySet()) {
                GridDef grid = entry.getValue();

                for (int row = 0; row < grid.rows; row++) {
                    for (int col = 0; col < grid.cols; col++) {
                        int sx = grid.x + col * (grid.w + grid.gapX);
                        int sy = grid.y + row * (grid.h + grid.gapY);

                        String id = entry.getKey() + "_" + row + "_" + col;

                        Rectangle r = new Rectangle(sx, sy, grid.w, grid.h);
                        validateSprite(image, r);
                        sAtlas.addSprite(r, id);
                    }
                }
            }
        }

        return sAtlas;
    }

    private static void validateAtlasConfig(AtlasConfig config) throws IOException {
        if (config == null) {
            throw new IOException("Atlas config is empty");
        }

        if (config.image == null || config.image.isBlank()) {
            throw new IOException("Atlas config is missing image");
        }
    }

    private static SpriteAtlas createSingleSpriteAtlas(int atlas_id, BufferedImage image) {
        SpriteAtlas sAtlas = new SpriteAtlas(atlas_id, image);

        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        sAtlas.addSprite(new Rectangle(0, 0, imageWidth, imageHeight), "default");
        
        return sAtlas;
    }

    private static BufferedImage readImage(Path imagePath) throws IOException {
        BufferedImage image = ImageIO.read(imagePath.toFile());

        if (image == null) {
            throw new IOException("Image could not be loaded: " + imagePath);
        }

        return image;
    }

    private static BufferedImage readResourceImage(String resourcePath) throws IOException {
        try (InputStream stream = openResource(resourcePath)) {
            BufferedImage image = ImageIO.read(stream);

            if (image == null) {
                throw new IOException("Image could not be loaded: " + resourcePath);
            }

            return image;
        }
    }

    private static InputStream openResource(String resourcePath) throws IOException {
        String normalizedResourcePath = normalizeResourcePath(resourcePath);

        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        InputStream stream = null;

        if (contextClassLoader != null) {
            stream = contextClassLoader.getResourceAsStream(normalizedResourcePath);
        }

        if (stream == null) {
            stream = SpriteLoader.class.getClassLoader().getResourceAsStream(normalizedResourcePath);
        }

        if (stream != null) {
            return stream;
        }

        Path sourceResourcePath = Path.of("src/main/resources").resolve(normalizedResourcePath);
        if (Files.exists(sourceResourcePath)) {
            return Files.newInputStream(sourceResourcePath);
        }

        throw new IOException("Resource not found: " + normalizedResourcePath);
    }

    private static String resolveResourcePath(String basePath, String resourcePath) {
        String normalizedResourcePath = normalizeResourcePath(resourcePath);

        if (resourcePath.startsWith("/") || basePath.isBlank()) {
            return normalizedResourcePath;
        }

        return Path.of(basePath)
                .resolve(normalizedResourcePath)
                .normalize()
                .toString()
                .replace('\\', '/');
    }

    private static String resourceBase(String resourcePath) {
        int lastSlash = resourcePath.lastIndexOf('/');

        if (lastSlash == -1) {
            return "";
        }

        return resourcePath.substring(0, lastSlash + 1);
    }

    private static String normalizeResourcePath(String resourcePath) {
        return resourcePath.replace('\\', '/').replaceFirst("^/+", "");
    }

    private static void validateSprite(BufferedImage image, Rectangle r) {
        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        if (r.x < 0 || r.y < 0 || r.x + r.width > imageWidth || r.y + r.height > imageHeight) {
            throw new IllegalArgumentException(
                "Sprite outside image bounds: " + r
            );
        }
    }

    private static int parseColor(String hex) {
        String value = hex.replace("#", "");
        return Integer.parseInt(value, 16) & 0xFFFFFF;
    }

    private static BufferedImage applyColorKey(BufferedImage source, int transparentRgb) {
        BufferedImage output = new BufferedImage(
                source.getWidth(),
                source.getHeight(),
                BufferedImage.TYPE_INT_ARGB
        );

        for (int y = 0; y < source.getHeight(); y++) {
            for (int x = 0; x < source.getWidth(); x++) {
                int argb = source.getRGB(x, y);
                int rgb = argb & 0xFFFFFF;

                if (rgb == transparentRgb) {
                    output.setRGB(x, y, 0x00000000);
                } else {
                    output.setRGB(x, y, 0xFF000000 | rgb);
                }
            }
        }

        return output;
    }
}
