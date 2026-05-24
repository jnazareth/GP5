package GP2.json.serializer;

import org.json.simple.JSONObject;

import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.csvFileJSON.Format;
import GP2.group.mapping.csvFileJSON.Pivot;
import GP2.group.mapping.csvFileJSON.Table;
import GP2.json.model.JSONKeys;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CsvFileJsonSerializer {
    private static final Logger logger = LogManager.getLogger(CsvFileJsonSerializer.class);

    @SuppressWarnings("unchecked")
    public JSONObject toJson(csvFileJSON source) {
        JSONObject root = new JSONObject();
        root.put(JSONKeys.keyCsvFile, source.getCSVFileName());
        root.put(JSONKeys.keyHeaders, source.getHeaders());
        root.put(JSONKeys.keyTable, buildTable(source));
        root.put(JSONKeys.keyPivot, buildPivot(source));
        return root;
    }

    private JSONObject buildTable(csvFileJSON source) {
        JSONObject table = new JSONObject();
        Table mapTable2 = source.getTable();
        if (mapTable2 != null) {
            putIfPresent(table, JSONKeys.keyRows, mapTable2.getRows());
            putIfPresent(table, JSONKeys.keyColumns, mapTable2.getColumns());
            putIfPresent(table, JSONKeys.keyFormat, mapTable2.getFormat());
        }

        return table;
    }

    @SuppressWarnings("unchecked")
    private JSONObject buildPivot(csvFileJSON source) {
        JSONObject pivot = new JSONObject();
        Pivot mapPivot2 = source.getPivot();
        if (mapPivot2 != null) {
            putIfPresent(pivot, JSONKeys.keyArea, mapPivot2.getArea());
            putIfPresent(pivot, JSONKeys.keyHeader, mapPivot2.getHeader());

            Format format = mapPivot2.getFormat();
            if (format != null) {
                JSONObject formatJson = new JSONObject();
                putIfPresent(formatJson, JSONKeys.keyColumns, format.getColumns());
                putIfPresent(formatJson, JSONKeys.keyFormat, format.getFormat());
                pivot.put(JSONKeys.keyFormat, formatJson);
            }
        }

        return pivot;
    }

    private void putIfPresent(JSONObject json, String key, Object value) {
        if (value != null) {
            json.put(key, value);
        }
    }
}
