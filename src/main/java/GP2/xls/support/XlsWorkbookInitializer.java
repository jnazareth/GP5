package GP2.xls.support;

import GP2.context.AppContextProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class XlsWorkbookInitializer {
    private static final Logger logger = LogManager.getLogger(XlsWorkbookInitializer.class);

    public File initialize(String fileName) {
        try {
            String xlsFile = AppContextProvider.instance().buildSettings().getOutputFile().getFileName().toString();

            File target = new File(xlsFile);
            String fileToRecreate = target.getName();

            if (target.exists() && !target.delete()) {
                logger.warn("Failed to delete existing file: {}", fileToRecreate);
            }

            File recreated = new File(fileToRecreate);

            XSSFWorkbook workbook = new XSSFWorkbook();
            try (FileOutputStream out = new FileOutputStream(recreated)) {
                workbook.write(out);
            }
            workbook.close();

            return recreated;
        } catch (IOException e) {
            logger.error("Error occurred while initializing XLS file: {}", fileName, e);
            return null;
        }
    }
}