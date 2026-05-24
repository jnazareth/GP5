package GP2.person;

import java.util.HashMap;
import java.util.LinkedHashSet;

import GP2.person.action.ActionItem;
import GP2.person.action.ActionParser;

public class GPAction {
    private static final ActionParser PARSER = new ActionParser();

    private GPAction() {
    }

    public static HashMap<String, LinkedHashSet<ActionItem>> breakdownActions2(
            String sAction,
            String sGroupName) {

        return new HashMap<>(PARSER.parseAsMap(sAction, sGroupName));
    }
}