package GP2.cli.command;

import picocli.CommandLine.Option;

import java.nio.file.Path;

public class BuildOptions {

    @Option(
        names = {"--dir"},
        description = "Directory for intermediate files. Defaults to 'out'."
    )
    private Path dir;

    @Option(
        names = {"--json"},
        description = "Build JSON intermediate files and generate a map file."
    )
    private boolean json;

    @Option(
        names = {"--suppress-checksum"},
        description = "Suppress checksum generation.",
        defaultValue = "true"
    )
    private boolean suppressCS;

    @Option(
        names = {"--out"},
        description = "Output XLS file name."
    )
    private Path outputFile;

    @Option(
        names = {"--map"},
        description = "Optional map file name. Only used when JSON generation is enabled."
    )
    private Path mapFile;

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

    public boolean isSuppressCS() {
        return suppressCS;
    }

    public void setSuppressCS(boolean suppressCS) {
        this.suppressCS = suppressCS;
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
}