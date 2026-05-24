package GP2.utils.amount;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import GP2.input.parser.FromToTokens;
import GP2.utils.Constants;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public final class AmountUtils {
    private static final Logger logger = LogManager.getLogger(AmountUtils.class);

    private AmountUtils() {
    }

    public static String stripPercentage(Double amount, String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        String[] items = input.split(Constants._ITEM_SEPARATOR);
        List<String> outputItems = new ArrayList<>();

        for (String item : items) {
            String[] parts = item.split(Constants._AMT_INDICATOR);
            String name = null;
            String value = null;

            for (String part : parts) {
                String trimmed = part.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                int percentIndex = trimmed.indexOf(FromToTokens.PERCENTAGE);
                if (percentIndex != -1) {
                    Double percent = Double.parseDouble(trimmed.substring(0, percentIndex));
                    Double computedAmount = amount * percent / 100;
                    value = String.valueOf(computedAmount);
                } else {
                    try {
                        Double.parseDouble(trimmed);
                        value = trimmed;
                    } catch (NumberFormatException e) {
                        name = trimmed;
                    }
                }
            }

            if (name != null && value != null) {
                outputItems.add(name + Constants._AMT_INDICATOR + value);
            } else if (name != null) {
                outputItems.add(name);
            } else if (value != null) {
                outputItems.add(value);
            }
        }

        return String.join(Constants._ITEM_SEPARATOR, outputItems);
    }

    public static String roundAmount(Double amount) {
        try {
            return BigDecimal.valueOf(amount)
                    .setScale(2, RoundingMode.HALF_UP)
                    .toString();
        } catch (NumberFormatException e) {
            logger.error("Error occurred while rounding amount: {}", amount, e);
            return e.getMessage();
        }
    }

    public static Double truncateToTwoDecimals(Double value) {
        BigDecimal bd = BigDecimal.valueOf(value);
        return bd.setScale(2, RoundingMode.DOWN).doubleValue();
    }

    public static Double applyExchangeRate(String amount, Double rate) {
        return Double.parseDouble(amount) * rate;
    }

    public static Double applyExchangeRate(Double amount, Double rate) {
        return amount * rate;
    }
}