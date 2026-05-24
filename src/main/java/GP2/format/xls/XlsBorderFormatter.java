package GP2.format.xls;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class XlsBorderFormatter {

    public void setBorder(BorderStyle borderStyle, FormatCoordinates coords, XSSFSheet sheet) {
        RegionUtil.setBorderLeft(borderStyle, coords.toCellRangeAddress(), sheet);
        RegionUtil.setBorderTop(borderStyle, coords.toCellRangeAddress(), sheet);
        RegionUtil.setBorderBottom(borderStyle, coords.toCellRangeAddress(), sheet);
        RegionUtil.setBorderRight(borderStyle, coords.toCellRangeAddress(), sheet);
        RegionUtil.setBottomBorderColor(IndexedColors.BLACK.getIndex(), coords.toCellRangeAddress(), sheet);
    }
}