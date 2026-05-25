package com.PortakalMini.Storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PortakalStoreManager {

    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    private PortakalStoreManager() {
        // Utility class
    }

    public static boolean exists(String path) {
        return Files.exists(Path.of(path));
    }

    public static void save(PortakalStorage storage, String path) {
        try {
            Path filePath = Path.of(path);

            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            mapper.writeValue(filePath.toFile(), storage);

        } catch (IOException e) {
            throw new RuntimeException("Storage save failed: " + path, e);
        }
    }

    public static <T extends PortakalStorage> T load(String path, Class<T> type) {
        try {
            return mapper.readValue(Path.of(path).toFile(), type);

        } catch (IOException e) {
            throw new RuntimeException("Storage load failed: " + path, e);
        }
    }

    public static void loadInto(PortakalStorage target, String path) {
        try {
            mapper.readerForUpdating(target)
                    .readValue(Path.of(path).toFile());

        } catch (IOException e) {
            throw new RuntimeException("Storage loadInto failed: " + path, e);
        }
    }
}
