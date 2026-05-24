package GP2.xls;

import java.io.File;

import GP2.xls.support.XlsExportBuilder;
import GP2.xls.support.XlsWorkbookInitializer;

public class buildXLS {
    private final XlsWorkbookInitializer initializer = new XlsWorkbookInitializer();
    private final XlsExportBuilder builder = new XlsExportBuilder();

    public File InitializeXLS(String fileName) {
        return initializer.initialize(fileName);
    }

    public void readFromJSON(String fileName, File file) {
        builder.readFromJSON(fileName, file);
    }

    public void readFromMap(String fileName, File file) {
        builder.readFromMap(fileName, file);
    }
}