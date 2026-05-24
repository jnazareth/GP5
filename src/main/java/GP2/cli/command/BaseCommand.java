package GP2.cli.command;

import picocli.CommandLine;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Spec;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Callable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class BaseCommand implements Callable<Integer> {
    private static final Logger logger = LogManager.getLogger(BaseCommand.class);

    @Spec
    protected CommandSpec spec;

    protected void validateFileExists(Path path, String label) {
        if (path == null) {
            return;
        }
        if (!Files.exists(path)) {
            throw parameterException(label + " does not exist: " + path);
        }
        if (!Files.isRegularFile(path)) {
            throw parameterException(label + " is not a file: " + path);
        }
    }

    protected void validateDirectoryExists(Path path, String label) {
        if (path == null) {
            return;
        }
        if (!Files.exists(path)) {
            throw parameterException(label + " does not exist: " + path);
        }
        if (!Files.isDirectory(path)) {
            throw parameterException(label + " is not a directory: " + path);
        }
    }

    protected void ensureDirectoryExists(Path path, String label) {
        if (path == null) {
            return;
        }
        try {
            Files.createDirectories(path);
        } catch (IOException e) {
            throw parameterException("Unable to create " + label + ": " + path + " (" + e.getMessage() + ")");
        }
    }

    protected void ensureParentDirectoryExists(Path file, String label) {
        if (file == null) {
            return;
        }
        Path parent = file.getParent();
        if (parent != null) {
            ensureDirectoryExists(parent, label);
        }
    }

    protected CommandLine.ParameterException parameterException(String message) {
        if (spec != null && spec.commandLine() != null) {
            return new CommandLine.ParameterException(spec.commandLine(), message);
        }
        return new CommandLine.ParameterException(new CommandLine(this), message);
    }
}