package GP2.cli.service;

import GP2.account.AccountService;
import GP2.cli.config.BuildSettings;
import GP2.context.AppContext;
import GP2.context.AppContextProvider;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.group.model.Groups;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class BuildService {
    private static final Logger logger = LogManager.getLogger(BuildService.class);

    private BuildService() {
    }

    private static void processBuild(BuildSettings settings) throws IOException {
        AppContext ctx = new AppContext(new Groups(), new groupCsvJsonMapping(null, null) , settings);
        AppContextProvider.init(ctx);

		AccountService accountSvc = new AccountService() ;
        accountSvc.process(settings.getInputFile().toString());
    }

    public static void build(BuildSettings settings) throws IOException {
        Path inputFile = settings.getInputFile();
        Path outputFile = settings.getOutputFile();
        Path mapFile = settings.getMapFile();
        Path dir = settings.getDir();
        boolean json = settings.isJson();
        Path jsonFile = settings.getJsonFile();
        boolean suppressCS = settings.isSuppressCS();

        Files.createDirectories(dir);
        ensureParentDirectoryExists(outputFile);
        ensureParentDirectoryExists(mapFile);

        processBuild(settings);
    }

    private static void ensureParentDirectoryExists(Path file) throws IOException {
        if (file == null) {
            return;
        }
        Path parent = file.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }
}