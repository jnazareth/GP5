package GP2.format.export;

import GP2.context.AppContextProvider;
import GP2.format.policy.ChecksumVisibilityPolicy;
import GP2.person.model.Person;
import GP2.utils.Constants;
import GP2.utils.amount.AmountUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ExportRowBuilder {
    private final ChecksumVisibilityPolicy checksumPolicy;

    public ExportRowBuilder(ChecksumVisibilityPolicy checksumPolicy) {
        this.checksumPolicy = checksumPolicy;
    }

    public RowLayout build(String item,
                           String category,
                           String subcategory,
                           String desc,
                           String amt,
                           String from,
                           String to,
                           String group,
                           String action,
                           Double rate) {

        RowLayout row = new RowLayout();
        Double fRate = rate;

        int pos = 1;
        row.addCell(pos++, ExportKeys.ITEM, item);
        row.addCell(pos++, ExportKeys.CATEGORY, category);
        row.addCell(pos++, ExportKeys.SUBCATEGORY, subcategory);
        row.addCell(pos++, ExportKeys.DESCRIPTION, desc);
        row.addCell(pos++, ExportKeys.AMOUNT, String.valueOf(fRate * Double.parseDouble(amt)));
        row.addCell(pos++, ExportKeys.FROM, from);
        row.addCell(pos++, ExportKeys.TO, to);
        row.addCell(pos++, ExportKeys.ACTION, action);

        Double csTransaction = 0.0;
        Double csGroupTotals = 0.0;
        Double csIndividualTotals = 0.0;

        Map<String, Person> groupMap = AppContextProvider.instance().groups().get(group).getCollection();
        List<String> keys = new ArrayList<>(groupMap.keySet());
        Collections.sort(keys);

        for (String key : keys) {
            Person person = groupMap.get(key);

            row.addCell(pos++, ExportKeys.TRANSACTIONS + Constants._ID_SEPARATOR + person.m_name,
                    AmountUtils.roundAmount(person.m_amount.get(Person.AccountEntry.TRANSACTION) * fRate));

            row.addCell(pos++, ExportKeys.OWE + Constants._ID_SEPARATOR + person.m_name,
                    AmountUtils.roundAmount(person.m_amount.get(Person.AccountEntry.OWE_OWED) * fRate));

            csTransaction = person.m_amount.get(Person.AccountEntry.checksumTRANSACTION) * fRate;

            row.addCell(pos++, ExportKeys.SPENT + Constants._ID_SEPARATOR + person.m_name,
                    AmountUtils.roundAmount(person.m_amount.get(Person.AccountEntry.SPENT) * fRate));

            csGroupTotals = person.m_amount.get(Person.AccountEntry.checksumGROUPTOTALS) * fRate;

            row.addCell(pos++, ExportKeys.PAID + Constants._ID_SEPARATOR + person.m_name,
                    AmountUtils.roundAmount(person.m_amount.get(Person.AccountEntry.PAID) * fRate));

            csIndividualTotals = person.m_amount.get(Person.AccountEntry.checksumINDIVIDUALTOTALS) * fRate;

            if (checksumPolicy.showIndividualTotalsChecksum(AppContextProvider.instance().groups().get(group))) {
                row.addCell(pos++, ExportKeys.CHECKSUM_INDIVIDUAL_TOTALS + Constants._ID_SEPARATOR + person.m_name,
                AmountUtils.roundAmount(csIndividualTotals /** fRate*/)); // bug multiplies fRate twice
            }
        }

        if (checksumPolicy.showTransactionChecksum(AppContextProvider.instance().groups().get(group))) {
            row.addCell(pos++, ExportKeys.CHECKSUM_TRANSACTION, AmountUtils.roundAmount(csTransaction /** fRate*/)); // bug multiplies fRate twice
        }

        if (checksumPolicy.showGroupTotalsChecksum(AppContextProvider.instance().groups().get(group))) {
            row.addCell(pos++, ExportKeys.CHECKSUM_GROUP_TOTALS, AmountUtils.roundAmount(csGroupTotals /** fRate*/)); // bug multiplies fRate twice
        }

        return row;
    }
}