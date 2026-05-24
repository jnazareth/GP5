package GP2.group;

import GP2.context.AppContextProvider;
import GP2.group.model.Groups.Group;
import GP2.utils.Constants;
import GP2.xcur.CrossCurrency;
import GP2.xcur.CrossCurrency.Currencies;

public class CurrencyExportService {

    public String getGroupFormat(String groupName) {
        String format = Constants._CURRENCY_FORMAT;

        Group group = AppContextProvider.instance().groups().get(groupName);
        if (group == null || group.m_ccurrency == null) {
            return format;
        }

        CrossCurrency cc = group.m_ccurrency;
        Currencies xCurrency = cc.m_xcurrency;
        Currencies cCurrency = cc.m_currency;

        return (cCurrency.compareTo(xCurrency) != 0) ? xCurrency.format : cCurrency.format;
    }

    public Double getGroupRate(String groupName) {
        Double rate = 1.0d;

        Group group = AppContextProvider.instance().groups().get(groupName);
        if (group == null || group.m_ccurrency == null) {
            return rate;
        }

        CrossCurrency cc = group.m_ccurrency;
        Currencies base = cc.m_xcurrency;
        Currencies currency = cc.m_currency;

        return (base.compareTo(currency) != 0) ? cc.m_rate : rate;
    }
}