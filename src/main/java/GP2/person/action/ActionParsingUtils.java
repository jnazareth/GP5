package GP2.person.action;

import GP2.utils.Constants;
import GP2.xcur.CrossCurrency;

public final class ActionParsingUtils {
    public static final String LEFT_PAREN = "(";
    public static final String RIGHT_PAREN = ")";

    private ActionParsingUtils() {
    }

    public static ActionState extractActionState(int leftParenIndex, String actionText) {
        int separatorIndex = actionText.indexOf(Constants._ID_SEPARATOR);
        if (separatorIndex == -1) {
            System.err.println("Action not specified: " + actionText);
            return null;
        }

        String value = actionText.substring(leftParenIndex + 1, separatorIndex).trim();
        return ActionState.fromSymbol(value);
    }

    public static CrossCurrency.XCurrencyProperties extractCurrencyProperty(
            int rightBoundaryIndex, String actionText) {

        int endIndex = actionText.indexOf(RIGHT_PAREN);
        if (endIndex == -1) {
            System.err.println("Property not specified: " + actionText);
            return null;
        }

        String value = actionText.substring(rightBoundaryIndex + 1, endIndex).trim();
        return CrossCurrency.XCurrencyProperties.byValue(value);
    }

    public static boolean isCrossCurrencyProperty(String actionText) {
        return actionText.contains(CrossCurrency.CurrencyProperties.Currency.toString())
                || actionText.contains(CrossCurrency.CurrencyProperties.Format.toString())
                || actionText.contains(CrossCurrency.CurrencyProperties.XCurrency.toString())
                || actionText.contains(CrossCurrency.CurrencyProperties.Rate.toString());
    }

    public static boolean isSkip(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }

        String firstChar = String.valueOf(text.charAt(0));
        return TransactionType.fromSymbol(firstChar) == TransactionType.SKIP;
    }
}