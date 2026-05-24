package GP2.cli.config;

import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BuildSettings {
    private static final Logger logger = LogManager.getLogger(BuildSettings.class);

    private Path inputFile;
    private Path outputFile;
    private Path mapFile;
    private Path dir;
    private boolean json;
    private Path jsonFile;
    private boolean suppressCS;

    public Path getInputFile() {
        return inputFile;
    }

    public void setInputFile(Path inputFile) {
        this.inputFile = inputFile;
    }

    public Path getOutputFile() {
        return outputFile;
    }

    public void setOutputFile(Path outputFile) {
        this.outputFile = outputFile;
    }

    public Path getMapFile() {
        return mapFile;
    }

    public void setMapFile(Path mapFile) {
        this.mapFile = mapFile;
    }

    public Path getDir() {
        return dir;
    }

    public void setDir(Path dir) {
        this.dir = dir;
    }

    public boolean isJson() {
        return json;
    }

    public void setJson(boolean json) {
        this.json = json;
    }

    public Path getJsonFile() {
        return jsonFile;
    }

    public void setJsonFile(Path jsonFile) {
        logger.debug("Setting JSON file path: {}", jsonFile);
        this.jsonFile = jsonFile;
    }

    public boolean isSuppressCS() {
        return suppressCS;
    }

    public void setSuppressCS(boolean suppressCS) {
        this.suppressCS = suppressCS;
    }

    @Override
    public String toString() {
        return "BuildSettings{" +
                "inputFile=" + inputFile +
                ", outputFile=" + outputFile +
                ", mapFile=" + mapFile +
                ", dir=" + dir +
                ", json=" + json +
                ", jsonFile=" + jsonFile +
                ", suppressCS=" + suppressCS +
                '}';
    }
}