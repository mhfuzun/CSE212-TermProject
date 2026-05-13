package src.PortakalMini.Asset;

import com.google.gson.Gson;

import javax.imageio.ImageIO;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AssetManager {
    private Map<String, SpriteAtlas> atlases = new LinkedHashMap<>();
    // private Map<String, Sound> sounds = new LinkedHashMap<>();

    public static SpriteAtlas loadAtlas(Path jsonPath) throws IOException {
        Gson gson = new Gson();

        try (Reader reader = Files.newBufferedReader(jsonPath, StandardCharsets.UTF_8)) {
            AtlasConfig config = gson.fromJson(reader, AtlasConfig.class);

            Path baseDir = jsonPath.getParent();
            if (baseDir == null) {
                baseDir = Path.of(".");
            }

            Path imagePath = baseDir.resolve(config.image).normalize();

            BufferedImage image = ImageIO.read(imagePath.toFile());

            if (image == null) {
                throw new IOException("Image could not be loaded: " + imagePath);
            }

            if (config.transparentColor != null && !config.transparentColor.isBlank()) {
                image = applyColorKey(image, parseColor(config.transparentColor));
            }

            Map<String, Rectangle> spriteMap = new LinkedHashMap<>();

            if (config.sprites != null) {
                for (Map.Entry<String, SpriteDef> entry : config.sprites.entrySet()) {
                    SpriteDef s = entry.getValue();
                    spriteMap.put(entry.getKey(), new Rectangle(s.x, s.y, s.w, s.h));
                }
            }

            if (config.grids != null) {
                for (GridDef grid : config.grids) {
                    for (int row = 0; row < grid.rows; row++) {
                        for (int col = 0; col < grid.cols; col++) {
                            int sx = grid.x + col * (grid.w + grid.gapX);
                            int sy = grid.y + row * (grid.h + grid.gapY);

                            String id = grid.prefix + "_" + row + "_" + col;

                            spriteMap.put(id, new Rectangle(sx, sy, grid.w, grid.h));
                        }
                    }
                }
            }

            validateSprites(image, spriteMap);

            return new SpriteAtlas(image, spriteMap);
        }
    }

    private static void validateSprites(BufferedImage image, Map<String, Rectangle> sprites) {
        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();

        for (Map.Entry<String, Rectangle> entry : sprites.entrySet()) {
            Rectangle r = entry.getValue();

            if (r.x < 0 || r.y < 0 || r.x + r.width > imageWidth || r.y + r.height > imageHeight) {
                throw new IllegalArgumentException(
                        "Sprite outside image bounds: " + entry.getKey() + " -> " + r
                );
            }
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

    private static class AtlasConfig {
        String image;
        String transparentColor;
        Map<String, SpriteDef> sprites;
        List<GridDef> grids;
    }

    private static class SpriteDef {
        int x;
        int y;
        int w;
        int h;
    }

    private static class GridDef {
        String prefix;
        int x;
        int y;
        int w;
        int h;
        int cols;
        int rows;
        int gapX;
        int gapY;
    }

    public SpriteAtlas getAtlas(String id) {
        return atlases.get(id);
    }

    
}
