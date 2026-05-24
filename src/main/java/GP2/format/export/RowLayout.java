package GP2.format.export;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class RowLayout {
    private static final Logger logger = LogManager.getLogger(RowLayout.class);

    private final List<CellLayout> cells = new ArrayList<>();

    public RowLayout() {
    }

    public RowLayout(RowLayout other) {
        for (CellLayout c : other.cells) {
            addCell(c.getPosition(), c.getName(), c.getValue());
        }
    }

    public void addCell(int position, String key, String value) {
        cells.add(new CellLayout(position, key, value));
    }

    public CellLayout getCell(String name) {
        for (CellLayout c : cells) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public CellLayout getCell(int position) {
        for (CellLayout c : cells) {
            if (c.getPosition() == position) {
                return c;
            }
        }
        return null;
    }

    public CellLayout setValue(int position, String value) {
        CellLayout cell = getCell(position);
        if (cell != null) {
            cell.setValue(value);
        }
        return cell;
    }

    public CellLayout setValue(String name, String value) {
        CellLayout cell = getCell(name);
        if (cell != null) {
            cell.setValue(value);
        }
        return cell;
    }

    public int length() {
        return cells.size();
    }

    public void clear() {
        cells.clear();
    }

    public List<CellLayout> getCells() {
        return cells;
    }

    public static class CellLayout {
        private final int position;
        private final String name;
        private String value;

        public CellLayout(int position, String name, String value) {
            this.position = position;
            this.name = name;
            this.value = value;
        }

        public int getPosition() {
            return position;
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}