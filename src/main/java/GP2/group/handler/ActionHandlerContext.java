package GP2.group.handler;

import GP2.group.action.ActionClassifier;
import GP2.group.repo.GroupRepository;
import GP2.group.support.GroupActionReporter;

public class ActionHandlerContext {
    private final GroupRepository repository;
    private final GroupActionReporter reporter;
    private final ActionClassifier classifier;

    public ActionHandlerContext(
            GroupRepository repository,
            GroupActionReporter reporter,
            ActionClassifier classifier) {
        this.repository = repository;
        this.reporter = reporter;
        this.classifier = classifier;
    }

    public GroupRepository getRepository() {
        return repository;
    }

    public GroupActionReporter getReporter() {
        return reporter;
    }

    public ActionClassifier getClassifier() {
        return classifier;
    }
}
