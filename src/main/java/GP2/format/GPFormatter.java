package GP2.format;

import GP2.context.AppContextProvider;
import GP2.format.csv.CsvExportWriter;
import GP2.format.csv.CsvRowSerializer;
import GP2.format.export.ExportHeaderBuilder;
import GP2.format.export.ExportLayout;
import GP2.format.export.ExportRepository;
import GP2.format.export.ExportRowBuilder;
import GP2.format.export.ExportTemplateBuilder;
import GP2.format.export.RowLayout;
import GP2.format.policy.ChecksumVisibilityPolicy;
import GP2.group.CurrencyExportService;
import GP2.group.GroupPersonService;
import GP2.group.mapping.csvFileJSON;
import GP2.group.mapping.groupCsvJsonMapping;
import GP2.xls.model.SheetProperties;

import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GPFormatter {
    private static final Logger logger = LogManager.getLogger(GPFormatter.class);

    private final ExportRepository repository = new ExportRepository();
    private final ChecksumVisibilityPolicy checksumPolicy = new ChecksumVisibilityPolicy();
    private final CurrencyExportService currencyService = new CurrencyExportService();
    private final GroupPersonService personService = new GroupPersonService();

    private final ExportRowBuilder rowBuilder = new ExportRowBuilder(checksumPolicy);
    private final ExportHeaderBuilder headerBuilder = new ExportHeaderBuilder(personService, checksumPolicy);

    private final CsvExportWriter csvExportWriter;

    public GPFormatter() {
        this.csvExportWriter = new CsvExportWriter(
                new CsvRowSerializer(),
                new ExportTemplateBuilder(),
                new GP2.format.csv.SheetPropertiesFactory(currencyService, personService)
        );
    }

    public void prepareToExportGroup(String item, String category, String subcategory,
                                     String desc, String amt, String from, String to,
                                     String group, String action) {
        Double rate = currencyService.getGroupRate(group);
        RowLayout row = rowBuilder.build(item, category, subcategory, desc, amt, from, to, group, action, rate);
        repository.addRow(group, row);
    }

    public void exportToCSVGroup(String fileName) {
        if (AppContextProvider.instance().groups() == null) {
            return;
        }

        Set<String> groups = AppContextProvider.instance().groups().keys();
        for (String group : groups) {
            try {
                ExportLayout layout = headerBuilder.build(group);
                SheetProperties sp = csvExportWriter.write(group, layout, repository);

                groupCsvJsonMapping.CSV_JSON cj = AppContextProvider.instance().map().getGroupMap().get(group);
                csvFileJSON csvFile = sp.toCsvFileJSON();

                AppContextProvider.instance().map().addItem(group, cj.getCsvFile(), cj.getCsvJsonFile(), csvFile, sp);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}