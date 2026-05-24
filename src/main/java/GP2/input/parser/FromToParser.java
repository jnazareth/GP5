package GP2.input.parser;

import GP2.input.model.FromToEntry;
import GP2.input.model.FromToParseResult;
import GP2.input.model.FromToType;
import GP2.utils.Constants;

public class FromToParser {

    public FromToParseResult parse(String input) {
        FromToParseResult result = new FromToParseResult();
        if (input == null || input.isBlank()) {
            return result;
        }

        String[] items = input.split(Constants._ITEM_SEPARATOR);
        for (String item : items) {
            FromToEntry entry = splitNameAmount(item);
            FromToType type = resolveType(item, entry);
            result.add(type, entry);
        }

        return result;
    }

    private FromToType resolveType(String rawItem, FromToEntry entry) {
        String normalized = rawItem == null ? "" : rawItem.toLowerCase();

        if (normalized.contains(FromToTokens.ALL)) {
            return FromToType.ALL;
        }
        if (normalized.contains(FromToTokens.REM)) {
            return FromToType.REMAINDER;
        }
        if (!entry.hasName()) {
            return FromToType.UNKNOWN;
        }
        return FromToType.INDIVIDUAL;
    }

    private FromToEntry splitNameAmount(String value) {
        Double amount = null;
        String name = null;

        String[] parts = value.split(Constants._AMT_INDICATOR);
        for (String part : parts) {
            try {
                amount = Double.valueOf(part);
            } catch (Exception e) {
                name = part.trim();
            }
        }

        return new FromToEntry(name, amount);
    }
}