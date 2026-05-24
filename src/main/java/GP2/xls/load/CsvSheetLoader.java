package GP2.xls.load;

import GP2.context.AppContextProvider;
import GP2.utils.Constants;
import GP2.xls.model.SheetProperties;

import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;

public class CsvSheetLoader {
    private static final Logger logger = LogManager.getLogger(CsvSheetLoader.class);

    public void load(XSSFWorkbook workbook, XSSFSheet sheet, String outCsvFile, SheetProperties properties) {
        Path path = Path.of(outCsvFile);

        if (!path.isAbsolute() && path.getParent() == null) {
            path = AppContextProvider.instance().buildSettings().getDir().resolve(path);
        }
        File file = path.toFile();

        try (FileReader fileReader = new FileReader(file);
             BufferedReader reader = new BufferedReader(fileReader)) {

            XSSFCellStyle cellStyle = workbook.createCellStyle();
            DataFormat dataFormat = workbook.createDataFormat();
            cellStyle.setDataFormat(dataFormat.getFormat(properties.getFormat()));

            String line;
            int rowNum = 0;

            while ((line = reader.readLine()) != null) {
                Row row = sheet.createRow(rowNum);
                String[] values = line.split(Constants._TAB_SEPARATOR);

                for (int i = 0; i < values.length; i++) {
                    Cell cell = row.createCell(i);
                    if (NumberUtils.isCreatable(values[i])) {
                        cell.setCellValue(Double.parseDouble(values[i]));
                    } else {
                        cell.setCellValue(values[i]);
                    }

                    if (isFormattedCell(rowNum, i, properties)) {
                        cell.setCellStyle(cellStyle);
                    }
                }
                rowNum++;
            }
        } catch (IOException e) {
            logger.error("Error loading CSV into sheet: {}", outCsvFile, e);
        }
    }

    private boolean isFormattedCell(int row, int column, SheetProperties properties) {
        return properties.getRows().contains(row) && properties.getColumns().contains(column);
    }
}