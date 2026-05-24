package GP2.cli.command;

import picocli.CommandLine.IVersionProvider;

import java.io.InputStream;
import java.util.jar.Manifest;

public class ManifestVersionProvider implements IVersionProvider {

    @Override
    public String[] getVersion() throws Exception {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("META-INF/MANIFEST.MF")) {
            if (is == null) {
                return new String[]{"gpCLI version information not available"};
            }

            Manifest manifest = new Manifest(is);

            String title = manifest.getMainAttributes().getValue("Implementation-Title");
            if (title == null || title.isBlank()) {
                title = "gpCLI";
            }

            String version = manifest.getMainAttributes().getValue("Implementation-Version");
            if (version == null || version.isBlank()) {
                version = "unknown";
            }

            return new String[]{title + " version " + version};
        }
    }
}