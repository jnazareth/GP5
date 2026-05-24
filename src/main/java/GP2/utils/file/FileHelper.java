package GP2.utils.file;

import GP2.context.AppContextProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class FileHelper {
    private static final Logger logger = LogManager.getLogger(FileHelper.class);

    private FileHelper() {
    }

    public static List<String> searchWithWildcard(Path rootDir, String pattern) throws IOException {
        PathMatcher matcher = FileSystems.getDefault().getPathMatcher(pattern);

        try (Stream<Path> stream = Files.walk(rootDir)) {
            return stream
                    .filter(Files::isRegularFile)
                    .map(Path::getFileName)
                    .filter(path -> path != null && matcher.matches(path))
                    .map(Path::toString)
                    .collect(Collectors.toList());
        }
    }

    public static List<String> getFilesToDelete(String path, String pattern) {
        try {
            Path filesPath = Paths.get(path);
            return searchWithWildcard(filesPath, pattern);
        } catch (Exception e) {
            logger.error("Error occurred while getting files to delete in path: {} with pattern: {}", path, pattern, e);
            return new ArrayList<>();
        }
    }

    public static boolean deleteFiles(String folder, List<String> filesToDelete) {
        if (filesToDelete == null || filesToDelete.isEmpty()) {
            return true;
        }

        boolean allDeleted = true;
        Path dir = Paths.get(folder);

        for (String fileName : filesToDelete) {
            try {
                boolean deleted = Files.deleteIfExists(dir.resolve(fileName));
                if (!deleted) {
                    logger.warn("File not found for deletion: {}", dir.resolve(fileName));
                }
            } catch (IOException e) {
                logger.error("Unable to delete file: {}", dir.resolve(fileName), e);
                allDeleted = false;
            }
        }

        return allDeleted;
    }

    public static void deleteFiles(String path, String pattern) {
        List<String> files = getFilesToDelete(path, pattern);
        deleteFiles(path, files);
    }

    public static Path getFile(String fileName) throws FileNotFoundException {
        Path path = Paths.get(fileName);
        if (Files.exists(path)) {
            return path;
        }
        throw new FileNotFoundException("File " + fileName + " does not exist.");
    }

    public static boolean isEmpty(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            try (DirectoryStream<Path> directory = Files.newDirectoryStream(path)) {
                return !directory.iterator().hasNext();
            }
        }
        return false;
    }

    public static boolean deleteDirectory(Path directory) {
        if (directory == null || !Files.exists(directory)) {
            return true;
        }

        try (Stream<Path> walk = Files.walk(directory)) {
            walk.sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
            return true;
        } catch (Exception e) {
            logger.error("Error deleting directory: {}", directory, e);
            return false;
        }
    }

    public static BufferedWriter getFileWriter2(String fileName) {
        try {
            Path path = Paths.get(fileName);

            if (!path.isAbsolute() && path.getParent() == null) {
                Path dir = AppContextProvider.instance().buildSettings().getDir();
                path = dir.resolve(fileName);
            }

            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            return Files.newBufferedWriter(path);
        } catch (IOException e) {
            logger.error("Error occurred while getting writer for file: {}", fileName, e);
            return null;
        }
    }

    public static BufferedReader getFileReader2(String fileName) {
        try {
            Path path = Paths.get(fileName);

            if (!path.isAbsolute() && path.getParent() == null) {
                Path dir = AppContextProvider.instance().buildSettings().getDir();
                path = dir.resolve(fileName);
            }

            return Files.newBufferedReader(path);
        } catch (IOException e) {
            logger.error("Error occurred while getting reader for file: {}", fileName, e);
            return null;
        }
    }
    public static Path buildGroupOutputFile(String groupName, String inputFilename) {
        int csvPos = inputFilename.lastIndexOf(".csv");
        if (csvPos < 0 || csvPos != inputFilename.length() - 4) {
            throw new IllegalArgumentException("Input filename must end with .csv: " + inputFilename);
        }

        String baseName = inputFilename.substring(0, csvPos);
        String outputFilename = groupName + "." + baseName + ".out.csv";
        return Path.of(outputFilename);
    }
}