package GP2.cli.resolver;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.cli.command.BuildOptions;
import GP2.cli.config.BuildSettings;
import GP2.cli.config.CleanSettings;

public final class SettingsResolver {
    private static final Logger logger = LogManager.getLogger(SettingsResolver.class);

    private SettingsResolver() {
    }

    public static BuildSettings resolveBuildSettings(Path inputFile, BuildOptions options) {
        BuildSettings settings = new BuildSettings();

        Path resolvedDir = options.getDir() != null
            ? options.getDir()
            : defaultBuildDirectory();

        settings.setInputFile(inputFile);
        settings.setDir(resolvedDir);
        settings.setJson(options.isJson());
        settings.setSuppressCS(options.isSuppressCS());
        settings.setOutputFile(
            options.getOutputFile() != null
                ? options.getOutputFile()
                : defaultOutputFile(inputFile)
        );

        if (options.isJson()) {
            settings.setMapFile(
                options.getMapFile() != null
                    ? options.getMapFile()
                    : defaultMapFile(inputFile, resolvedDir)
            );
        } else {
            settings.setMapFile(null);
        }

        return settings;
    }

    public static CleanSettings resolveCleanSettings(Path dir) {
        CleanSettings settings = new CleanSettings();
        settings.setDir(dir != null ? dir : defaultCleanDirectory());
        return settings;
    }

    public static Path defaultBuildDirectory() {
        return Paths.get("out");
    }

    public static Path defaultCleanDirectory() {
        return Paths.get("out");
    }

    public static Path defaultOutputFile(Path inputFile) {
        return siblingWithExtension(inputFile, ".xlsx");
    }

    public static Path defaultMapFile(Path inputFile, Path dir) {
        return dir.resolve(baseName(inputFile) + ".map");
    }

    public static Path siblingWithExtension(Path inputFile, String extension) {
        Path parent = inputFile.getParent();
        if (parent == null) {
            parent = Paths.get(".");
        }
        return parent.resolve(baseName(inputFile) + extension);
    }

    public static String baseName(Path inputFile) {
        String name = inputFile.getFileName().toString();
        int dot = name.lastIndexOf('.');
        return (dot > 0) ? name.substring(0, dot) : name;
    }
}