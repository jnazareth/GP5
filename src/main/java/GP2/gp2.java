package GP2;

import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import GP2.cli.command.BuildCommand;
import GP2.cli.command.CleanCommand;
import GP2.cli.command.ManifestVersionProvider;

@Command(
    name = "gp2",
    mixinStandardHelpOptions = true,
    versionProvider = ManifestVersionProvider.class,
    description = "Build XLS files and clean intermediate artifacts.",
    subcommands = {
        BuildCommand.class,
        CleanCommand.class
    }
)
public class gp2 implements Runnable {

    private static final char[] SPINNER = {'|', '/', '-', '\\'};
    private static final String[] COLORS = {
        "\u001B[31m", // Red
        "\u001B[32m", // Green
        "\u001B[33m", // Yellow
        "\u001B[34m"  // Blue
    };
    private static final String RESET = "\u001B[0m";

    private static void displaySpinner(long elapsedTimeMs) {
        int index = (int) (elapsedTimeMs / 100);
        String color = COLORS[index % COLORS.length];
        char spinnerChar = SPINNER[index % SPINNER.length];
        System.out.print("\r" + color + spinnerChar + RESET + " " + elapsedTimeMs + " ms");
    }

    private static void displayElapsedTime(long elapsedTimeMs) {
        double seconds = elapsedTimeMs / 1000.0;
        System.out.print("\r" + " ".repeat(50));
        System.out.printf("\rElapsed time: %.3f seconds%n", seconds);
    }

    public static void main(String[] args) throws Exception {
        long startTime = System.currentTimeMillis();

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(() -> new CommandLine(new gp2()).execute(args));

        try {
            while (!future.isDone()) {
                long elapsedTime = System.currentTimeMillis() - startTime;
                displaySpinner(elapsedTime);
                Thread.sleep(100);
            }

            int result = future.get();
            long totalElapsedTime = System.currentTimeMillis() - startTime;
            displayElapsedTime(totalElapsedTime);
            System.exit(result);
        } finally {
            executor.shutdown();
        }
    }

    @Override
    public void run() {
        System.out.print("\r" + " ".repeat(50));
        System.out.print("\r");
        CommandLine.usage(this, System.out);
    }
}