package GP2.account.export;

import GP2.context.AppContextProvider;
import GP2.json.WriteJson;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class JsonExporter {
    private static final Logger logger = LogManager.getLogger(JsonExporter.class);

    public void export(String fileName) {
        if (!AppContextProvider.instance().buildSettings().isJson()) {
            return;
        }

        writeJsonFiles();
        writeMapFile(fileName);
    }

    private void writeJsonFiles() {
        if (AppContextProvider.instance().map() == null) return;
        WriteJson writer = new WriteJson();

        AppContextProvider.instance().map().getGroupMap().forEach((key, cj) ->
                writer.writeJSON(cj.getCsvJsonFile(), cj.getCsvFileJSON())
        );
    }

    private void writeMapFile(String fileName) {
        if (AppContextProvider.instance().map() == null) return;
        WriteJson writer = new WriteJson();

        String jsonMapFile = AppContextProvider.instance().buildSettings().getMapFile().toString();
        writer.writeJSONMapFile(jsonMapFile, fileName, AppContextProvider.instance().map());
    }
}