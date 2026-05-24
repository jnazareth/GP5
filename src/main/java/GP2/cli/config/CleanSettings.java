package GP2.cli.config;

import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CleanSettings {
    private static final Logger logger = LogManager.getLogger(CleanSettings.class);

    private Path dir;

    public Path getDir() {
        return dir;
    }

    public void setDir(Path dir) {
        this.dir = dir;
    }

    @Override
    public String toString() {
        return "CleanSettings{" +
                "dir=" + dir +
                '}';
    }
}