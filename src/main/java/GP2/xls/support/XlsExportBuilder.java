package GP2.xls.support;

import GP2.context.AppContextProvider;
import GP2.format.xls.FormatXLS;
import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.json.ReadJson;
import GP2.utils.group.GroupUtils;
import GP2.xls.load.CsvSheetLoader;
import GP2.xls.model.SheetProperties;
import GP2.xls.pivot.PivotTableCreator;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class XlsExportBuilder {
    private static final Logger logger = LogManager.getLogger(XlsExportBuilder.class);

    private final CsvSheetLoader csvSheetLoader = new CsvSheetLoader();
    private final PivotTableCreator pivotTableCreator = new PivotTableCreator();
    private final FormatXLS formatXLS = new FormatXLS();

    public void constructXLS(String outCSVFile, String xlsFile, String groupName, SheetProperties properties)
            throws IOException, InvalidFormatException {

        File file = new File(xlsFile);

        try (FileInputStream fileIn = new FileInputStream(file);
             XSSFWorkbook workBook = new XSSFWorkbook(fileIn)) {

            XSSFSheet sheet = workBook.createSheet(groupName);

            csvSheetLoader.load(workBook, sheet, outCSVFile, properties);
            formatXLS.formatTable(workBook, sheet, properties, groupName);
            pivotTableCreator.build(sheet, properties);

            try (FileOutputStream fileOut = new FileOutputStream(file)) {
                workBook.write(fileOut);
            }
        }
    }

    public void readFromJSON(String fileName, File file) {
        try {
            if (AppContextProvider.instance().map() == null) {
                return;
            }

            ReadJson jsonReader = new ReadJson();
            String mapFile = AppContextProvider.instance().buildSettings().getMapFile().getFileName().toString();

            AppContextProvider.instance().setMap(jsonReader.readJSONMapFile(mapFile));            

            List<String> sortedKeys = GroupUtils.sortWithDefaultGroupFirst(
                    AppContextProvider.instance().map().getGroupMap().keySet()
            );

            for (String key : sortedKeys) {
                groupCsvJsonMapping.CSV_JSON mapping =
                        AppContextProvider.instance().map().getGroupMap().get(key);

                csvFileJSON json = jsonReader.readJSON(mapping.getCsvJsonFile());
                SheetProperties properties = json.toSheetProperties();
                buildXLSFile(file, key, mapping, properties);
            }
        } catch (Exception e) {
            logger.error("Unexpected error occurred while reading from JSON and building XLS", e);
        }
    }

    public void readFromMap(String fileName, File file) {
        try {
            if (AppContextProvider.instance().map() == null) {
                return;
            }

            List<String> sortedKeys = GroupUtils.sortWithDefaultGroupFirst(
                    AppContextProvider.instance().map().getGroupMap().keySet()
            );

            for (String key : sortedKeys) {
                groupCsvJsonMapping.CSV_JSON mapping =
                        AppContextProvider.instance().map().getGroupMap().get(key);
                buildXLSFile(file, key, mapping, mapping.getSheetProperties());
            }
        } catch (Exception e) {
            logger.error("Error occurred while reading data from map for XLS export: {}", file.getAbsolutePath(), e);
        }
    }

    private void buildXLSFile(File file, String key, groupCsvJsonMapping.CSV_JSON mapping, SheetProperties properties) {
        try {
            constructXLS(mapping.getCsvFile(), file.getName(), key, properties);
        } catch (Exception e) {
            logger.error("Unexpected error during XLS construction for group: {}", key, e);
        }
    }
}