package GP2.group.handler;

import GP2.group.action.ActionClassifier;
import GP2.group.action.ActionProcessStatus;
import GP2.group.model.Groups.Group;
import GP2.group.repo.GroupRepository;
import GP2.group.support.GroupActionReporter;
import GP2.person.action.ActionItem;
import GP2.person.action.ActionTargetType;

public class GroupTargetActionHandler implements ActionHandler {

    @Override
    public boolean supports(ActionItem item) {
        return item.getTargetType() == ActionTargetType.GROUP;
    }

    @Override
    public ActionProcessStatus handle(String groupName, ActionItem item, ActionHandlerContext context) {
        try {
            GroupRepository repository = context.getRepository();
            GroupActionReporter reporter = context.getReporter();
            ActionClassifier classifier = context.getClassifier();

            boolean groupExists = repository.groupExists(groupName);

            if (classifier.isEntryStateToggle(item)) {
                if (!groupExists) {
                    reporter.reportMissingGroup(groupName);
                    return ActionProcessStatus.COMPLETED;
                }

                Group group = repository.getOrCreateGroup(groupName);
                group.setActionState(item.getState());
                return ActionProcessStatus.COMPLETED;
            }

            if (classifier.isEntryStateAdd(item)) {
                repository.getOrCreateGroup(groupName);
                return ActionProcessStatus.COMPLETED;
            }

            return ActionProcessStatus.COMPLETED;
        } catch (Exception e) {
            context.getReporter().errorHandler(groupName, e);
            return ActionProcessStatus.FAILED;
        }
    }
}
