package GP2.cli.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.cli.config.CleanSettings;

public final class CleanService {
    private static final Logger logger = LogManager.getLogger(CleanService.class);

    private CleanService() {
    }

    public static void clean(CleanSettings settings) throws IOException {       
        Path dir = settings.getDir();

        if (!Files.exists(dir)) {
            return;
        }
        
        try (Stream<Path> walk = Files.walk(dir)) {
            walk.sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                        System.out.println("Deleted: " + path);
                    } catch (IOException e) {
                        throw new RuntimeException("Failed to delete " + path + ": " + e.getMessage(), e);
                    }
                });
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw (IOException) e.getCause();
            }
            throw e;
        }
    }
}