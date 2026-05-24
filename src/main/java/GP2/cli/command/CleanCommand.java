package GP2.cli.command;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.nio.file.Files;
import java.nio.file.Path;

import GP2.cli.config.CleanSettings;
import GP2.cli.resolver.SettingsResolver;
import GP2.cli.service.CleanService;

@Command(
    name = "clean",
    mixinStandardHelpOptions = true,
    description = "Cleans intermediate files and directory. Defaults to directory 'out' when -dir is not specified."
)
public class CleanCommand extends BaseCommand {

    @Option(names = {"--dir"}, description = "Directory to clean. Defaults to 'out'")
    private Path dir;

        @Override
    public Integer call() {
        CleanSettings settings = SettingsResolver.resolveCleanSettings(dir);

        System.out.println("Running CLEAN");
        System.out.println("Dir         : " + settings.getDir());

        if (!Files.exists(settings.getDir())) {
            System.out.println("Directory does not exist. Nothing to clean.");
            return 0;
        }

        validateDirectoryExists(settings.getDir(), "Intermediate directory");

        try {
            CleanService.clean(settings);
            System.out.println("Clean completed successfully.");
            return 0;
        } catch (Exception e) {
            System.err.println("Clean failed: " + e.getMessage());
            return 1;
        }
    }
}