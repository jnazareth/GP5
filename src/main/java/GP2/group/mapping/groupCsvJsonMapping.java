package GP2.group.mapping;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import GP2.xls.model.SheetProperties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class groupCsvJsonMapping {
    private static final Logger logger = LogManager.getLogger(groupCsvJsonMapping.class);

    @JsonProperty("groupMap")
    private Map<String, CSV_JSON> groupMap = new HashMap<>();

    public groupCsvJsonMapping() {
    }

    public groupCsvJsonMapping(String group, CSV_JSON cj) {
        if (group != null && cj != null) {
            groupMap.put(group, cj);
        }
    }

    public Map<String, CSV_JSON> addItem(String g, String c, String j, csvFileJSON cj, SheetProperties sp) {
        groupMap.put(g, new CSV_JSON(c, j, cj, sp));
        return groupMap;
    }

    public Map<String, CSV_JSON> getGroupMap() {
        return groupMap;
    }

    public void setGroupMap(Map<String, CSV_JSON> groupMap) {
        this.groupMap = groupMap;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            if (groupMap == null || groupMap.isEmpty()) {
                return "";
            }
            for (String key : groupMap.keySet()) {
                sb.append(key).append(System.lineSeparator());
                CSV_JSON cj = groupMap.get(key);
                if (cj == null) {
                    logger.warn("No CSV_JSON mapping found for group: {}", key);
                    continue;
                }
                sb.append(cj).append(System.lineSeparator());
            }
        } catch (Exception e) {
            logger.error("Error occurred during toString in groupCsvJsonMapping", e);
        }
        return sb.toString();
    }

    @JsonIgnoreProperties({ "csvFileJson", "sheetProperties" })
    public static class CSV_JSON {

        @JsonProperty("csvFile")
        private String csvFile;

        @JsonProperty("csvJsonFile")
        private String csvJsonFile;

        @JsonProperty("csvFileJson")
        private csvFileJSON csvFileJSON;

        @JsonProperty("sheetProperties")
        private SheetProperties sheetProperties;

        public CSV_JSON() {
        }

        public CSV_JSON(String csvFile, String csvJsonFile, csvFileJSON csvFileJSON, SheetProperties sheetProperties) {
            this.csvFile = csvFile;
            this.csvJsonFile = csvJsonFile;
            this.csvFileJSON = csvFileJSON;
            this.sheetProperties = sheetProperties;
        }

        public String getCsvFile() {
            return csvFile;
        }

        public void setCsvFile(String csvFile) {
            this.csvFile = csvFile;
        }

        public String getCsvJsonFile() {
            return csvJsonFile;
        }

        public void setCsvJsonFile(String csvJsonFile) {
            this.csvJsonFile = csvJsonFile;
        }

        public csvFileJSON getCsvFileJSON() {
            return csvFileJSON;
        }

        public void setCsvFileJSON(csvFileJSON csvFileJSON) {
            this.csvFileJSON = csvFileJSON;
        }

        public SheetProperties getSheetProperties() {
            return sheetProperties;
        }

        public void setSheetProperties(SheetProperties sheetProperties) {
            this.sheetProperties = sheetProperties;
        }

        @Override
        public String toString() {
            return "\t[" + csvFile + "][" + csvJsonFile + "][" + csvFileJSON + "][" + sheetProperties + "]";
        }
    }
}