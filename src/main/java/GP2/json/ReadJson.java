package GP2.json;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.json.reader.JsonFileReader;

public class ReadJson {
    private static final Logger logger = LogManager.getLogger(ReadJson.class);

    private final JsonFileReader jsonFileReader;

    public ReadJson() {
        this.jsonFileReader = new JsonFileReader();
    }

    public csvFileJSON readJSON(String fileName) {
        try {
            return jsonFileReader.readObject(fileName, csvFileJSON.class);
        } catch (IOException e) {
            logger.error("Failed to read CSV settings JSON: {}", fileName, e);
            return new csvFileJSON();
        }
    }

    public groupCsvJsonMapping readJSONMapFile(String mapFile) {
        try {
            return jsonFileReader.readObject(mapFile, groupCsvJsonMapping.class);
        } catch (IOException e) {
            logger.error("Failed to read JSON map file: {}", mapFile, e);
            return new groupCsvJsonMapping();
        }
    }
}