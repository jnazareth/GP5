package GP2.utils.text;

import GP2.utils.Constants;

public final class TextUtils {

    private TextUtils() {
    }

    public static String removeQuotes(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.replace(Constants.S_ACTION_QUOTE, "");
    }

    public static String flipCreditDebit(String input) {
        if (input == null) {
            return null;
        }

        final String quote = "\"";
        final String leftRound = "(";
        final String rightRound = ")";
        final String dollar = "$";
        final String credit = "-";

        String value = input;

        int leftQuote = value.indexOf(quote);
        int rightQuote = value.lastIndexOf(quote);
        if (leftQuote != -1 && rightQuote != -1 && rightQuote > leftQuote) {
            value = value.substring(leftQuote + 1, rightQuote);
        }

        int leftParen = value.indexOf(leftRound);
        int rightParen = value.indexOf(rightRound);
        if (leftParen != -1 && rightParen != -1 && rightParen > leftParen) {
            value = value.substring(leftParen + 1, rightParen);
        }

        int minusIndex = value.indexOf(credit);
        if (minusIndex != -1) {
            value = value.substring(minusIndex + 1).trim();
        }

        int dollarIndex = value.indexOf(dollar);
        if (dollarIndex != -1) {
            value = value.substring(dollarIndex + 1).trim();
        }

        if (leftParen == -1 && rightParen == -1 && minusIndex == -1) {
            value = credit + value;
        }

        return value;
    }
}