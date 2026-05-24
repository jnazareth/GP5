package GP2.account;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.account.export.JsonExporter;
import GP2.account.export.XlsExporter;
import GP2.account.input.CsvTransactionReader;

public class AccountService {
    private static final Logger logger = LogManager.getLogger(AccountService.class);

    private final CsvTransactionReader csvReader = new CsvTransactionReader();
    private final JsonExporter jsonExporter = new JsonExporter();
    private final XlsExporter xlsExporter = new XlsExporter();

    public void process(String csvFile) {
        csvReader.readAndProcess(csvFile);
        jsonExporter.export(csvFile);
        xlsExporter.build(csvFile);
    }
}