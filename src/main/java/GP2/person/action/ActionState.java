package GP2.person.action;

import java.util.HashMap;
import java.util.Map;

public enum ActionState {
    ADD("*"),
    ENABLE("+"),
    DISABLE("-"),
    NO_OP("0");

    private final String symbol;
    private static final Map<String, ActionState> BY_SYMBOL = new HashMap<>();

    static {
        for (ActionState state : values()) {
            BY_SYMBOL.put(state.symbol, state);
        }
    }

    ActionState(String symbol) {
        this.symbol = symbol;
    }

    public static ActionState fromSymbol(String value) {
        return BY_SYMBOL.get(value);
    }

    public boolean isActive() {
        return this != DISABLE;
    }

    @Override
    public String toString() {
        return symbol;
    }
}