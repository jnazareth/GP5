package GP2.person.action;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import GP2.xcur.CrossCurrency;

public class ActionItem {
    private ActionTargetType targetType;
    private TransactionType transactionType;
    private String name;
    private ActionState state;
    private CrossCurrency.XCurrencyType xCurrencyType;
    private Map<String, EnumMap<CrossCurrency.XCurrencyProperties, String>> xCurrency =
            new HashMap<>();

    public ActionItem() {
    }

    public ActionItem(
            ActionTargetType targetType,
            TransactionType transactionType,
            String name,
            ActionState state,
            String groupName,
            Map<String, EnumMap<CrossCurrency.XCurrencyProperties, String>> xCurrency) {

        this.targetType = targetType;
        this.transactionType = transactionType;
        this.name = (name != null && !name.isEmpty()) ? name : null;
        this.state = state;

        if (groupName != null && !groupName.isEmpty() && xCurrency != null) {
            this.xCurrencyType = CrossCurrency.XCurrencyType.XCurrency;
            this.xCurrency = xCurrency;
        }
    }

    public static ActionItem skip() {
        return new ActionItem(null, TransactionType.SKIP, null, ActionState.NO_OP, null, null);
    }

    public static ActionItem clearing() {
        return new ActionItem(null, TransactionType.CLEARING, null, ActionState.NO_OP, null, null);
    }

    public static ActionItem self(String name, ActionState state) {
        return new ActionItem(ActionTargetType.SELF, null, name, state, null, null);
    }

    public static ActionItem group(String name, ActionState state) {
        return new ActionItem(ActionTargetType.GROUP, null, name, state, null, null);
    }

    public static ActionItem xCurrency(
            String groupName,
            EnumMap<CrossCurrency.XCurrencyProperties, String> properties) {

        Map<String, EnumMap<CrossCurrency.XCurrencyProperties, String>> map = new HashMap<>();
        map.put(groupName, properties);
        return new ActionItem(null, null, null, null, groupName, map);
    }

    public ActionTargetType getTargetType() {
        return targetType;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public String getName() {
        return name;
    }

    public ActionState getState() {
        return state;
    }

    public CrossCurrency.XCurrencyType getXCurrencyType() {
        return xCurrencyType;
    }

    public Map<String, EnumMap<CrossCurrency.XCurrencyProperties, String>> getXCurrency() {
        return xCurrency;
    }

    @Override
    public String toString() {
        return "ActionItem [targetType=" + targetType
                + ", transactionType=" + transactionType
                + ", name=" + name
                + ", state=" + state
                + ", xCurrencyType=" + xCurrencyType + "]";
    }
}