package GP2.format.xls;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import GP2.xls.model.SheetProperties;

public class XlsTableBoundaryResolver {
    private static final Logger logger = LogManager.getLogger(XlsTableBoundaryResolver.class);

    public FormatCoordinates resolve(XSSFSheet sheet, SheetProperties properties) {
        int headerRow1 = properties.getHeaderCount() - 1;

        int firstHeaderRow = sheet.getFirstRowNum();
        int lastHeaderRow = headerRow1;
        Row headerRow = sheet.getRow(headerRow1);
        if (headerRow == null) {
            logger.warn("Header row is null at index: " + headerRow1);
            return null;
        }
        short firstHeaderCol = headerRow.getFirstCellNum();
        int lastHeaderCol = firstHeaderCol;
        int lastRow = sheet.getLastRowNum();

        for (int r = firstHeaderRow; r <= lastHeaderRow; r++) {
            Row row = sheet.getRow(r);
            lastHeaderCol = Math.max(lastHeaderCol, row.getLastCellNum());
        }
        return new FormatCoordinates(firstHeaderCol, firstHeaderRow, lastHeaderCol, lastRow);
    }
}