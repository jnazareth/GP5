package GP2.group.action;

import GP2.person.action.ActionItem;
import GP2.person.action.ActionState;
import GP2.person.action.ActionTargetType;
import GP2.person.action.TransactionType;
import GP2.xcur.CrossCurrency;

public class ActionClassifier {

    public boolean isSkip(ActionItem item) {
        return item.getTransactionType() == TransactionType.SKIP;
    }

    public boolean isClearing(ActionItem item) {
        return item.getTransactionType() == TransactionType.CLEARING;
    }

    public boolean isGroupItem(ActionItem item) {
        return item.getTargetType() == ActionTargetType.GROUP;
    }

    public boolean isSelfItem(ActionItem item) {
        return item.getTargetType() == ActionTargetType.SELF;
    }

    public boolean isXCurrencyItem(ActionItem item) {
        return item.getXCurrencyType() == CrossCurrency.XCurrencyType.XCurrency;
    }

    public boolean isEntryStateToggle(ActionItem item) {
        return item.getState() == ActionState.ENABLE
                || item.getState() == ActionState.DISABLE
                || item.getState() == ActionState.NO_OP;
    }

    public boolean isEntryStateAdd(ActionItem item) {
        return item.getState() == ActionState.ADD;
    }
}
