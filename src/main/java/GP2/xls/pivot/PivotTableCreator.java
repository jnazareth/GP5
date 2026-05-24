package GP2.xls.pivot;

import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.usermodel.DataConsolidateFunction;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFPivotTable;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import GP2.xls.model.SheetProperties;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class PivotTableCreator {

    public void build(XSSFSheet sheet, SheetProperties properties) {
        int headerRowIndex = properties.getHeaderCount() - 1;
        int numberOfHeaderRowsToSkip = properties.getHeaderCount() - headerRowIndex;

        TreeSet<Integer> formatColumns = new TreeSet<>(properties.getFormatColumn());

        int firstRow = sheet.getFirstRowNum() + numberOfHeaderRowsToSkip;
        int lastRow = sheet.getLastRowNum();
        int firstCol = sheet.getRow(headerRowIndex).getFirstCellNum();

        CellReference topLeft = new CellReference(firstRow, firstCol);
        int numberOfColsToInclude = formatColumns.last();
        CellReference bottomRight = new CellReference(lastRow, firstCol + numberOfColsToInclude);

        String sourceRange = topLeft.formatAsString() + ":" + bottomRight.formatAsString();
        AreaReference source = new AreaReference(sourceRange, SpreadsheetVersion.EXCEL2007);

        CellReference position = new CellReference(lastRow + 2, firstCol + 1);

        Map<Integer, String> pivotColumns = getPivotColumns(sheet, headerRowIndex, formatColumns);

        XSSFPivotTable pivotTable = sheet.createPivotTable(source, position);
        pivotTable.addRowLabel(2);

        String amountFormat = properties.getFormatFormatAsString();
        for (Map.Entry<Integer, String> entry : pivotColumns.entrySet()) {
            pivotTable.addColumnLabel(
                    DataConsolidateFunction.SUM,
                    entry.getKey(),
                    entry.getValue(),
                    amountFormat
            );
        }
    }

    private Map<Integer, String> getPivotColumns(XSSFSheet sheet, int headerRowIndex, TreeSet<Integer> formatColumns) {
        Map<Integer, String> pivotColumns = new HashMap<>();
        for (int i = formatColumns.first(); i <= formatColumns.last(); i++) {
            String columnName = sheet.getRow(headerRowIndex).getCell(i).getStringCellValue();
            pivotColumns.put(i, columnName);
        }
        return pivotColumns;
    }
}