package GP2.json;

import java.io.IOException;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.json.writer.JsonFileWriter;

public class WriteJson {
    private static final Logger logger = LogManager.getLogger(WriteJson.class);

    private final JsonFileWriter fileWriter;

    public WriteJson() {
        this.fileWriter = new JsonFileWriter();
    }

    public void writeJSON(String fileName, csvFileJSON csvJson) {
        try {
            fileWriter.write(fileName, csvJson);
        } catch (IOException e) {
            logger.error("Failed to write JSON file: {}", fileName, e);
        } catch (Exception e) {
            logger.error("Unexpected error occurred: {}", e.getMessage(), e);
        }
    }

    public String writeJSONMapFile(String mapFile, String sourceFileName, groupCsvJsonMapping jsonMap) {
        try {
            fileWriter.write(mapFile, jsonMap);
            return mapFile;
        } catch (IOException e) {
            logger.error("Failed to write JSON map file: {}", mapFile, e);
            return mapFile;
        }
    }

    @Deprecated
    public String writeJSONMapFile2(String mapFile, String sourceFileName, Map<String,groupCsvJsonMapping.CSV_JSON> jsonMap) {
        try {
            fileWriter.write(mapFile, jsonMap);
            return mapFile;
        } catch (IOException e) {
            logger.error("Failed to write JSON map file: {}", mapFile, e);
            return mapFile;
        }
    }

}