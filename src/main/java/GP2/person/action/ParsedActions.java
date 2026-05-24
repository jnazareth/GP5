package GP2.person.action;

import java.util.LinkedHashSet;

public class ParsedActions {
    private final String groupName;
    private final LinkedHashSet<ActionItem> actions;

    public ParsedActions(String groupName, LinkedHashSet<ActionItem> actions) {
        this.groupName = groupName;
        this.actions = actions;
    }

    public String getGroupName() {
        return groupName;
    }

    public LinkedHashSet<ActionItem> getActions() {
        return actions;
    }
}