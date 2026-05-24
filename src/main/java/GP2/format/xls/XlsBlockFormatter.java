package GP2.format.xls;

import GP2.format.export.ExportHeaderBuilder;
import GP2.format.export.ExportKeys;
import GP2.format.export.ExportLayout;
import GP2.format.export.RowLayout;
import GP2.format.policy.ChecksumVisibilityPolicy;
import GP2.group.GroupPersonService;
import GP2.xls.model.SheetProperties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XlsBlockFormatter {
    private final XlsBorderFormatter borderFormatter;
    private final ExportHeaderBuilder headerBuilder;

    public XlsBlockFormatter(XlsBorderFormatter borderFormatter) {
        this.borderFormatter = borderFormatter;
        this.headerBuilder = new ExportHeaderBuilder(new GroupPersonService(), new ChecksumVisibilityPolicy());
    }

    public void format(FormatCoordinates boundary, XSSFWorkbook workbook, XSSFSheet sheet,
                       SheetProperties properties, String group) {
        ExportLayout layout = headerBuilder.build(group);

        formatBlock(sheet, layout, boundary, null, ExportKeys.TRANSACTIONS);
        formatBlock(sheet, layout, boundary, ExportKeys.TRANSACTIONS, ExportKeys.OWE);
        formatBlock(sheet, layout, boundary, ExportKeys.OWE, ExportKeys.SPENT);
        formatBlock(sheet, layout, boundary, ExportKeys.SPENT, ExportKeys.PAID);
        formatBlock(sheet, layout, boundary, ExportKeys.PAID, null);
    }

    private void formatBlock(XSSFSheet sheet, ExportLayout layout, FormatCoordinates boundary,
                             String startKey, String endKey) {
        final int leftAdjust = 1;
        final int rightAdjust = 2;

        int left = (startKey == null) ? boundary.getLeft() : getPosition(layout, startKey) - leftAdjust;
        int right = (endKey == null) ? boundary.getRight() - 1 : getPosition(layout, endKey) - rightAdjust;

        FormatCoordinates block = new FormatCoordinates(left, boundary.getTop(), right, boundary.getBottom());
        borderFormatter.setBorder(org.apache.poi.ss.usermodel.BorderStyle.THIN, block, sheet);

        sheet.addMergedRegion(new FormatCoordinates(left, boundary.getTop(), right, boundary.getTop()).toCellRangeAddress());
    }

    private int getPosition(ExportLayout layout, String key) {
        RowLayout.CellLayout cell = layout.getHeader0().getCell(key);
        return cell == null ? 0 : cell.getPosition();
    }
}