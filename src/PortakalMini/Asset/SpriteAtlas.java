package src.PortakalMini.Asset;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Map;

public class SpriteAtlas {
    private final BufferedImage image;
    private final Map<String, Rectangle> sprites;

    public SpriteAtlas(BufferedImage image, Map<String, Rectangle> sprites) {
        this.image = image;
        this.sprites = sprites;
    }

    public BufferedImage getImage(String id) {
        Rectangle r = sprites.get(id);

        if (r == null) {
            throw new IllegalArgumentException("Sprite not found: " + id);
        }

        return image.getSubimage(r.x, r.y, r.width, r.height);
    }

    public void draw(Graphics2D g, String id, int x, int y) {
        draw(g, id, x, y, 1);
    }

    public void draw(Graphics2D g, String id, int x, int y, int scale) {
        Rectangle r = sprites.get(id);

        if (r == null) {
            throw new IllegalArgumentException("Sprite not found: " + id);
        }

        g.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR
        );

        g.drawImage(
                image,
                x,
                y,
                x + r.width * scale,
                y + r.height * scale,
                r.x,
                r.y,
                r.x + r.width,
                r.y + r.height,
                null
        );
    }
}
