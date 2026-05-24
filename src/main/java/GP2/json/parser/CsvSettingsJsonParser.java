package GP2.json.parser;

import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;

import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.csvFileJSON.Format;
import GP2.json.model.JSONKeys;

public class CsvSettingsJsonParser {

    public csvFileJSON parse(JSONObject root) {
        csvFileJSON csvSettings = new csvFileJSON();

        csvSettings.setCSVFileName((String) root.get(JSONKeys.keyCsvFile));
        csvSettings.setHeaders((Long) root.get(JSONKeys.keyHeaders));

        parseTable(root, csvSettings);
        parsePivot(root, csvSettings);

        return csvSettings;
    }

    @SuppressWarnings("unchecked")
    private void parseTable(JSONObject root, csvFileJSON csvSettings) {
        Map<String, Object> table = (Map<String, Object>) root.get(JSONKeys.keyTable);
        if (table == null) {
            return;
        }

        csvSettings.setTable(
                toStringValue(table.get(JSONKeys.keyRows)),
                toStringValue(table.get(JSONKeys.keyColumns)),
                toStringValue(table.get(JSONKeys.keyFormat)));
    }

    @SuppressWarnings("unchecked")
    private void parsePivot(JSONObject root, csvFileJSON csvSettings) {
        Map<String, Object> pivot = (Map<String, Object>) root.get(JSONKeys.keyPivot);
        if (pivot == null) {
            return;
        }

        csvSettings.setPivot(
                toStringValue(pivot.get(JSONKeys.keyHeader)),
                toStringValue(pivot.get(JSONKeys.keyArea)),
                parseFormatMap2((Map<String, Object>) pivot.get(JSONKeys.keyFormat)));
    }

    @SuppressWarnings("unused")
    private HashMap<String, Object> parseFormatMap(Map<String, Object> format) {
        if (format == null) {
            return null;
        }

        HashMap<String, Object> result = new HashMap<>();
        putIfPresent(result, JSONKeys.keyColumns, format.get(JSONKeys.keyColumns));
        putIfPresent(result, JSONKeys.keyFormat, format.get(JSONKeys.keyFormat));
        return result;
    }

    private Format parseFormatMap2(Map<String, Object> format) {
        if (format == null) {
            return null;
        }

        Format result = new Format();
        result.setColumns(toStringValue(format.get(JSONKeys.keyColumns)));
        result.setFormat(toStringValue(format.get(JSONKeys.keyFormat)));
        return result;
    }

    private void putIfPresent(HashMap<String, Object> map, String key, Object value) {
        if (value != null) {
            map.put(key, value.toString());
        }
    }

    private String toStringValue(Object value) {
        return value == null ? null : value.toString();
    }
}
