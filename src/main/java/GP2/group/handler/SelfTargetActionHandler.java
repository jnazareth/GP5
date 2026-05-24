package GP2.group.handler;

import GP2.group.action.ActionClassifier;
import GP2.group.action.ActionProcessStatus;
import GP2.group.model.Groups.Group;
import GP2.group.repo.GroupRepository;
import GP2.group.support.GroupActionReporter;
import GP2.person.action.ActionItem;
import GP2.person.action.ActionTargetType;
import GP2.person.model.Person;

import java.util.Map;

public class SelfTargetActionHandler implements ActionHandler {

    @Override
    public boolean supports(ActionItem item) {
        return item.getTargetType() == ActionTargetType.SELF;
    }

    @Override
    public ActionProcessStatus handle(String groupName, ActionItem item, ActionHandlerContext context) {
        try {
            GroupRepository repository = context.getRepository();
            GroupActionReporter reporter = context.getReporter();
            ActionClassifier classifier = context.getClassifier();

            if (!repository.groupExists(groupName)) {
                reporter.reportMissingGroup(groupName);
                return ActionProcessStatus.COMPLETED;
            }

            Group group = repository.getOrCreateGroup(groupName);
            Map<String, Person> people = group.getCollection();

            if (classifier.isEntryStateToggle(item)) {
                Person person = people.get(item.getName());
                if (person == null) {
                    reporter.reportMissingPerson(item.getName());
                    return ActionProcessStatus.COMPLETED;
                }

                person.setActionState(item.getState());
                return ActionProcessStatus.COMPLETED;
            }

            if (classifier.isEntryStateAdd(item)) {
                Person person = new Person(item.getName(), item.getState());
                people.put(item.getName(), person);
                return ActionProcessStatus.COMPLETED;
            }

            return ActionProcessStatus.COMPLETED;
        } catch (Exception e) {
            context.getReporter().errorHandler(groupName, e);
            return ActionProcessStatus.FAILED;
        }
    }
}
