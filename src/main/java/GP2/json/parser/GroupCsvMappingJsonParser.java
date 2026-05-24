package GP2.json.parser;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.json.model.JSONKeys;
import GP2.xls.model.SheetProperties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GroupCsvMappingJsonParser {
    private static final Logger logger = LogManager.getLogger(GroupCsvMappingJsonParser.class);

    public groupCsvJsonMapping parse(String mapFile, JSONObject root) {
        groupCsvJsonMapping mapping = new groupCsvJsonMapping(mapFile, null);

        JSONArray items = (JSONArray) root.get(JSONKeys.keyMapping);
        if (items == null) {
            return mapping;
        }

        for (Object obj : items) {
            JSONObject item = (JSONObject) obj;

            String groupName = (String) item.get(JSONKeys.keyGroupName);
            String csvFile = (String) item.get(JSONKeys.keyCsvFile);
            String csvJson = (String) item.get(JSONKeys.keyCsvJSONFile);

            mapping.addItem(
                    groupName,
                    csvFile,
                    csvJson,
                    new csvFileJSON(),
                    new SheetProperties());
        }

        return mapping;
    }
}
