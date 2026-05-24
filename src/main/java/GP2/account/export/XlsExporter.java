package GP2.account.export;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
    
import GP2.context.AppContextProvider;
import GP2.xls.buildXLS;

public class XlsExporter {
    private static final Logger logger = LogManager.getLogger(XlsExporter.class);

    public void build(String fileName) {
        buildXLS xls = new buildXLS();
        File file = xls.InitializeXLS(fileName);

        if (file == null) return;

        if (AppContextProvider.instance().buildSettings().isJson())
            xls.readFromJSON(fileName, file);
        else
            xls.readFromMap(fileName, file);
    }
}