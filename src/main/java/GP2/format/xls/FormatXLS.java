package GP2.format.xls;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import GP2.xls.model.SheetProperties;

public class FormatXLS {
    private final XlsTableBoundaryResolver boundaryResolver = new XlsTableBoundaryResolver();
    private final XlsBorderFormatter borderFormatter = new XlsBorderFormatter();
    private final XlsHeaderFormatter headerFormatter =
            new XlsHeaderFormatter(new XlsStyleFactory(), borderFormatter);
    private final XlsBlockFormatter blockFormatter =
            new XlsBlockFormatter(borderFormatter);

    public void formatTable(XSSFWorkbook workbook, XSSFSheet sheet, SheetProperties properties, String group) {
        FormatCoordinates boundary = boundaryResolver.resolve(sheet, properties);
        if (boundary == null) {
            return;
        }
        headerFormatter.format(boundary, workbook, sheet, properties);
        blockFormatter.format(boundary, workbook, sheet, properties, group);
    }
}