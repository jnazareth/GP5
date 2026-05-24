package GP2.json.serializer;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import GP2.group.mapping.groupCsvJsonMapping;
import GP2.json.model.JSONKeys;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GroupCsvMappingSerializer {
    private static final Logger logger = LogManager.getLogger(GroupCsvMappingSerializer.class);

    @SuppressWarnings("unchecked")    
    public JSONObject toJson(String fileName, groupCsvJsonMapping mapping) {
        JSONObject root = new JSONObject();
        root.put(JSONKeys.keyFilename, fileName);

        JSONArray array = new JSONArray();
        for (String groupName : mapping.getGroupMap().keySet()) {
            groupCsvJsonMapping.CSV_JSON item = mapping.getGroupMap().get(groupName);

            JSONObject mapItem = new JSONObject();
            mapItem.put(JSONKeys.keyGroupName, groupName);
            mapItem.put(JSONKeys.keyCsvFile, item.getCsvFile());
            mapItem.put(JSONKeys.keyCsvJSONFile, item.getCsvJsonFile());

            array.add(mapItem);
        }

        root.put(JSONKeys.keyMapping, array);
        return root;
    }
}
