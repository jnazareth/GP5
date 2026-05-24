package GP2.group.handler;

import GP2.group.action.ActionProcessStatus;
import GP2.person.action.ActionItem;

public interface ActionHandler {
    boolean supports(ActionItem item);
    ActionProcessStatus handle(String groupName, ActionItem item, ActionHandlerContext context);
}
