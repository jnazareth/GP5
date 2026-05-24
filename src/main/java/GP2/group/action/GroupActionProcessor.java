package GP2.group.action;

import GP2.group.handler.ActionHandler;
import GP2.group.handler.ActionHandlerContext;
import GP2.group.repo.GroupRepository;
import GP2.group.support.GroupActionReporter;
import GP2.person.action.ActionItem;
import GP2.person.action.TransactionType;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class GroupActionProcessor {
    private final GroupRepository repository;
    private final GroupActionReporter reporter;
    private final ActionClassifier classifier;
    private final List<ActionHandler> handlers;

    public GroupActionProcessor(
            GroupRepository repository,
            GroupActionReporter reporter,
            ActionClassifier classifier,
            List<ActionHandler> handlers) {
        this.repository = repository;
        this.reporter = reporter;
        this.classifier = classifier;
        this.handlers = handlers;
    }

    public GroupActionResult process(
            HashMap<String, LinkedHashSet<ActionItem>> actions,
            String resolvedGroup) {

        ActionHandlerContext context = new ActionHandlerContext(repository, reporter, classifier);

        for (Map.Entry<String, LinkedHashSet<ActionItem>> pair : actions.entrySet()) {
            String groupName = pair.getKey();
            boolean groupExists = repository.groupExists(groupName);
            reporter.traceProcessingGroup(groupName, groupExists);

            for (ActionItem item : pair.getValue()) {

                if (classifier.isSkip(item)) {
                    return GroupActionResult.skipped(
                            resolvedGroup,
                            TransactionType.SKIP,
                            "Encountered SKIP transaction");
                }

                if (classifier.isClearing(item)) {
                    if (!groupExists) {
                        reporter.reportMissingGroup(groupName);
                        return GroupActionResult.skipped(
                                resolvedGroup,
                                TransactionType.CLEARING,
                                "CLEARING requested but group does not exist");
                    }

                    return GroupActionResult.stopped(
                            resolvedGroup,
                            TransactionType.CLEARING,
                            "Encountered CLEARING transaction");
                }

                ActionProcessStatus status = dispatch(groupName, item, context);
                if (status == ActionProcessStatus.FAILED) {
                    return GroupActionResult.failed(
                            resolvedGroup,
                            item.getTransactionType(),
                            "Action handler failed");
                }
            }
        }

        return GroupActionResult.completed(resolvedGroup);
    }

    private ActionProcessStatus dispatch(
            String groupName,
            ActionItem item,
            ActionHandlerContext context) {

        for (ActionHandler handler : handlers) {
            if (handler.supports(item)) {
                return handler.handle(groupName, item, context);
            }
        }

        return ActionProcessStatus.COMPLETED;
    }
}
