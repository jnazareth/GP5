package GP2.format.export;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExportRepository {
    private final Map<String, List<RowLayout>> rowsByGroup = new HashMap<>();

    public void addRow(String group, RowLayout row) {
        rowsByGroup.computeIfAbsent(group, g -> new ArrayList<>()).add(row);
    }

    public List<RowLayout> getRows(String group) {
        return rowsByGroup.getOrDefault(group, new ArrayList<>());
    }
}