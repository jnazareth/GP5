package GP2.person.action;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

import GP2.utils.Constants;
import GP2.xcur.CrossCurrency;

public class ActionParser {

    public ParsedActions parse(String actionText, String defaultGroupName) {
        String actionGroupName = defaultGroupName;

        LinkedHashSet<ActionItem> groupActions = new LinkedHashSet<>();
        LinkedHashSet<ActionItem> selfActions = new LinkedHashSet<>();

        boolean hasSkip = false;
        boolean hasClearing = false;

        EnumMap<CrossCurrency.XCurrencyProperties, String> currencyProperties =
                new EnumMap<>(CrossCurrency.XCurrencyProperties.class);
        String xCurrencyGroup = null;

        String[] pieces = actionText.split(Constants._READ_SEPARATOR);
        for (String piece : pieces) {
            piece = piece.trim();
            if (piece.isEmpty()) {
                continue;
            }

            if (ActionParsingUtils.isSkip(piece)) {
                hasSkip = true;
            } else if (TransactionType.fromSymbol(piece) == TransactionType.CLEARING) {
                hasClearing = true;
            }

            int leftParen = piece.indexOf(ActionParsingUtils.LEFT_PAREN);
            int rightParen = piece.indexOf(ActionParsingUtils.RIGHT_PAREN);
            if (leftParen == -1 || rightParen == -1) {
                continue;
            }

            if (piece.contains(ActionTargetType.SELF_TOKEN)) {
                String name = piece.substring(0, leftParen).trim();
                ActionState state = ActionParsingUtils.extractActionState(leftParen, piece);
                selfActions.add(ActionItem.self(name, state));
                continue;
            }

            if (piece.contains(ActionTargetType.GROUP_TOKEN)) {
                String group = piece.substring(0, leftParen).trim();
                ActionState state = ActionParsingUtils.extractActionState(leftParen, piece);
                groupActions.add(ActionItem.group(group, state));

                if (!group.isEmpty()) {
                    actionGroupName = group;
                }

                xCurrencyGroup = group;
                continue;
            }

            if (ActionParsingUtils.isCrossCurrencyProperty(piece)) {
                int amountIndex = piece.indexOf(Constants._AMT_INDICATOR);
                if (amountIndex == -1) {
                    continue;
                }

                String propertyValue = piece.substring(leftParen + 1, amountIndex);
                CrossCurrency.XCurrencyProperties propertyKey =
                        ActionParsingUtils.extractCurrencyProperty(amountIndex, piece);

                if (propertyKey != null) {
                    currencyProperties.put(propertyKey, propertyValue);
                }
            }
        }

        LinkedHashSet<ActionItem> result = buildResult(
                hasSkip,
                hasClearing,
                groupActions,
                selfActions,
                currencyProperties,
                xCurrencyGroup
        );

        return new ParsedActions(actionGroupName, result);
    }

    public Map<String, LinkedHashSet<ActionItem>> parseAsMap(String actionText, String defaultGroupName) {
        ParsedActions parsed = parse(actionText, defaultGroupName);
        Map<String, LinkedHashSet<ActionItem>> result = new HashMap<>();
        result.put(parsed.getGroupName(), parsed.getActions());
        return result;
    }

    private LinkedHashSet<ActionItem> buildResult(
            boolean hasSkip,
            boolean hasClearing,
            LinkedHashSet<ActionItem> groupActions,
            LinkedHashSet<ActionItem> selfActions,
            EnumMap<CrossCurrency.XCurrencyProperties, String> currencyProperties,
            String xCurrencyGroup) {

        LinkedHashSet<ActionItem> result = new LinkedHashSet<>();

        if (hasSkip) {
            result.add(ActionItem.skip());
            return result;
        }

        if (hasClearing) {
            result.add(ActionItem.clearing());
            return result;
        }

        result.addAll(groupActions);
        result.addAll(selfActions);

        if (!currencyProperties.isEmpty()) {
            if (xCurrencyGroup == null) {
                System.err.println("Group not specified: " + CrossCurrency.XCurrencyType.XCurrency);
            } else {
                result.add(ActionItem.xCurrency(xCurrencyGroup, currencyProperties));
            }
        }

        return result;
    }
}