package GP2.person.action;

import java.util.HashMap;
import java.util.Map;

public enum ActionTargetType {
    SELF("self"),
    GROUP("group");

    public static final String SELF_TOKEN = ":self";
    public static final String GROUP_TOKEN = ":group";

    private final String value;
    private static final Map<String, ActionTargetType> BY_VALUE = new HashMap<>();

    static {
        for (ActionTargetType type : values()) {
            BY_VALUE.put(type.value, type);
        }
    }

    ActionTargetType(String value) {
        this.value = value;
    }

    public static ActionTargetType fromValue(String value) {
        return BY_VALUE.get(value);
    }
}