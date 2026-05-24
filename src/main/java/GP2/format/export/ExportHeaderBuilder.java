package GP2.format.export;

import GP2.utils.Constants;
import GP2.context.AppContextProvider;
import GP2.format.policy.ChecksumVisibilityPolicy;
import GP2.group.GroupPersonService;

import java.util.List;

public class ExportHeaderBuilder {
    private final GroupPersonService personService;
    private final ChecksumVisibilityPolicy checksumPolicy;

    public ExportHeaderBuilder(GroupPersonService personService,
                               ChecksumVisibilityPolicy checksumPolicy) {
        this.personService = personService;
        this.checksumPolicy = checksumPolicy;
    }

    public ExportLayout build(String group) {
        ExportLayout layout = new ExportLayout();
        RowLayout header0 = layout.getHeader0();
        RowLayout header1 = layout.getHeader1();

        int pos = 1;
        header1.addCell(pos++, ExportKeys.ITEM, XlsHeaders.ITEM);
        header1.addCell(pos++, ExportKeys.CATEGORY, XlsHeaders.CATEGORY);
        header1.addCell(pos++, ExportKeys.SUBCATEGORY, XlsHeaders.SUBCATEGORY);
        header1.addCell(pos++, ExportKeys.DESCRIPTION, XlsHeaders.DESCRIPTION);
        header1.addCell(pos++, ExportKeys.AMOUNT, XlsHeaders.AMOUNT);
        header1.addCell(pos++, ExportKeys.FROM, XlsHeaders.FROM);
        header1.addCell(pos++, ExportKeys.TO, XlsHeaders.TO);
        header1.addCell(pos++, ExportKeys.ACTION, XlsHeaders.ACTION);

        List<String> persons = personService.getSortedPersons(group);

        header0.addCell(pos, ExportKeys.TRANSACTIONS, XlsHeaders.TRANSACTION_AMOUNTS);
        for (String p : persons) {
            header1.addCell(pos++, ExportKeys.TRANSACTIONS + Constants._ID_SEPARATOR + p, p);
        }

        header0.addCell(pos, ExportKeys.OWE, XlsHeaders.OWE);
        for (String p : persons) {
            header1.addCell(pos++, ExportKeys.OWE + Constants._ID_SEPARATOR + p, p);
        }

        if (checksumPolicy.showTransactionChecksum(AppContextProvider.instance().groups().get(group))) {
            header1.addCell(pos++, ExportKeys.CHECKSUM_TRANSACTION, XlsHeaders.CHECKSUM_TRANSACTION);
        }

        header0.addCell(pos, ExportKeys.SPENT, XlsHeaders.INDIVIDUAL_TOTALS);
        for (String p : persons) {
            header1.addCell(pos++, ExportKeys.SPENT + Constants._ID_SEPARATOR + p, p);
        }

        if (checksumPolicy.showGroupTotalsChecksum(AppContextProvider.instance().groups().get(group))) {
            header1.addCell(pos++, ExportKeys.CHECKSUM_GROUP_TOTALS, XlsHeaders.CHECKSUM_GROUP_TOTALS);
        }

        header0.addCell(pos, ExportKeys.PAID, XlsHeaders.INDIVIDUAL_PAID);
        for (String p : persons) {
            header1.addCell(pos++, ExportKeys.PAID + Constants._ID_SEPARATOR + p, p);
        }

        if (checksumPolicy.showIndividualTotalsChecksum(AppContextProvider.instance().groups().get(group))) {
            header0.addCell(pos, ExportKeys.CHECKSUM_INDIVIDUAL_TOTALS, XlsHeaders.CHECKSUM_INDIVIDUAL_TOTALS);
            for (String p : persons) {
                header1.addCell(pos++, ExportKeys.CHECKSUM_INDIVIDUAL_TOTALS + Constants._ID_SEPARATOR + p, p);
            }
        }

        return layout;
    }
}