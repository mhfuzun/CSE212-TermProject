package com.PortakalMini.Asset;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import com.PortakalMini.Asset.Image.SpriteLoader;

public class AssetLoader {
    public static InputStream openResource(String resourcePath) throws IOException {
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

    private static String normalizeResourcePath(String resourcePath) {
        return resourcePath.replace('\\', '/').replaceFirst("^/+", "");
    }
}
