package GP2.format.xls;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import GP2.xls.model.SheetProperties;

import java.util.Iterator;

public class XlsHeaderFormatter {
    private final XlsStyleFactory styleFactory;
    private final XlsBorderFormatter borderFormatter;

    public XlsHeaderFormatter(XlsStyleFactory styleFactory, XlsBorderFormatter borderFormatter) {
        this.styleFactory = styleFactory;
        this.borderFormatter = borderFormatter;
    }


    public void format(FormatCoordinates boundary, XSSFWorkbook workbook, XSSFSheet sheet, SheetProperties properties) {
        int lastHeaderRow = properties.getHeaderCount() - 1;
        colorHeaderRows(workbook, sheet, lastHeaderRow);

        FormatCoordinates header = new FormatCoordinates(
                boundary.getLeft(),
                boundary.getTop(),
                boundary.getRight() - 1,
                lastHeaderRow
        );

        borderFormatter.setBorder(BorderStyle.DOUBLE, header, sheet);
    }

    private void colorHeaderRows(XSSFWorkbook workbook, XSSFSheet sheet, int lastHeaderRow) {
        XSSFCellStyle style = styleFactory.createHeaderStyle(workbook);

        int remaining = lastHeaderRow;
        Iterator<Row> rows = sheet.iterator();

        while (rows.hasNext()) {
            if (remaining < 0) {
                break;
            }

            Row row = rows.next();
            Iterator<Cell> cells = row.cellIterator();
            while (cells.hasNext()) {
                Cell cell = cells.next();
                if (cell != null) {
                    cell.setCellStyle(style);
                }
            }
            remaining--;
        }
    }
}