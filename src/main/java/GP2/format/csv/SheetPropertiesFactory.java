package GP2.format.csv;

import GP2.context.AppContextProvider;
import GP2.format.export.ExportKeys;
import GP2.format.export.ExportLayout;
import GP2.format.export.RowLayout;
import GP2.group.GroupPersonService;
import GP2.group.CurrencyExportService;
import GP2.utils.Constants;
import GP2.xls.model.SheetProperties;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SheetPropertiesFactory {
    private static final Logger logger = LogManager.getLogger(SheetPropertiesFactory.class);

    private final CurrencyExportService currencyService;
    private final GroupPersonService personService;

    public SheetPropertiesFactory(CurrencyExportService currencyService,
                                  GroupPersonService personService) {
        this.currencyService = currencyService;
        this.personService = personService;
    }

    public SheetProperties build(String group, int rowCount, int headerCount, ExportLayout layout) {
        SheetProperties sp = new SheetProperties();

        String outFilename = AppContextProvider.instance().map().getGroupMap().get(group).getCsvFile();
        sp.setCsvFileName(outFilename);
        sp.setHeaderCount(headerCount);

        RowLayout.CellLayout amountCell = layout.getHeader1().getCell(ExportKeys.AMOUNT);
        if (amountCell != null) {
            sp.amountLocation = amountCell.getPosition();
        }

        sp.maxColumns = layout.getHeader1().length();

        String format = currencyService.getGroupFormat(group);
        sp.setFormat(format);
        sp.setFormatFormat(format);

        List<String> persons = personService.getSortedPersons(group);

        if (!persons.isEmpty()) {
            RowLayout.CellLayout personCell = layout.getHeader1().getCell(
                    ExportKeys.TRANSACTIONS + Constants._ID_SEPARATOR + persons.get(0)
            );
            if (personCell != null) {
                sp.personLocation = personCell.getPosition();
                sp.pivotColumnStart = sp.personLocation;
                sp.pivotColumnEnd = sp.pivotColumnStart + (persons.size() - 1);
            }
        }

        sp.maxRows = rowCount;
        sp.buildDerivedRanges();

        return sp;
    }
}