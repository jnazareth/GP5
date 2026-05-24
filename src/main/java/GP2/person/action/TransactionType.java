package GP2.person.action;

import java.util.HashMap;
import java.util.Map;

public enum TransactionType {
    CLEARING("$"),
    SKIP("#"),
    NORMAL("");

    private final String symbol;
    private static final Map<String, TransactionType> BY_SYMBOL = new HashMap<>();

    static {
        for (TransactionType type : values()) {
            BY_SYMBOL.put(type.symbol, type);
        }
    }

    TransactionType(String symbol) {
        this.symbol = symbol;
    }

    public static TransactionType fromSymbol(String value) {
        return BY_SYMBOL.getOrDefault(value, NORMAL);
    }
}