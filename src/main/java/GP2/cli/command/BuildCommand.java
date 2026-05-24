package GP2.cli.command;

import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;
import picocli.CommandLine.Parameters;

import java.nio.file.Path;

import GP2.cli.config.BuildSettings;
import GP2.cli.resolver.SettingsResolver;
import GP2.cli.service.BuildService;

@Command(
    name = "build",
    mixinStandardHelpOptions = true,
    description = "Builds an XLS file. If no output file is provided, one is derived from the input file."
)
public class BuildCommand extends BaseCommand {

    @Mixin
    private BuildOptions options;

    @Parameters(index = "0", paramLabel = "<input-file>", description = "Input file")
    private Path inputFile;

    @Override
    public Integer call() {
        if (options.getMapFile() != null && !options.isJson()) {
            throw parameterException("Option --map requires --json.");
        }

        BuildSettings settings = SettingsResolver.resolveBuildSettings(inputFile, options);

        validateFileExists(settings.getInputFile(), "Input file");
        ensureDirectoryExists(settings.getDir(), "intermediate directory");
        ensureParentDirectoryExists(settings.getOutputFile(), "output file parent directory");
        ensureParentDirectoryExists(settings.getMapFile(), "map file parent directory");

        System.out.println("Running BUILD");
        System.out.println("Input file  : " + settings.getInputFile());
        System.out.println("Output file : " + settings.getOutputFile());
        System.out.println("Map file    : " + (settings.getMapFile() != null ? settings.getMapFile() : "<none>"));
        System.out.println("Dir         : " + settings.getDir());
        System.out.println("Build JSON  : " + settings.isJson());
        System.out.println("Suppress CS : " + settings.isSuppressCS());

        try {
            BuildService.build(settings);
            return 0;
        } catch (Exception e) {
            System.err.println("Build failed: " + e.getMessage());
            return 1;
        }
    }
}