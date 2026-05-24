package GP2.format.csv;

import GP2.format.export.RowLayout;
import GP2.utils.Constants;

public class CsvRowSerializer {

    public String toCsvLine(RowLayout row) {
        StringBuilder line = new StringBuilder();
        int pos = 1;

        for (RowLayout.CellLayout cell : row.getCells()) {
            while (pos < cell.getPosition()) {
                line.append(Constants._TAB_SEPARATOR);
                pos++;
            }
            line.append(cell.getValue()).append(Constants._TAB_SEPARATOR);
            pos++;
        }

        return line.toString();
    }
}